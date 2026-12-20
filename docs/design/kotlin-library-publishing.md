# Simplifying Kotlin library publishing

Research snapshot, 2026-12-20 · [KGround 58aedf16](https://github.com/mareklangiewicz/KGround/tree/58aedf16) · [DepsKt a02b1da](https://github.com/mareklangiewicz/DepsKt/tree/a02b1da)

**Keep the current Maven layout for the next release.** Keep one explicit decision per module and let DepsKt apply the publishing plugin when that module opts in. First add a check of the artifacts an external consumer sees. The latest release gives a concrete reason to do this.

## What users actually receive

I fetched the 0.1.37 Gradle Module Metadata from Maven Central for all 15 projects in [settings](../../settings.gradle.kts), then checked the 31 target modules. Fourteen roots and all 31 targets returned metadata. The [upue-test metadata URL](https://repo.maven.apache.org/maven2/pl/mareklangiewicz/upue-test/0.1.37/upue-test-0.1.37.module) returned 404, as expected. The three template builds are separate.

| Published projects | Current Maven coordinates | With Kotlin Archive on the nine three-target projects |
|---|---:|---:|
| [abcdk](../../abcdk/build.gradle.kts), tuplek, upue, kground, kground-io, kgroundx, kgroundx-io, kommand-line, [kommand-samples](../../kommand-samples/build.gradle.kts) | 9 × 4 = 36 | 9 × 2 = 18 |
| [kgroundx-maintenance](../../kgroundx-maintenance/build.gradle.kts), kgroundx-experiments, kgroundx-workflows, kgroundx-jupyter, all JVM-only KMP | 4 × 2 = 8 | 8 |
| [kgroundx-app](../../kgroundx-app/build.gradle.kts), plain JVM | 1 | 1 |
| **Total** | **45** | **27 projected** |

These are distinct artifact IDs at one version. The projection removes the separate JS and Linux x64 modules based on [JetBrains' publication test][layout]. It says nothing about the exact bundle size or build time. The app and samples both explicitly opt in. Preserve them unless their users can migrate. Converting the four JVM-only KMP libraries to plain JVM would save just four IDs and could break direct `-jvm` consumers.

**All 45 files request `org.jetbrains.kotlin:kotlin-stdlib:2.5.0-Beta1` in the first variant.** See the [root][root], [JVM][jvm], [JS][js], [Linux][linux] and [app][app] examples. This is a dependency request, not proof of the version resolved by every consumer. The root records Gradle 9.7.1. Today's tree still says 0.1.37 but uses [Gradle 9.9.4](../../gradle/wrapper/gradle-wrapper.properties) and DepsKt 0.4.75, which selects Kotlin **2.5.0** and vanniktech **0.37.0** through [Plugs.kt][plugs], [Vers.kt][vers] and [Deps.kt][deps]. Verify stable dependencies in a freshly generated publication under a new version. Updating the checkout cannot change 0.1.37 on Central.

To reproduce the inventory, read the first variant's `dependencies` and collect distinct `variants[].available-at.module` from each root. Fetch each target's own `.module` using its artifact ID in both the directory and filename. Count by request path because target metadata can refer back to the root in `component`. The check covered metadata, not signatures or every binary.

## Simplify the shared build first

1. **Keep `publish = LibPublish(toCentral = true)` visible.** The [USpek incident][incident] explains why platform flags and copied plugin headers are bad places for release intent. Preserve `null` for unpublished modules, `LibPublish()` for local publishing, and artifact ID overrides. Let KGP create the variants and vanniktech handle Central, as in [JetBrains' tutorial](https://kotlinlang.org/docs/multiplatform/multiplatform-publish-libraries-to-maven.html). Version 0.37.0 [already reduces checksum files and logs deployment IDs][vanrelease].
2. **Make that call the only setup needed in ordinary modules.** Today the [root](../../build.gradle.kts) resolves the plugin to avoid a version conflict, each [module](../../kground/build.gradle.kts) applies it again, and [templatefun][template] checks for it. Yet [templatefun already depends on the implementation][classpath]. Pilot `pluginManager.apply("com.vanniktech.maven.publish")` inside the non-null branch of `defaultPublishingOrNot`, before configuring the extension. Remove the corresponding plugin request and unused import from the pilot module. Once all requests are gone, test removing the root version declaration too. Keep explicit plugin requests where scripts use generated DSL accessors. Test published and composite DepsKt, JVM, KMP, Jupyter and the Android templates before syncing regions. This is a proposed change, not a verified classpath fix.
3. **Check the negative case.** [upue-test](../../upue-test/build.gradle.kts) applies the full plugin despite omitting `LibPublish`. The [full plugin][full] applies its [base][base], which applies Gradle Maven Publish. KGP can therefore still create [local publication tasks][gradle]. Also, [a global `mavenCentralPublishing=true`][props] can enable Central independently of the helper. I found no such setting in the tracked build. Avoid it across these repos. Assert no Central tasks for this module today and no Maven publications after removing the plugin. Switching to the base plugin everywhere would still apply Maven Publish.
4. **Separate local credential handling from CI.** [DepsKt][utils] expands `override:file:…` via project properties, then reconfigures signing using `findProperty`. [Vanniktech][ext] still reads `providers.gradleProperty`. CI already provides standard environment variables. Test that path with a disposable signing key and no workaround. Keep the local fallback until file-based users have moved to supplying those variables before Gradle starts. Remove debug logging of override paths and secret-derived hashes. Keep signing required for real releases.

## What changed upstream

The November research note `kotlin-mpp-library-publishing.md` captured the RC. Three details matter now.

- **UKlibs has an actual deletion commit.** On December 15 JetBrains [removed the remaining prototype](https://github.com/JetBrains/kotlin/commit/f8573490340701e4d2484da1a24af1355cf236f9), deleting 2,794 lines. This is upstream development after [2.5.0](https://github.com/JetBrains/kotlin/releases/tag/v2.5.0). There is no reason to build a UKlib adapter.
- **Kotlin Archive is in stable 2.5.0, with experimental publishing.** The [release notes][whatsnew] describe a compressed archive. The [wiring change](https://github.com/JetBrains/kotlin/commit/917ed21ff2b297956411d31bd01e8cb299e803c6), [sources change](https://github.com/JetBrains/kotlin/commit/4a4e90a060c58f6737e5aa393237195b677ea927) and [tagged test][layout] show the actual Maven result. The fixture has root and JVM modules. The root carries `.kar.xz`, sources JAR, POM, Gradle metadata and tooling JSON in place of the old main JAR layout. [Packing tests][pack] inspect common and platform KLIB contents. Keep validation aware of the selected format. Preserve Gradle metadata and avoid manually attaching an empty root JAR.
- **Older consumers are the deciding constraint.** In [JetBrains' compatibility test][compat], a 2.4.20 consumer compiles JVM but expects an unsupported archive diagnostic for JS, Wasm JS and Linux x64. The statement about consumption being enabled for all projects in the 2.5 notes cannot be extrapolated to all older plugins. Direct `-js` and `-linuxx64` dependencies also lose their coordinates. The [capability conflict change](https://github.com/JetBrains/kotlin/commit/8bc4ea54825940a5ff76cd6bd4c05c4b00b28b30) helps mixed dependency graphs. It does not publish aliases.

My inference is that JetBrains is reducing the number of Maven files while retaining Gradle variant selection. There is no default-switch date established by these changes. The [publication ordering fix](https://github.com/JetBrains/kotlin/commit/054c57573d509f8c2d4ca43f87a844ea0da83878) also matters with today's format. Use `withType<MavenPublication>().configureEach` for custom hooks so late publications are covered. [Vanniktech already does this][callbacks]. Its [0.37.0 release matrix][vanrelease] only reports testing through KGP 2.4.0, so test the full combination in this repo.

## A release check worth building

Put the shared mechanics in DepsKt and the GitHub job in [MyWorkflows.kt][workflow]. Regenerate [drelease.yml][yaml] from the DSL. Today a matching tag builds, uploads the app ZIP and runs `publishAndReleaseToMavenCentral`. That task [explicitly enables automatic release][ext] even with the helper's `automaticRelease = false`. There is no manual approval between those steps.

1. On GitHub, publish to a clean, named file repository with a unique test version. Use only its repository-specific tasks, never the aggregate `publish` that [includes remote repositories][gradle]. Use disposable signing credentials for signing tests. Keep production credentials out of this job. On tags check that the tag equals `v` plus the configured version, and scope the five existing secrets to the final publishing step.
2. Compare the output to the table above. Fail on extra or missing coordinates, unresolved `available-at` paths, missing sources or signatures, or intra-repo dependencies pointing at a different version. Inspect POM and module dependency requests for Kotlin prereleases on stable tags. Allow exceptions deliberately if following Kotlin previews is part of the release policy.
3. Compile a separate consumer against `pl.mareklangiewicz:kground` using that repository exclusively for the test coordinates. Exercise the [transitive APIs](../../kground/build.gradle.kts) of abcdk, tuplek and upue on JVM, JS and Linux x64. No composite substitution, local Maven cache fallback or project dependencies. Establish the oldest supported consumer with the current layout first. A 2.4.20 control failure could also reflect compiler or dependency changes.
4. Run a second, isolated experiment on a small module such as tuplek with `kotlin { publishing { publicationFormat.set(KotlinPublicationFormat.KOTLIN_ARCHIVE) } }` [as documented][whatsnew]. Compare archive and classic builds from the same commit using 2.5.0 and the oldest supported consumer. Check the actual signed files, direct target coordinates, mixed dependencies and bundle size. Adopt only once the supported consumers work and the removed IDs have a migration plan. Keep the switch out of shared defaults until then.

This investigation read source, tests and published metadata. It did not run a Gradle build, publish a candidate or change release behavior.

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
[classpath]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/templatefun/build.gradle.kts
[template]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/templatefun/src/main/kotlin/pl/mareklangiewicz/templatefun/KotlinModuleBuildTemplate.kt
[utils]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/utils/Utils.kt#L170-L227
[plugs]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Plugs.kt
[vers]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Vers.kt
[deps]: https://github.com/mareklangiewicz/DepsKt/blob/a02b1da/deps/src/main/kotlin/deps/Deps.kt
