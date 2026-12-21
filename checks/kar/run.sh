#!/usr/bin/env bash
# Temporary CI pilot. Keep the composite outside checkout and never use a real signing key.
set -euo pipefail
umask 077
work=$(mktemp -d "$RUNNER_TEMP/kar.XXXXXXXX")
deps="$work/DepsKt"
git init -q "$deps"
git -C "$deps" fetch --depth=1 https://github.com/mareklangiewicz/DepsKt.git 7351b617231ef09ed1720114c70c05d9972fbeb5
git -C "$deps" checkout --detach FETCH_HEAD
# Only instrument the local source on the runner. No credentials in the markers.
sed -i '/val key = findProperty("signingInMemoryKey")/a\  logger.lifecycle("PILOT signing $path")
/extensions.getByType(SigningExtension::class.java).useInMemoryPgpKeys/i\  logger.lifecycle("PILOT fallback $path")
' "$deps/deps/src/main/kotlin/utils/Utils.kt"

for mode in standard protected passwordfile files; do
  dir="$work/$mode"
  repo="$dir/repo"
  version="0.0.0-kar-$GITHUB_RUN_ID-$GITHUB_RUN_ATTEMPT-$mode"
  args=(--no-configuration-cache --no-parallel "-PkarCheckVersion=$version" "-PkarCheckRepo=$repo")
  export GNUPGHOME="$dir/gnupg"
  mkdir -p "$GNUPGHOME"
  password=disposable
  if [[ $mode == standard ]]; then password=''; fi
  gpgopts=(--batch --pinentry-mode loopback --passphrase "$password")
  gpg "${gpgopts[@]}" --quick-generate-key 'KGround CI <ci@example.invalid>' rsa2048 sign 1d
  gpg "${gpgopts[@]}" --armor --export-secret-keys > "$dir/key"
  key=$(cat "$dir/key")
  printf '%s\n' "$password" > "$dir/password"
  expected=0
  if [[ $mode == files || $mode == passwordfile ]]; then
    password="override:file:line:first:$dir/password"
    expected=14
  fi
  if [[ $mode == files ]]; then key="override:file:full:$dir/key"; fi
  echo "Signing pilot $mode"
  (
    if [[ $mode != standard ]]; then
      ORG_GRADLE_PROJECT_signingInMemoryKeyId=$(gpg --list-keys --with-colons | awk -F: '$1=="pub"{print substr($5,9)}')
      export ORG_GRADLE_PROJECT_signingInMemoryKeyId
    fi
    export ENABLE_LOCAL_DEPSKT_IN_DIR="$deps"
    export ORG_GRADLE_PROJECT_signingInMemoryKey="$key" ORG_GRADLE_PROJECT_signingInMemoryKeyPassword="$password"
    ./gradlew "${args[@]}" -I checks/kar/publications.init.gradle -I checks/kar/stage.init.gradle \
      publishAllPublicationsToKarCheckRepository | tee "$dir/build.log"
  )
  awk -v expected="$expected" '/^PILOT signing :/{n++} /^PILOT fallback :/{f++} END{print "signed modules", n, "fallback", f+0; exit !(n==14 && f+0==expected)}' "$dir/build.log"
  python3 checks/kar/verify.py "$repo" "$version"
  ./gradlew "${args[@]}" -p checks/kar compileKotlinJvm compileKotlinJs compileKotlinLinuxX64
done
