#!/usr/bin/env bash
# Temporary CI pilot. Keep the included build outside the KGround checkout.
set -euo pipefail
dir="$RUNNER_TEMP/DepsKt"
git init -q "$dir"
git -C "$dir" fetch --depth=1 https://github.com/mareklangiewicz/DepsKt.git 4f6f7eff59738e762bab3222126dabc4f74a5207
git -C "$dir" checkout --detach FETCH_HEAD
echo "ENABLE_LOCAL_DEPSKT_IN_DIR=$dir" >> "$GITHUB_ENV"
mkdir -p "$HOME/.gradle/init.d"
cp checks/kar/pilot.init.gradle "$HOME/.gradle/init.d/"
