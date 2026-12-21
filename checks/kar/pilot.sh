#!/usr/bin/env bash
# Temporary CI pilot. Keep the plugin build outside the KGround checkout.
set -euo pipefail
dir="$RUNNER_TEMP/DepsKt"
git init -q "$dir"
git -C "$dir" fetch --depth=1 https://github.com/mareklangiewicz/DepsKt.git 4f6f7eff59738e762bab3222126dabc4f74a5207
git -C "$dir" checkout --detach FETCH_HEAD
# Exercise plugin marker and implementation POM resolution without a composite or Portal release.
test "${GITHUB_ACTIONS:-}" = true
test -z "${ENABLE_LOCAL_DEPSKT_IN_DIR:-}"
(
  cd "$dir"
  sed -i 's/Ver(0, 4, 75)/Ver("0.4.75-pilot")/' settings.gradle.kts deps/src/main/kotlin/deps/Vers.kt
  export GNUPGHOME="$RUNNER_TEMP/pilot-gnupg"
  mkdir -m 700 "$GNUPGHOME"
  gpg --batch --pinentry-mode loopback --passphrase '' --quick-generate-key 'DepsKt Pilot <ci@example.invalid>' rsa2048 sign 1d
  key=$(gpg --batch --armor --export-secret-keys)
  ORG_GRADLE_PROJECT_signingInMemoryKey="$key" ORG_GRADLE_PROJECT_signingInMemoryKeyPassword='' \
    ./gradlew --no-configuration-cache --no-parallel :deps:publishToMavenLocal :templatefun:publishToMavenLocal
)
for file in settings.gradle.kts template-{basic,full,andro}/settings.gradle.kts; do
  sed -i -e '/^pluginManagement {/,/^}/s/^  repositories {$/  repositories {\n    mavenLocal { content { includeGroupByRegex("pl[.]mareklangiewicz[.].*") } }/' \
    -e '/id("pl.mareklangiewicz.deps.settings")/s/"0.4.75"/"0.4.75-pilot"/' "$file"
done
mkdir -p "$HOME/.gradle/init.d"
cp checks/kar/pilot.init.gradle "$HOME/.gradle/init.d/"
