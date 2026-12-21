# Simplifying Kotlin library publishing

Research snapshot, 2026-12-20 · [KGround 58aedf16](https://github.com/mareklangiewicz/KGround/tree/58aedf16) · [DepsKt a02b1da](https://github.com/mareklangiewicz/DepsKt/tree/a02b1da)

**Use Kotlin Archive (KAR) across KGround and all three standalone templates.** Each build opts in via `kotlin.publicationFormat=KOTLIN_ARCHIVE` in its own `gradle.properties`. We can move consumers to current Kotlin and follow upstream changes while publishing is experimental. Keep the module-level release decision separate from the archive format. KGP owns packaging, DepsKt configures publishing and vanniktech handles Central.

## Central 0.1.37 and the next release

I fetched the 0.1.37 Gradle Module Metadata from Maven Central for all 15 projects in [settings](../../settings.gradle.kts), then checked the 31 target modules. Fourteen roots and all 31 targets returned metadata. The [upue-test metadata URL](https://repo.maven.apache.org/maven2/pl/mareklangiewicz/upue-test/0.1.37/upue-test-0.1.37.module) returned 404, as expected. The three template builds are separate.

| Published projects | 0.1.37 coordinates | KAR coordinates |
|---|---:|---:|
| [abcdk](../../abcdk/build.gradle.kts), tuplek, upue, kground, kground-io, kgroundx, kgroundx-io, kommand-line, [kommand-samples](../../kommand-samples/build.gradle.kts) | 9 × 4 = 36 | 9 × 2 = 18 |
| [kgroundx-maintenance](../../kgroundx-maintenance/build.gradle.kts), kgroundx-experiments, kgroundx-workflows, kgroundx-jupyter, all JVM-only KMP | 4 × 2 = 8 | 8 |
| [kgroundx-app](../../kgroundx-app/build.gradle.kts), plain JVM | 1 | 1 |
| **Total** | **45** | **27 planned** |

The release dry run scheduled 27 publication tasks, each with a matching signing task. All 13 KMP libraries pack a KAR, even the four JVM-only KMP modules. Each retains a separate JVM publication. The plain JVM app keeps one publication. No separate JS or Linux x64 publications remain, matching [JetBrains' publication test][layout]. This is a 40% reduction in Maven coordinates. File count, bundle size and build time are separate measurements.

**All 45 files request `org.jetbrains.kotlin:kotlin-stdlib:2.5.0-Beta1` in the first variant.** See the [root][root], [JVM][jvm], [JS][js], [Linux][linux] and [app][app] examples. This is a dependency request, not proof of the version resolved by every consumer. The root records Gradle 9.7.1. The 2026-12-20 snapshot still says 0.1.37 but uses [Gradle 9.9.4](../../gradle/wrapper/gradle-wrapper.properties) and DepsKt 0.4.75, which selects Kotlin **2.5.0** and vanniktech **0.37.0** through [Plugs.kt][plugs], [Vers.kt][vers] and [Deps.kt][deps]. Verify stable dependencies in a freshly generated publication under a new version. Updating the checkout cannot change 0.1.37 on Central.

To reproduce the inventory, read the first variant's `dependencies` and collect distinct `variants[].available-at.module` from each root. Fetch each target's own `.module` using its artifact ID in both the directory and filename. Count by request path because target metadata can refer back to the root in `component`. The check covered metadata, not signatures or every binary.

## Verified archive

Dry runs of the root publication metadata task for each standalone template library also scheduled `packKotlinArchive`, including the Android-only template.

Running `gndx gradle run :tuplek:generateMetadataFileForKotlinMultiplatformPublication` produced `tuplek/build/kar/tuplek.kar.xz` (9,612 bytes). Decompressing XZ and checking the ZIP confirmed `metadata/commonMain`, `platform/js` and `platform/linuxX64`. In `tuplek/build/publications/kotlinMultiplatform/module.json`, JS API, JS runtime, Linux API and common metadata all reference the same versioned archive URL with a matching SHA-256. JVM variants point to `tuplek-jvm`. The JS API requests stable Kotlin stdlib 2.5.0. This check generated files only. Signing and uploading remain untested.

## Publishing with DepsKt 0.4.76

1. **Keep `publish = LibPublish(toCentral = true)` visible.** The [USpek incident][incident] explains why platform flags and copied plugin headers are bad places for release intent. Preserve `null` for unpublished modules, `LibPublish()` for local publishing, and artifact ID overrides. Let KGP create the variants and vanniktech handle Central, as in [JetBrains' tutorial](https://kotlinlang.org/docs/multiplatform/multiplatform-publish-libraries-to-maven.html). Version 0.37.0 [already reduces checksum files and logs deployment IDs][vanrelease].
2. **Let [templatefun][template] apply Vanniktech.** Starting with DepsKt 0.4.76, `defaultPublishingOrNot` applies the plugin before configuring publishing whenever a module supplies `LibPublish`. [templatefun supplies the implementation][classpath]. KGround and the three templates no longer need root version declarations or module plugin requests. Upgrade the settings plugin before syncing these headers to another build. Keep explicit requests where scripts use generated DSL accessors.
3. **Leave unpublished modules free of publishing plugins.** An explicit request for the [full plugin][full] applies its [base][base] and Gradle Maven Publish, so KGP can create [local publications][gradle] even without `LibPublish`. Avoid [global `mavenCentralPublishing=true`][props] too. It can enable Central independently of the helper.
4. **Keep the file-based signing workaround.** [DepsKt][utils] expands `override:file:…` via project properties and reconfigures signing using `findProperty`. Version 0.4.76 removes debug output containing override paths, lengths and hashes. [Vanniktech][ext] still reads `providers.gradleProperty`. The signing pilot below shows when these two sources differ.

### Composite publishing pilot, 2026-12-21

With local DepsKt `4f6f7ef`, I temporarily removed the Vanniktech import and plugin request
from both `:tuplek` and `:upue-test`. The root version declaration stayed in place. A temporary
settings banner and `:buildEnvironment` showing `project ':DepsKt:templatefun'` confirmed both
composite bindings. Configuration-time assertions gave these results.

| Module | Intent | Maven publications | Other checks |
|---|---|---|---|
| tuplek | `LibPublish(toCentral = true)` | jvm, kotlinMultiplatform | Central repository and publish task, both signing tasks, KAR packing task |
| tuplek | `LibPublish()` | jvm, kotlinMultiplatform | Maven Local task, both signing tasks, KAR packing task, no Central tasks or repository |
| upue-test | omitted | none | No Maven Publish plugin, publishing extension or publish tasks |

Before removing the explicit request, upue-test had both publications and no Central tasks.
This first pilot inspected registration only. The shared header stayed in place until the
settings plugin upgrade because 0.4.75 required the request for tuplek.

### Full migration checks

The [composite run](https://github.com/mareklangiewicz/KGround/actions/runs/50710246360)
and [runner-local Maven run](https://github.com/mareklangiewicz/KGround/actions/runs/50711168719)
tested the migration across all four builds. Both staged 27 KGround coordinates and verified
148 signatures. Temporary assertions found no publishing extension in upue-test,
template-full-app or template-full-andro-app. Other template modules registered local
publications only, including the Android app's debug variant. Templates were built without staging.

The [published-plugin run at dea13a2a](https://github.com/mareklangiewicz/KGround/actions/runs/50774335246)
passed all four standard dbuild jobs. KGround and each template reported `DepsSettingsPlugin 0.4.76`
without composite substitution, runner-local plugin publication or pilot assertions.
Signed staging verified 27 coordinates and 148 signatures. The isolated consumer compiled
for JVM, JS and Linux x64. No Central upload was involved.

### Signing pilot, 2026-12-21

[DepsKt 7351b61](https://github.com/mareklangiewicz/DepsKt/commit/7351b61) leaves Vanniktech's
signatory in place when the project and Gradle providers agree on the key, key ID and password.
A project override can change just the password, so checking the key alone would miss a case.
This change postdates the 0.4.76 pin.

The [KGround pilot](https://github.com/mareklangiewicz/KGround/actions/runs/50790103849)
used a [temporary staging script](https://github.com/mareklangiewicz/KGround/blob/c02a6ce7/checks/kar/run.sh)
to include that DepsKt commit as a composite. Two runner-only log markers counted calls to
the helper and to the fallback. Each case used a fresh disposable key, keyring, repository
and version. All four verified 148 signatures across 27 coordinates and passed the isolated
JVM, JS and Linux x64 consumer checks.

| Signing input | Modules requiring the fallback |
|---|---:|
| Environment, empty password and no key ID | 0 of 14 |
| Environment, protected key with key ID | 0 of 14 |
| Protected key and ID from environment, password from first line of file | 14 of 14 |
| Key from full file, ID from environment, password from first line of file | 14 of 14 |

## What changed upstream

The November research note `kotlin-mpp-library-publishing.md` captured the RC. Three details matter now.

- **UKlibs has an actual deletion commit.** On December 15 JetBrains [removed the remaining prototype](https://github.com/JetBrains/kotlin/commit/f8573490340701e4d2484da1a24af1355cf236f9), deleting 2,794 lines. This is upstream development after [2.5.0](https://github.com/JetBrains/kotlin/releases/tag/v2.5.0). There is no reason to build a UKlib adapter.
- **Kotlin Archive is in stable 2.5.0, with experimental publishing.** The [release notes][whatsnew] describe a compressed archive. The [wiring change](https://github.com/JetBrains/kotlin/commit/917ed21ff2b297956411d31bd01e8cb299e803c6), [sources change](https://github.com/JetBrains/kotlin/commit/4a4e90a060c58f6737e5aa393237195b677ea927) and [tagged test][layout] show the actual Maven result. The fixture has root and JVM modules. The root carries `.kar.xz`, sources JAR, POM, Gradle metadata and tooling JSON in place of the old main JAR layout. [Packing tests][pack] inspect common and platform KLIB contents. Keep validation aware of the selected format. Preserve Gradle metadata and avoid manually attaching an empty root JAR.
- **Use current Kotlin consumers.** In [JetBrains' compatibility test][compat], a 2.4.20 consumer compiles JVM but expects an unsupported archive diagnostic for JS, Wasm JS and Linux x64. The statement about consumption being enabled for all projects in the 2.5 notes cannot be extrapolated to all older plugins. Direct `-js` and `-linuxx64` dependencies also lose their coordinates. The [capability conflict change](https://github.com/JetBrains/kotlin/commit/8bc4ea54825940a5ff76cd6bd4c05c4b00b28b30) helps mixed dependency graphs. It does not publish aliases.

My inference is that JetBrains is reducing the number of Maven files while retaining Gradle variant selection. There is no default-switch date established by these changes. The [publication ordering fix](https://github.com/JetBrains/kotlin/commit/054c57573d509f8c2d4ca43f87a844ea0da83878) also matters with today's format. Use `withType<MavenPublication>().configureEach` for custom hooks so late publications are covered. [Vanniktech already does this][callbacks]. Its [0.37.0 release matrix][vanrelease] only reports testing through KGP 2.4.0, so test the full combination in this repo.

## Checking publication registration

Every KGround dbuild job runs [publications.init.gradle](../../checks/kar/publications.init.gradle)
during configuration. It checks the complete set of module paths and publication names in each
build. KGround publishers must register Maven Local and Central. Template publishers must
register Maven Local without Central. An empty list means the module must have no Maven
Publish plugin, publishing extension or local or Central publish task.

When adding a module or changing its targets, review its entry in that script. Changes to
Central coordinates also need a review of [verify.py](../../checks/kar/verify.py).
For a configuration-only check from the repository root, run
`gndx gradle run help --no-stage --output -- --no-configuration-cache -I "$PWD/checks/kar/publications.init.gradle"`.
For a template, add `--dir=template-full` before `--` and substitute the desired directory.

## Staged release check

Dispatch [dbuild](../../.github/workflows/dbuild.yml) on the branch under test. After the root build, [run.sh](../../checks/kar/run.sh) uses a run-specific version and a disposable signing key. The [init script](../../checks/kar/stage.init.gradle) adds a fresh file repository to projects configured for Central. Staging repeats the root registration checks before running the repository-specific tasks, including on release tags. This exercises the existing DepsKt signing workaround without production credentials.

The [verifier](../../checks/kar/verify.py) expects exactly the 27 coordinates above. It checks sources, signatures, Gradle file hashes and JVM redirects, JS and Linux API archive references, internal dependency versions and stable Kotlin requests in POM and Gradle metadata. A Kotlin preview or a change to the publication layout needs an explicit update here.

The [standalone consumer](../../checks/kar/build.gradle.kts) declares only kground. It requires Gradle metadata from the file repository for the entire pl.mareklangiewicz group. Its [common source](../../checks/kar/src/commonMain/kotlin/Consumer.kt) must compile for JVM, JS and Linux x64. Keep the consumer Kotlin plugin version aligned with DepsKt when upgrading. The [first run](https://github.com/mareklangiewicz/KGround/actions/runs/50669594902) verified consumption with four staged libraries and 16 signatures.

## Signed publication measurements

The [full staging run at 11fb232a](https://github.com/mareklangiewicz/KGround/actions/runs/50670532192/job/156353325301) verified all 148 signatures and compiled the consumer on all three targets. All three template builds passed too.

| Measure | Central 0.1.37 | Staged KAR | Reduction |
|---|---:|---:|---:|
| Coordinates | 45 | 27 | 40.0% |
| Files including signatures | 476 | 296 | 37.8% |
| Bytes including signatures | 7,544,702 | 5,197,699 | 31.1% |

For the baseline, sum file sizes in the 45 Maven Central version directories (for example [tuplek](https://repo.maven.apache.org/maven2/pl/mareklangiewicz/tuplek/0.1.37/)). Both totals include detached signatures and exclude checksum sidecars and repository indexes. The staged files compressed to 4,651,041 bytes in a test ZIP. The original Portal upload size is unknown. Source, toolchain, version strings and signing keys also changed, so the difference cannot be attributed to KAR alone.

## Release checks

On a tag push matching `v*.*.*`, [drelease][yaml] runs [`:checkReleaseTag`](../../build.gradle.kts) before the build. It requires the full GitHub ref to equal `refs/tags/v` plus the configured root project version. The same job builds and runs [signed staging](../../checks/kar/run.sh) on that checkout before uploading the app ZIP or publishing. This repeats the dbuild check even if the tagged commit never ran dbuild. Staging uses a disposable key and a synthetic version. The final Gradle invocation publishes separately with the configured version.

The [generator][workflow] passes the five signing and Central secrets only to the final publishing step. The task `publishAndReleaseToMavenCentral` [explicitly enables automatic release][ext] even with the helper's `automaticRelease = false`. There is no manual approval. Choose an unpublished version before tagging. Production signing, Portal acceptance and consumer runtime behavior remain untested.

[root]: https://repo.maven.apache.org/maven2/pl/mareklangiewicz/kground/0.1.37/kground-0.1.37.module
[jvm]: https://repo.maven.apache.org/maven2/pl/mareklangiewicz/kground-jvm/0.1.37/kground-jvm-0.1.37.module
[js]: https://repo.maven.apache.org/maven2/pl/mareklangiewicz/kground-js/0.1.37/kground-js-0.1.37.module
[linux]: https://repo.maven.apache.org/maven2/pl/mareklangiewicz/kground-linuxx64/0.1.37/kground-linuxx64-0.1.37.module
[app]: https://repo.maven.apache.org/maven2/pl/mareklangiewicz/kgroundx-app/0.1.37/kgroundx-app-0.1.37.module
[workflow]: ../../kgroundx-workflows/src/jvmMain/kotlin/workflows/MyWorkflows.kt
[yaml]: ../../.github/workflows/drelease.yml
[gradle]: https://docs.gradle.org/current/userguide/maven_plugin.html
[whatsnew]: https://kotlinlang.org/docs/whatsnew25.html
[vanrelease]: https://github.com/vanniktech/gradle-maven-publish-plugin/releases/tag/0.37.0
[layout]: https://github.com/JetBrains/kotlin/blob/v2.5.0/libraries/tools/kotlin-gradle-plugin-integration-tests/src/test/kotlin/org/jetbrains/kotlin/gradle/archive/KotlinArchivePublicationIT.kt#L38-L62
[compat]: https://github.com/JetBrains/kotlin/blob/v2.5.0/libraries/tools/kotlin-gradle-plugin-integration-tests/src/test/kotlin/org/jetbrains/kotlin/gradle/archive/KotlinArchiveConsumptionCompatibilityIT.kt#L31-L175
[pack]: https://github.com/JetBrains/kotlin/blob/v2.5.0/libraries/tools/kotlin-gradle-plugin-integration-tests/src/test/kotlin/org/jetbrains/kotlin/gradle/archive/PackKotlinArchiveTaskIT.kt#L208-L260
[full]: https://github.com/vanniktech/gradle-maven-publish-plugin/blob/0.37.0/plugin/src/main/kotlin/com/vanniktech/maven/publish/MavenPublishPlugin.kt
[base]: https://github.com/vanniktech/gradle-maven-publish-plugin/blob/0.37.0/plugin/src/main/kotlin/com/vanniktech/maven/publish/MavenPublishBasePlugin.kt
[props]: https://github.com/vanniktech/gradle-maven-publish-plugin/blob/0.37.0/plugin/src/main/kotlin/com/vanniktech/maven/publish/Properties.kt
[ext]: https://github.com/vanniktech/gradle-maven-publish-plugin/blob/0.37.0/plugin/src/main/kotlin/com/vanniktech/maven/publish/MavenPublishBaseExtension.kt
[callbacks]: https://github.com/vanniktech/gradle-maven-publish-plugin/blob/0.37.0/plugin/src/main/kotlin/com/vanniktech/maven/publish/ProjectExtensions.kt
[incident]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/docs/design/publish-intent-per-module.md
[classpath]: https://github.com/mareklangiewicz/DepsKt/blob/45a770a/templatefun/build.gradle.kts
[template]: https://github.com/mareklangiewicz/DepsKt/blob/45a770a/templatefun/src/main/kotlin/pl/mareklangiewicz/templatefun/KotlinModuleBuildTemplate.kt
[utils]: https://github.com/mareklangiewicz/DepsKt/blob/45a770a/deps/src/main/kotlin/utils/Utils.kt#L170-L227
[plugs]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Plugs.kt
[vers]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Vers.kt
[deps]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Deps.kt
