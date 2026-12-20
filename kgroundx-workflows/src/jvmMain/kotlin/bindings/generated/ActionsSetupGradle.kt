// This file was generated using action-binding-generator. Don't change it by hand, otherwise your
// changes will be overwritten with the next binding code regeneration.
// See https://github.com/typesafegithub/github-workflows-kt for more info.
@file:Suppress(
    "DataClassPrivateConstructor",
    "UNUSED_PARAMETER",
)

package io.github.typesafegithub.workflows.actions.gradle

import io.github.typesafegithub.workflows.domain.actions.Action
import io.github.typesafegithub.workflows.domain.actions.RegularAction
import java.util.LinkedHashMap
import kotlin.Boolean
import kotlin.ExposedCopyVisibility
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.toList
import kotlin.collections.toTypedArray

/**
 * Action: Setup Gradle
 *
 * Configures Gradle for GitHub actions, saving and restoring Gradle build state, and generating a dependency graph via Dependency Submission.
 *
 * [Action on GitHub](https://github.com/gradle/actions/tree/v6/setup-gradle)
 *
 * @param gradleVersion Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
 * If not provided, it is assumed that the project uses the Gradle Wrapper.
 * @param gradleVersion_Untyped Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
 * If not provided, it is assumed that the project uses the Gradle Wrapper.
 * @param cacheProvider Specifies how this action saves and restores Gradle build state between jobs.
 * 'enhanced' (default) uses the full-featured commercial caching library (gradle-actions-caching).
 * 'basic' uses a simple open-source implementation based on the GitHub Actions cache, which saves and restores Gradle User Home state only.
 * 'external' means this action does not save or restore any Gradle build state, for use when Gradle User Home is already saved and restored by another mechanism (e.g. Develocity Artifact Cache).
 * @param cacheProvider_Untyped Specifies how this action saves and restores Gradle build state between jobs.
 * 'enhanced' (default) uses the full-featured commercial caching library (gradle-actions-caching).
 * 'basic' uses a simple open-source implementation based on the GitHub Actions cache, which saves and restores Gradle User Home state only.
 * 'external' means this action does not save or restore any Gradle build state, for use when Gradle User Home is already saved and restored by another mechanism (e.g. Develocity Artifact Cache).
 * @param cacheDisabled When 'true', this action does not restore previous Gradle build state when the job starts, and does not save state at the end.
 * This does not affect Gradle's own build cache or configuration cache, which still work as configured by the build.
 * @param cacheDisabled_Untyped When 'true', this action does not restore previous Gradle build state when the job starts, and does not save state at the end.
 * This does not affect Gradle's own build cache or configuration cache, which still work as configured by the build.
 * @param cacheReadOnly When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
 * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
 * @param cacheReadOnly_Untyped When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
 * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
 * @param cacheWriteOnly When 'true', this action does not restore previous Gradle build state when the job starts, but saves state at the end.
 * Setting this to 'true' overrides cache-read-only. Not supported by the 'basic' cache provider.
 * @param cacheWriteOnly_Untyped When 'true', this action does not restore previous Gradle build state when the job starts, but saves state at the end.
 * Setting this to 'true' overrides cache-read-only. Not supported by the 'basic' cache provider.
 * @param cacheOverwriteExisting By default, if Gradle User Home already exists when the job starts, this action does not restore or save Gradle build state.
 * When 'true', previous Gradle build state is restored into the existing Gradle User Home, and state is saved at the end of the job.
 * Not supported by the 'basic' cache provider.
 * @param cacheOverwriteExisting_Untyped By default, if Gradle User Home already exists when the job starts, this action does not restore or save Gradle build state.
 * When 'true', previous Gradle build state is restored into the existing Gradle User Home, and state is saved at the end of the job.
 * Not supported by the 'basic' cache provider.
 * @param cacheEncryptionKey A base64 encoded AES key, required for this action to save and restore configuration-cache data as part of the project's Gradle build state.
 * The key is exported as 'GRADLE_ENCRYPTION_KEY' for later steps, so that Gradle uses it to encrypt the configuration cache.
 * This input does not enable Gradle's configuration cache: that is configured by the build.
 * A suitable key can be generated with `openssl rand -base64 16`.
 * @param cacheEncryptionKey_Untyped A base64 encoded AES key, required for this action to save and restore configuration-cache data as part of the project's Gradle build state.
 * The key is exported as 'GRADLE_ENCRYPTION_KEY' for later steps, so that Gradle uses it to encrypt the configuration cache.
 * This input does not enable Gradle's configuration cache: that is configured by the build.
 * A suitable key can be generated with `openssl rand -base64 16`.
 * @param cacheCleanup Specifies when this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * By default ('on-success'), cleanup is performed when all Gradle builds in the job succeed.
 * Cleanup can be disabled ('never'), or configured to run irrespective of the build outcome ('always').
 * Valid values are 'never', 'on-success' and 'always'. Not supported by the 'basic' cache provider.
 * @param cacheCleanup_Untyped Specifies when this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * By default ('on-success'), cleanup is performed when all Gradle builds in the job succeed.
 * Cleanup can be disabled ('never'), or configured to run irrespective of the build outcome ('always').
 * Valid values are 'never', 'on-success' and 'always'. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheCleanup When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * @param gradleHomeCacheCleanup_Untyped When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * @param gradleHomeCacheIncludes Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheIncludes_Untyped Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheExcludes Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheExcludes_Untyped Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param addJobSummary Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
 * @param addJobSummary_Untyped Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
 * @param addJobSummaryAsPrComment Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
 * @param addJobSummaryAsPrComment_Untyped Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
 * @param dependencyGraph Specifies if a GitHub dependency snapshot should be generated for each Gradle build, and if so, how.
 * Valid values are 'disabled' (default), 'generate', 'generate-and-submit', 'generate-submit-and-upload', 'generate-and-upload', and 'download-and-submit'.
 * @param dependencyGraph_Untyped Specifies if a GitHub dependency snapshot should be generated for each Gradle build, and if so, how.
 * Valid values are 'disabled' (default), 'generate', 'generate-and-submit', 'generate-submit-and-upload', 'generate-and-upload', and 'download-and-submit'.
 * @param dependencyGraphReportDir Specifies where the dependency graph report will be generated.
 * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
 * @param dependencyGraphReportDir_Untyped Specifies where the dependency graph report will be generated.
 * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
 * @param dependencyGraphContinueOnFailure When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
 * @param dependencyGraphContinueOnFailure_Untyped When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
 * @param dependencyGraphExcludeProjects Gradle projects that should be excluded from dependency graph (regular expression).
 * When set, any matching project will be excluded.
 * @param dependencyGraphExcludeProjects_Untyped Gradle projects that should be excluded from dependency graph (regular expression).
 * When set, any matching project will be excluded.
 * @param dependencyGraphIncludeProjects Gradle projects that should be included in dependency graph (regular expression).
 * When set, only matching projects will be included.
 * @param dependencyGraphIncludeProjects_Untyped Gradle projects that should be included in dependency graph (regular expression).
 * When set, only matching projects will be included.
 * @param dependencyGraphExcludeConfigurations Gradle configurations that should be included in dependency graph (regular expression).
 * When set, anymatching configurations will be excluded.
 * @param dependencyGraphExcludeConfigurations_Untyped Gradle configurations that should be included in dependency graph (regular expression).
 * When set, anymatching configurations will be excluded.
 * @param dependencyGraphIncludeConfigurations Gradle configurations that should be included in dependency graph (regular expression).
 * When set, only matching configurations will be included.
 * @param dependencyGraphIncludeConfigurations_Untyped Gradle configurations that should be included in dependency graph (regular expression).
 * When set, only matching configurations will be included.
 * @param artifactRetentionDays Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
 * @param artifactRetentionDays_Untyped Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
 * @param buildScanPublish Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
 * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
 * @param buildScanPublish_Untyped Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
 * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
 * @param buildScanTermsOfUseUrl The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
 * @param buildScanTermsOfUseUrl_Untyped The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
 * @param buildScanTermsOfUseAgree Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
 * @param buildScanTermsOfUseAgree_Untyped Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
 * @param develocityAccessKey Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
 * @param develocityAccessKey_Untyped Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
 * @param develocityTokenExpiry The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
 * @param develocityTokenExpiry_Untyped The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
 * @param develocityInjectionEnabled Enables Develocity injection.
 * @param develocityInjectionEnabled_Untyped Enables Develocity injection.
 * @param develocityUrl The URL of the Develocity server used by this job. It is the server that Develocity injection configures, when injection is enabled. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. Setting it does not by itself change the build.
 * @param develocityUrl_Untyped The URL of the Develocity server used by this job. It is the server that Develocity injection configures, when injection is enabled. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. Setting it does not by itself change the build.
 * @param develocityAllowUntrustedServer Allow communication with an untrusted server; set to _true_ if your Develocity instance is using a self-signed.
 * @param develocityAllowUntrustedServer_Untyped Allow communication with an untrusted server; set to _true_ if your Develocity instance is using a self-signed.
 * @param develocityCaptureFileFingerprints Enables capturing the paths and content hashes of each individual input file.
 * @param develocityCaptureFileFingerprints_Untyped Enables capturing the paths and content hashes of each individual input file.
 * @param develocityEnforceUrl Enforce the configured Develocity URL over a URL configured in the project's build; set to _true_ to enforce publication of build scans to the configured Develocity URL; a Develocity Build Cache connector without a server defined follows the enforced URL, but a server explicitly configured in the project's build is not changed.
 * @param develocityEnforceUrl_Untyped Enforce the configured Develocity URL over a URL configured in the project's build; set to _true_ to enforce publication of build scans to the configured Develocity URL; a Develocity Build Cache connector without a server defined follows the enforced URL, but a server explicitly configured in the project's build is not changed.
 * @param develocityPluginVersion The version of the Develocity Gradle plugin to apply.
 * @param develocityPluginVersion_Untyped The version of the Develocity Gradle plugin to apply.
 * @param develocityCcudPluginVersion The version of the Common Custom User Data Gradle plugin to apply, if any.
 * @param develocityCcudPluginVersion_Untyped The version of the Common Custom User Data Gradle plugin to apply, if any.
 * @param develocityEnforceBuildCache Replace a remote build cache configured in the project's build with the Develocity Build Cache connector.
 * @param develocityEnforceBuildCache_Untyped Replace a remote build cache configured in the project's build with the Develocity Build Cache connector.
 * @param develocityRemoteBuildCacheEnabled Enables the remote build cache.
 * @param develocityRemoteBuildCacheEnabled_Untyped Enables the remote build cache.
 * @param develocityRemoteBuildCachePush Store task outputs in the remote build cache.
 * @param develocityRemoteBuildCachePush_Untyped Store task outputs in the remote build cache.
 * @param develocityRemoteBuildCacheServer The URL of the remote build cache server; the Develocity server is used by default.
 * @param develocityRemoteBuildCacheServer_Untyped The URL of the remote build cache server; the Develocity server is used by default.
 * @param develocityRemoteBuildCachePath The path of the remote build cache on the server.
 * @param develocityRemoteBuildCachePath_Untyped The path of the remote build cache on the server.
 * @param develocityRemoteBuildCacheAllowInsecureProtocol Allow communication with the remote build cache over plain HTTP.
 * @param develocityRemoteBuildCacheAllowInsecureProtocol_Untyped Allow communication with the remote build cache over plain HTTP.
 * @param develocityRemoteBuildCacheAllowUntrustedServer Allow communication with an untrusted remote build cache server.
 * @param develocityRemoteBuildCacheAllowUntrustedServer_Untyped Allow communication with an untrusted remote build cache server.
 * @param develocityLocalBuildCacheEnabled Enables the local build cache.
 * @param develocityLocalBuildCacheEnabled_Untyped Enables the local build cache.
 * @param develocityLocalBuildCachePush Store task outputs in the local build cache.
 * @param develocityLocalBuildCachePush_Untyped Store task outputs in the local build cache.
 * @param gradlePluginRepositoryUrl The URL of the repository to use when resolving the Develocity and CCUD plugins; the Gradle Plugin Portal is used by default.
 * @param gradlePluginRepositoryUrl_Untyped The URL of the repository to use when resolving the Develocity and CCUD plugins; the Gradle Plugin Portal is used by default.
 * @param gradlePluginRepositoryUsername The username for the repository URL to use when resolving the Develocity and CCUD.
 * @param gradlePluginRepositoryUsername_Untyped The username for the repository URL to use when resolving the Develocity and CCUD.
 * @param gradlePluginRepositoryPassword The password for the repository URL to use when resolving the Develocity and CCUD plugins; Consider using secrets to pass the value to this variable.
 * @param gradlePluginRepositoryPassword_Untyped The password for the repository URL to use when resolving the Develocity and CCUD plugins; Consider using secrets to pass the value to this variable.
 * @param validateWrappers When 'true' (the default) the action will automatically validate all wrapper jars found in the repository.
 * If the wrapper checksums are not valid, the action will fail.
 * @param validateWrappers_Untyped When 'true' (the default) the action will automatically validate all wrapper jars found in the repository.
 * If the wrapper checksums are not valid, the action will fail.
 * @param allowSnapshotWrappers When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
 * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
 * @param allowSnapshotWrappers_Untyped When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
 * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
 * @param arguments Gradle command line arguments (supports multi-line input)
 * @param arguments_Untyped Gradle command line arguments (supports multi-line input)
 * @param gradleHomeCacheStrictMatch When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
 * @param gradleHomeCacheStrictMatch_Untyped When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
 * @param workflowJobContext Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
 * @param workflowJobContext_Untyped Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
 * @param githubToken The GitHub token used to authenticate when submitting via the Dependency Submission API.
 * @param githubToken_Untyped The GitHub token used to authenticate when submitting via the Dependency Submission API.
 * @param _customInputs Type-unsafe map where you can put any inputs that are not yet supported by the binding
 * @param _customVersion Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
 */
@ExposedCopyVisibility
public data class ActionsSetupGradle private constructor(
    /**
     * Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
     * If not provided, it is assumed that the project uses the Gradle Wrapper.
     */
    public val gradleVersion: String? = null,
    /**
     * Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
     * If not provided, it is assumed that the project uses the Gradle Wrapper.
     */
    public val gradleVersion_Untyped: String? = null,
    /**
     * Specifies how this action saves and restores Gradle build state between jobs.
     * 'enhanced' (default) uses the full-featured commercial caching library (gradle-actions-caching).
     * 'basic' uses a simple open-source implementation based on the GitHub Actions cache, which saves and restores Gradle User Home state only.
     * 'external' means this action does not save or restore any Gradle build state, for use when Gradle User Home is already saved and restored by another mechanism (e.g. Develocity Artifact Cache).
     */
    public val cacheProvider: ActionsSetupGradle.CacheProvider? = null,
    /**
     * Specifies how this action saves and restores Gradle build state between jobs.
     * 'enhanced' (default) uses the full-featured commercial caching library (gradle-actions-caching).
     * 'basic' uses a simple open-source implementation based on the GitHub Actions cache, which saves and restores Gradle User Home state only.
     * 'external' means this action does not save or restore any Gradle build state, for use when Gradle User Home is already saved and restored by another mechanism (e.g. Develocity Artifact Cache).
     */
    public val cacheProvider_Untyped: String? = null,
    /**
     * When 'true', this action does not restore previous Gradle build state when the job starts, and does not save state at the end.
     * This does not affect Gradle's own build cache or configuration cache, which still work as configured by the build.
     */
    public val cacheDisabled: Boolean? = null,
    /**
     * When 'true', this action does not restore previous Gradle build state when the job starts, and does not save state at the end.
     * This does not affect Gradle's own build cache or configuration cache, which still work as configured by the build.
     */
    public val cacheDisabled_Untyped: String? = null,
    /**
     * When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
     * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
     */
    public val cacheReadOnly: Boolean? = null,
    /**
     * When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
     * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
     */
    public val cacheReadOnly_Untyped: String? = null,
    /**
     * When 'true', this action does not restore previous Gradle build state when the job starts, but saves state at the end.
     * Setting this to 'true' overrides cache-read-only. Not supported by the 'basic' cache provider.
     */
    public val cacheWriteOnly: Boolean? = null,
    /**
     * When 'true', this action does not restore previous Gradle build state when the job starts, but saves state at the end.
     * Setting this to 'true' overrides cache-read-only. Not supported by the 'basic' cache provider.
     */
    public val cacheWriteOnly_Untyped: String? = null,
    /**
     * By default, if Gradle User Home already exists when the job starts, this action does not restore or save Gradle build state.
     * When 'true', previous Gradle build state is restored into the existing Gradle User Home, and state is saved at the end of the job.
     * Not supported by the 'basic' cache provider.
     */
    public val cacheOverwriteExisting: Boolean? = null,
    /**
     * By default, if Gradle User Home already exists when the job starts, this action does not restore or save Gradle build state.
     * When 'true', previous Gradle build state is restored into the existing Gradle User Home, and state is saved at the end of the job.
     * Not supported by the 'basic' cache provider.
     */
    public val cacheOverwriteExisting_Untyped: String? = null,
    /**
     * A base64 encoded AES key, required for this action to save and restore configuration-cache data as part of the project's Gradle build state.
     * The key is exported as 'GRADLE_ENCRYPTION_KEY' for later steps, so that Gradle uses it to encrypt the configuration cache.
     * This input does not enable Gradle's configuration cache: that is configured by the build.
     * A suitable key can be generated with `openssl rand -base64 16`.
     */
    public val cacheEncryptionKey: String? = null,
    /**
     * A base64 encoded AES key, required for this action to save and restore configuration-cache data as part of the project's Gradle build state.
     * The key is exported as 'GRADLE_ENCRYPTION_KEY' for later steps, so that Gradle uses it to encrypt the configuration cache.
     * This input does not enable Gradle's configuration cache: that is configured by the build.
     * A suitable key can be generated with `openssl rand -base64 16`.
     */
    public val cacheEncryptionKey_Untyped: String? = null,
    /**
     * Specifies when this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
     * By default ('on-success'), cleanup is performed when all Gradle builds in the job succeed.
     * Cleanup can be disabled ('never'), or configured to run irrespective of the build outcome ('always').
     * Valid values are 'never', 'on-success' and 'always'. Not supported by the 'basic' cache provider.
     */
    public val cacheCleanup: ActionsSetupGradle.CacheCleanup? = null,
    /**
     * Specifies when this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
     * By default ('on-success'), cleanup is performed when all Gradle builds in the job succeed.
     * Cleanup can be disabled ('never'), or configured to run irrespective of the build outcome ('always').
     * Valid values are 'never', 'on-success' and 'always'. Not supported by the 'basic' cache provider.
     */
    public val cacheCleanup_Untyped: String? = null,
    /**
     * When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
     */
    public val gradleHomeCacheCleanup: Boolean? = null,
    /**
     * When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
     */
    public val gradleHomeCacheCleanup_Untyped: String? = null,
    /**
     * Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheIncludes: List<String>? = null,
    /**
     * Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheIncludes_Untyped: String? = null,
    /**
     * Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheExcludes: List<String>? = null,
    /**
     * Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheExcludes_Untyped: String? = null,
    /**
     * Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
     */
    public val addJobSummary: ActionsSetupGradle.AddJobSummary? = null,
    /**
     * Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
     */
    public val addJobSummary_Untyped: String? = null,
    /**
     * Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
     */
    public val addJobSummaryAsPrComment: ActionsSetupGradle.AddJobSummaryAsPrComment? = null,
    /**
     * Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
     */
    public val addJobSummaryAsPrComment_Untyped: String? = null,
    /**
     * Specifies if a GitHub dependency snapshot should be generated for each Gradle build, and if so, how.
     * Valid values are 'disabled' (default), 'generate', 'generate-and-submit', 'generate-submit-and-upload', 'generate-and-upload', and 'download-and-submit'.
     */
    public val dependencyGraph: ActionsSetupGradle.DependencyGraph? = null,
    /**
     * Specifies if a GitHub dependency snapshot should be generated for each Gradle build, and if so, how.
     * Valid values are 'disabled' (default), 'generate', 'generate-and-submit', 'generate-submit-and-upload', 'generate-and-upload', and 'download-and-submit'.
     */
    public val dependencyGraph_Untyped: String? = null,
    /**
     * Specifies where the dependency graph report will be generated.
     * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
     */
    public val dependencyGraphReportDir: String? = null,
    /**
     * Specifies where the dependency graph report will be generated.
     * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
     */
    public val dependencyGraphReportDir_Untyped: String? = null,
    /**
     * When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
     */
    public val dependencyGraphContinueOnFailure: Boolean? = null,
    /**
     * When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
     */
    public val dependencyGraphContinueOnFailure_Untyped: String? = null,
    /**
     * Gradle projects that should be excluded from dependency graph (regular expression).
     * When set, any matching project will be excluded.
     */
    public val dependencyGraphExcludeProjects: String? = null,
    /**
     * Gradle projects that should be excluded from dependency graph (regular expression).
     * When set, any matching project will be excluded.
     */
    public val dependencyGraphExcludeProjects_Untyped: String? = null,
    /**
     * Gradle projects that should be included in dependency graph (regular expression).
     * When set, only matching projects will be included.
     */
    public val dependencyGraphIncludeProjects: String? = null,
    /**
     * Gradle projects that should be included in dependency graph (regular expression).
     * When set, only matching projects will be included.
     */
    public val dependencyGraphIncludeProjects_Untyped: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, anymatching configurations will be excluded.
     */
    public val dependencyGraphExcludeConfigurations: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, anymatching configurations will be excluded.
     */
    public val dependencyGraphExcludeConfigurations_Untyped: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, only matching configurations will be included.
     */
    public val dependencyGraphIncludeConfigurations: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, only matching configurations will be included.
     */
    public val dependencyGraphIncludeConfigurations_Untyped: String? = null,
    /**
     * Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
     */
    public val artifactRetentionDays: Int? = null,
    /**
     * Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
     */
    public val artifactRetentionDays_Untyped: String? = null,
    /**
     * Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
     * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
     */
    public val buildScanPublish: Boolean? = null,
    /**
     * Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
     * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
     */
    public val buildScanPublish_Untyped: String? = null,
    /**
     * The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
     */
    public val buildScanTermsOfUseUrl: ActionsSetupGradle.BuildScanTermsOfUseUrl? = null,
    /**
     * The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
     */
    public val buildScanTermsOfUseUrl_Untyped: String? = null,
    /**
     * Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
     */
    public val buildScanTermsOfUseAgree: ActionsSetupGradle.BuildScanTermsOfUseAgree? = null,
    /**
     * Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
     */
    public val buildScanTermsOfUseAgree_Untyped: String? = null,
    /**
     * Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
     */
    public val develocityAccessKey: String? = null,
    /**
     * Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
     */
    public val develocityAccessKey_Untyped: String? = null,
    /**
     * The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
     */
    public val develocityTokenExpiry: Int? = null,
    /**
     * The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
     */
    public val develocityTokenExpiry_Untyped: String? = null,
    /**
     * Enables Develocity injection.
     */
    public val develocityInjectionEnabled: Boolean? = null,
    /**
     * Enables Develocity injection.
     */
    public val develocityInjectionEnabled_Untyped: String? = null,
    /**
     * The URL of the Develocity server used by this job. It is the server that Develocity injection configures, when injection is enabled. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. Setting it does not by itself change the build.
     */
    public val develocityUrl: String? = null,
    /**
     * The URL of the Develocity server used by this job. It is the server that Develocity injection configures, when injection is enabled. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. Setting it does not by itself change the build.
     */
    public val develocityUrl_Untyped: String? = null,
    /**
     * Allow communication with an untrusted server; set to _true_ if your Develocity instance is using a self-signed.
     */
    public val develocityAllowUntrustedServer: Boolean? = null,
    /**
     * Allow communication with an untrusted server; set to _true_ if your Develocity instance is using a self-signed.
     */
    public val develocityAllowUntrustedServer_Untyped: String? = null,
    /**
     * Enables capturing the paths and content hashes of each individual input file.
     */
    public val develocityCaptureFileFingerprints: Boolean? = null,
    /**
     * Enables capturing the paths and content hashes of each individual input file.
     */
    public val develocityCaptureFileFingerprints_Untyped: String? = null,
    /**
     * Enforce the configured Develocity URL over a URL configured in the project's build; set to _true_ to enforce publication of build scans to the configured Develocity URL; a Develocity Build Cache connector without a server defined follows the enforced URL, but a server explicitly configured in the project's build is not changed.
     */
    public val develocityEnforceUrl: Boolean? = null,
    /**
     * Enforce the configured Develocity URL over a URL configured in the project's build; set to _true_ to enforce publication of build scans to the configured Develocity URL; a Develocity Build Cache connector without a server defined follows the enforced URL, but a server explicitly configured in the project's build is not changed.
     */
    public val develocityEnforceUrl_Untyped: String? = null,
    /**
     * The version of the Develocity Gradle plugin to apply.
     */
    public val develocityPluginVersion: String? = null,
    /**
     * The version of the Develocity Gradle plugin to apply.
     */
    public val develocityPluginVersion_Untyped: String? = null,
    /**
     * The version of the Common Custom User Data Gradle plugin to apply, if any.
     */
    public val develocityCcudPluginVersion: String? = null,
    /**
     * The version of the Common Custom User Data Gradle plugin to apply, if any.
     */
    public val develocityCcudPluginVersion_Untyped: String? = null,
    /**
     * Replace a remote build cache configured in the project's build with the Develocity Build Cache connector.
     */
    public val develocityEnforceBuildCache: Boolean? = null,
    /**
     * Replace a remote build cache configured in the project's build with the Develocity Build Cache connector.
     */
    public val develocityEnforceBuildCache_Untyped: String? = null,
    /**
     * Enables the remote build cache.
     */
    public val develocityRemoteBuildCacheEnabled: Boolean? = null,
    /**
     * Enables the remote build cache.
     */
    public val develocityRemoteBuildCacheEnabled_Untyped: String? = null,
    /**
     * Store task outputs in the remote build cache.
     */
    public val develocityRemoteBuildCachePush: Boolean? = null,
    /**
     * Store task outputs in the remote build cache.
     */
    public val develocityRemoteBuildCachePush_Untyped: String? = null,
    /**
     * The URL of the remote build cache server; the Develocity server is used by default.
     */
    public val develocityRemoteBuildCacheServer: String? = null,
    /**
     * The URL of the remote build cache server; the Develocity server is used by default.
     */
    public val develocityRemoteBuildCacheServer_Untyped: String? = null,
    /**
     * The path of the remote build cache on the server.
     */
    public val develocityRemoteBuildCachePath: String? = null,
    /**
     * The path of the remote build cache on the server.
     */
    public val develocityRemoteBuildCachePath_Untyped: String? = null,
    /**
     * Allow communication with the remote build cache over plain HTTP.
     */
    public val develocityRemoteBuildCacheAllowInsecureProtocol: Boolean? = null,
    /**
     * Allow communication with the remote build cache over plain HTTP.
     */
    public val develocityRemoteBuildCacheAllowInsecureProtocol_Untyped: String? = null,
    /**
     * Allow communication with an untrusted remote build cache server.
     */
    public val develocityRemoteBuildCacheAllowUntrustedServer: Boolean? = null,
    /**
     * Allow communication with an untrusted remote build cache server.
     */
    public val develocityRemoteBuildCacheAllowUntrustedServer_Untyped: String? = null,
    /**
     * Enables the local build cache.
     */
    public val develocityLocalBuildCacheEnabled: Boolean? = null,
    /**
     * Enables the local build cache.
     */
    public val develocityLocalBuildCacheEnabled_Untyped: String? = null,
    /**
     * Store task outputs in the local build cache.
     */
    public val develocityLocalBuildCachePush: Boolean? = null,
    /**
     * Store task outputs in the local build cache.
     */
    public val develocityLocalBuildCachePush_Untyped: String? = null,
    /**
     * The URL of the repository to use when resolving the Develocity and CCUD plugins; the Gradle Plugin Portal is used by default.
     */
    public val gradlePluginRepositoryUrl: String? = null,
    /**
     * The URL of the repository to use when resolving the Develocity and CCUD plugins; the Gradle Plugin Portal is used by default.
     */
    public val gradlePluginRepositoryUrl_Untyped: String? = null,
    /**
     * The username for the repository URL to use when resolving the Develocity and CCUD.
     */
    public val gradlePluginRepositoryUsername: String? = null,
    /**
     * The username for the repository URL to use when resolving the Develocity and CCUD.
     */
    public val gradlePluginRepositoryUsername_Untyped: String? = null,
    /**
     * The password for the repository URL to use when resolving the Develocity and CCUD plugins; Consider using secrets to pass the value to this variable.
     */
    public val gradlePluginRepositoryPassword: String? = null,
    /**
     * The password for the repository URL to use when resolving the Develocity and CCUD plugins; Consider using secrets to pass the value to this variable.
     */
    public val gradlePluginRepositoryPassword_Untyped: String? = null,
    /**
     * When 'true' (the default) the action will automatically validate all wrapper jars found in the repository.
     * If the wrapper checksums are not valid, the action will fail.
     */
    public val validateWrappers: Boolean? = null,
    /**
     * When 'true' (the default) the action will automatically validate all wrapper jars found in the repository.
     * If the wrapper checksums are not valid, the action will fail.
     */
    public val validateWrappers_Untyped: String? = null,
    /**
     * When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
     * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
     */
    public val allowSnapshotWrappers: Boolean? = null,
    /**
     * When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
     * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
     */
    public val allowSnapshotWrappers_Untyped: String? = null,
    /**
     * Gradle command line arguments (supports multi-line input)
     */
    public val arguments: List<String>? = null,
    /**
     * Gradle command line arguments (supports multi-line input)
     */
    public val arguments_Untyped: String? = null,
    /**
     * When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
     */
    public val gradleHomeCacheStrictMatch: Boolean? = null,
    /**
     * When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
     */
    public val gradleHomeCacheStrictMatch_Untyped: String? = null,
    /**
     * Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
     */
    public val workflowJobContext: String? = null,
    /**
     * Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
     */
    public val workflowJobContext_Untyped: String? = null,
    /**
     * The GitHub token used to authenticate when submitting via the Dependency Submission API.
     */
    public val githubToken: String? = null,
    /**
     * The GitHub token used to authenticate when submitting via the Dependency Submission API.
     */
    public val githubToken_Untyped: String? = null,
    /**
     * Type-unsafe map where you can put any inputs that are not yet supported by the binding
     */
    public val _customInputs: Map<String, String> = mapOf(),
    /**
     * Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
     */
    public val _customVersion: String? = null,
) : RegularAction<ActionsSetupGradle.Outputs>("gradle", "actions/setup-gradle", _customVersion ?: "v6") {
    init {
        require(!((gradleVersion != null) && (gradleVersion_Untyped != null))) {
            "Only gradleVersion or gradleVersion_Untyped must be set, but not both"
        }

        require(!((cacheProvider != null) && (cacheProvider_Untyped != null))) {
            "Only cacheProvider or cacheProvider_Untyped must be set, but not both"
        }

        require(!((cacheDisabled != null) && (cacheDisabled_Untyped != null))) {
            "Only cacheDisabled or cacheDisabled_Untyped must be set, but not both"
        }

        require(!((cacheReadOnly != null) && (cacheReadOnly_Untyped != null))) {
            "Only cacheReadOnly or cacheReadOnly_Untyped must be set, but not both"
        }

        require(!((cacheWriteOnly != null) && (cacheWriteOnly_Untyped != null))) {
            "Only cacheWriteOnly or cacheWriteOnly_Untyped must be set, but not both"
        }

        require(!((cacheOverwriteExisting != null) && (cacheOverwriteExisting_Untyped != null))) {
            "Only cacheOverwriteExisting or cacheOverwriteExisting_Untyped must be set, but not both"
        }

        require(!((cacheEncryptionKey != null) && (cacheEncryptionKey_Untyped != null))) {
            "Only cacheEncryptionKey or cacheEncryptionKey_Untyped must be set, but not both"
        }

        require(!((cacheCleanup != null) && (cacheCleanup_Untyped != null))) {
            "Only cacheCleanup or cacheCleanup_Untyped must be set, but not both"
        }

        require(!((gradleHomeCacheCleanup != null) && (gradleHomeCacheCleanup_Untyped != null))) {
            "Only gradleHomeCacheCleanup or gradleHomeCacheCleanup_Untyped must be set, but not both"
        }

        require(!((gradleHomeCacheIncludes != null) && (gradleHomeCacheIncludes_Untyped != null))) {
            "Only gradleHomeCacheIncludes or gradleHomeCacheIncludes_Untyped must be set, but not both"
        }

        require(!((gradleHomeCacheExcludes != null) && (gradleHomeCacheExcludes_Untyped != null))) {
            "Only gradleHomeCacheExcludes or gradleHomeCacheExcludes_Untyped must be set, but not both"
        }

        require(!((addJobSummary != null) && (addJobSummary_Untyped != null))) {
            "Only addJobSummary or addJobSummary_Untyped must be set, but not both"
        }

        require(!((addJobSummaryAsPrComment != null) && (addJobSummaryAsPrComment_Untyped != null))) {
            "Only addJobSummaryAsPrComment or addJobSummaryAsPrComment_Untyped must be set, but not both"
        }

        require(!((dependencyGraph != null) && (dependencyGraph_Untyped != null))) {
            "Only dependencyGraph or dependencyGraph_Untyped must be set, but not both"
        }

        require(!((dependencyGraphReportDir != null) && (dependencyGraphReportDir_Untyped != null))) {
            "Only dependencyGraphReportDir or dependencyGraphReportDir_Untyped must be set, but not both"
        }

        require(!((dependencyGraphContinueOnFailure != null) && (dependencyGraphContinueOnFailure_Untyped != null))) {
            "Only dependencyGraphContinueOnFailure or dependencyGraphContinueOnFailure_Untyped must be set, but not both"
        }

        require(!((dependencyGraphExcludeProjects != null) && (dependencyGraphExcludeProjects_Untyped != null))) {
            "Only dependencyGraphExcludeProjects or dependencyGraphExcludeProjects_Untyped must be set, but not both"
        }

        require(!((dependencyGraphIncludeProjects != null) && (dependencyGraphIncludeProjects_Untyped != null))) {
            "Only dependencyGraphIncludeProjects or dependencyGraphIncludeProjects_Untyped must be set, but not both"
        }

        require(!((dependencyGraphExcludeConfigurations != null) && (dependencyGraphExcludeConfigurations_Untyped != null))) {
            "Only dependencyGraphExcludeConfigurations or dependencyGraphExcludeConfigurations_Untyped must be set, but not both"
        }

        require(!((dependencyGraphIncludeConfigurations != null) && (dependencyGraphIncludeConfigurations_Untyped != null))) {
            "Only dependencyGraphIncludeConfigurations or dependencyGraphIncludeConfigurations_Untyped must be set, but not both"
        }

        require(!((artifactRetentionDays != null) && (artifactRetentionDays_Untyped != null))) {
            "Only artifactRetentionDays or artifactRetentionDays_Untyped must be set, but not both"
        }

        require(!((buildScanPublish != null) && (buildScanPublish_Untyped != null))) {
            "Only buildScanPublish or buildScanPublish_Untyped must be set, but not both"
        }

        require(!((buildScanTermsOfUseUrl != null) && (buildScanTermsOfUseUrl_Untyped != null))) {
            "Only buildScanTermsOfUseUrl or buildScanTermsOfUseUrl_Untyped must be set, but not both"
        }

        require(!((buildScanTermsOfUseAgree != null) && (buildScanTermsOfUseAgree_Untyped != null))) {
            "Only buildScanTermsOfUseAgree or buildScanTermsOfUseAgree_Untyped must be set, but not both"
        }

        require(!((develocityAccessKey != null) && (develocityAccessKey_Untyped != null))) {
            "Only develocityAccessKey or develocityAccessKey_Untyped must be set, but not both"
        }

        require(!((develocityTokenExpiry != null) && (develocityTokenExpiry_Untyped != null))) {
            "Only develocityTokenExpiry or develocityTokenExpiry_Untyped must be set, but not both"
        }

        require(!((develocityInjectionEnabled != null) && (develocityInjectionEnabled_Untyped != null))) {
            "Only develocityInjectionEnabled or develocityInjectionEnabled_Untyped must be set, but not both"
        }

        require(!((develocityUrl != null) && (develocityUrl_Untyped != null))) {
            "Only develocityUrl or develocityUrl_Untyped must be set, but not both"
        }

        require(!((develocityAllowUntrustedServer != null) && (develocityAllowUntrustedServer_Untyped != null))) {
            "Only develocityAllowUntrustedServer or develocityAllowUntrustedServer_Untyped must be set, but not both"
        }

        require(!((develocityCaptureFileFingerprints != null) && (develocityCaptureFileFingerprints_Untyped != null))) {
            "Only develocityCaptureFileFingerprints or develocityCaptureFileFingerprints_Untyped must be set, but not both"
        }

        require(!((develocityEnforceUrl != null) && (develocityEnforceUrl_Untyped != null))) {
            "Only develocityEnforceUrl or develocityEnforceUrl_Untyped must be set, but not both"
        }

        require(!((develocityPluginVersion != null) && (develocityPluginVersion_Untyped != null))) {
            "Only develocityPluginVersion or develocityPluginVersion_Untyped must be set, but not both"
        }

        require(!((develocityCcudPluginVersion != null) && (develocityCcudPluginVersion_Untyped != null))) {
            "Only develocityCcudPluginVersion or develocityCcudPluginVersion_Untyped must be set, but not both"
        }

        require(!((develocityEnforceBuildCache != null) && (develocityEnforceBuildCache_Untyped != null))) {
            "Only develocityEnforceBuildCache or develocityEnforceBuildCache_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCacheEnabled != null) && (develocityRemoteBuildCacheEnabled_Untyped != null))) {
            "Only develocityRemoteBuildCacheEnabled or develocityRemoteBuildCacheEnabled_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCachePush != null) && (develocityRemoteBuildCachePush_Untyped != null))) {
            "Only develocityRemoteBuildCachePush or develocityRemoteBuildCachePush_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCacheServer != null) && (develocityRemoteBuildCacheServer_Untyped != null))) {
            "Only develocityRemoteBuildCacheServer or develocityRemoteBuildCacheServer_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCachePath != null) && (develocityRemoteBuildCachePath_Untyped != null))) {
            "Only develocityRemoteBuildCachePath or develocityRemoteBuildCachePath_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCacheAllowInsecureProtocol != null) && (develocityRemoteBuildCacheAllowInsecureProtocol_Untyped != null))) {
            "Only develocityRemoteBuildCacheAllowInsecureProtocol or develocityRemoteBuildCacheAllowInsecureProtocol_Untyped must be set, but not both"
        }

        require(!((develocityRemoteBuildCacheAllowUntrustedServer != null) && (develocityRemoteBuildCacheAllowUntrustedServer_Untyped != null))) {
            "Only develocityRemoteBuildCacheAllowUntrustedServer or develocityRemoteBuildCacheAllowUntrustedServer_Untyped must be set, but not both"
        }

        require(!((develocityLocalBuildCacheEnabled != null) && (develocityLocalBuildCacheEnabled_Untyped != null))) {
            "Only develocityLocalBuildCacheEnabled or develocityLocalBuildCacheEnabled_Untyped must be set, but not both"
        }

        require(!((develocityLocalBuildCachePush != null) && (develocityLocalBuildCachePush_Untyped != null))) {
            "Only develocityLocalBuildCachePush or develocityLocalBuildCachePush_Untyped must be set, but not both"
        }

        require(!((gradlePluginRepositoryUrl != null) && (gradlePluginRepositoryUrl_Untyped != null))) {
            "Only gradlePluginRepositoryUrl or gradlePluginRepositoryUrl_Untyped must be set, but not both"
        }

        require(!((gradlePluginRepositoryUsername != null) && (gradlePluginRepositoryUsername_Untyped != null))) {
            "Only gradlePluginRepositoryUsername or gradlePluginRepositoryUsername_Untyped must be set, but not both"
        }

        require(!((gradlePluginRepositoryPassword != null) && (gradlePluginRepositoryPassword_Untyped != null))) {
            "Only gradlePluginRepositoryPassword or gradlePluginRepositoryPassword_Untyped must be set, but not both"
        }

        require(!((validateWrappers != null) && (validateWrappers_Untyped != null))) {
            "Only validateWrappers or validateWrappers_Untyped must be set, but not both"
        }

        require(!((allowSnapshotWrappers != null) && (allowSnapshotWrappers_Untyped != null))) {
            "Only allowSnapshotWrappers or allowSnapshotWrappers_Untyped must be set, but not both"
        }

        require(!((arguments != null) && (arguments_Untyped != null))) {
            "Only arguments or arguments_Untyped must be set, but not both"
        }

        require(!((gradleHomeCacheStrictMatch != null) && (gradleHomeCacheStrictMatch_Untyped != null))) {
            "Only gradleHomeCacheStrictMatch or gradleHomeCacheStrictMatch_Untyped must be set, but not both"
        }

        require(!((workflowJobContext != null) && (workflowJobContext_Untyped != null))) {
            "Only workflowJobContext or workflowJobContext_Untyped must be set, but not both"
        }

        require(!((githubToken != null) && (githubToken_Untyped != null))) {
            "Only githubToken or githubToken_Untyped must be set, but not both"
        }
    }

    public constructor(
        vararg pleaseUseNamedArguments: Unit,
        gradleVersion: String? = null,
        gradleVersion_Untyped: String? = null,
        cacheProvider: ActionsSetupGradle.CacheProvider? = null,
        cacheProvider_Untyped: String? = null,
        cacheDisabled: Boolean? = null,
        cacheDisabled_Untyped: String? = null,
        cacheReadOnly: Boolean? = null,
        cacheReadOnly_Untyped: String? = null,
        cacheWriteOnly: Boolean? = null,
        cacheWriteOnly_Untyped: String? = null,
        cacheOverwriteExisting: Boolean? = null,
        cacheOverwriteExisting_Untyped: String? = null,
        cacheEncryptionKey: String? = null,
        cacheEncryptionKey_Untyped: String? = null,
        cacheCleanup: ActionsSetupGradle.CacheCleanup? = null,
        cacheCleanup_Untyped: String? = null,
        gradleHomeCacheCleanup: Boolean? = null,
        gradleHomeCacheCleanup_Untyped: String? = null,
        gradleHomeCacheIncludes: List<String>? = null,
        gradleHomeCacheIncludes_Untyped: String? = null,
        gradleHomeCacheExcludes: List<String>? = null,
        gradleHomeCacheExcludes_Untyped: String? = null,
        addJobSummary: ActionsSetupGradle.AddJobSummary? = null,
        addJobSummary_Untyped: String? = null,
        addJobSummaryAsPrComment: ActionsSetupGradle.AddJobSummaryAsPrComment? = null,
        addJobSummaryAsPrComment_Untyped: String? = null,
        dependencyGraph: ActionsSetupGradle.DependencyGraph? = null,
        dependencyGraph_Untyped: String? = null,
        dependencyGraphReportDir: String? = null,
        dependencyGraphReportDir_Untyped: String? = null,
        dependencyGraphContinueOnFailure: Boolean? = null,
        dependencyGraphContinueOnFailure_Untyped: String? = null,
        dependencyGraphExcludeProjects: String? = null,
        dependencyGraphExcludeProjects_Untyped: String? = null,
        dependencyGraphIncludeProjects: String? = null,
        dependencyGraphIncludeProjects_Untyped: String? = null,
        dependencyGraphExcludeConfigurations: String? = null,
        dependencyGraphExcludeConfigurations_Untyped: String? = null,
        dependencyGraphIncludeConfigurations: String? = null,
        dependencyGraphIncludeConfigurations_Untyped: String? = null,
        artifactRetentionDays: Int? = null,
        artifactRetentionDays_Untyped: String? = null,
        buildScanPublish: Boolean? = null,
        buildScanPublish_Untyped: String? = null,
        buildScanTermsOfUseUrl: ActionsSetupGradle.BuildScanTermsOfUseUrl? = null,
        buildScanTermsOfUseUrl_Untyped: String? = null,
        buildScanTermsOfUseAgree: ActionsSetupGradle.BuildScanTermsOfUseAgree? = null,
        buildScanTermsOfUseAgree_Untyped: String? = null,
        develocityAccessKey: String? = null,
        develocityAccessKey_Untyped: String? = null,
        develocityTokenExpiry: Int? = null,
        develocityTokenExpiry_Untyped: String? = null,
        develocityInjectionEnabled: Boolean? = null,
        develocityInjectionEnabled_Untyped: String? = null,
        develocityUrl: String? = null,
        develocityUrl_Untyped: String? = null,
        develocityAllowUntrustedServer: Boolean? = null,
        develocityAllowUntrustedServer_Untyped: String? = null,
        develocityCaptureFileFingerprints: Boolean? = null,
        develocityCaptureFileFingerprints_Untyped: String? = null,
        develocityEnforceUrl: Boolean? = null,
        develocityEnforceUrl_Untyped: String? = null,
        develocityPluginVersion: String? = null,
        develocityPluginVersion_Untyped: String? = null,
        develocityCcudPluginVersion: String? = null,
        develocityCcudPluginVersion_Untyped: String? = null,
        develocityEnforceBuildCache: Boolean? = null,
        develocityEnforceBuildCache_Untyped: String? = null,
        develocityRemoteBuildCacheEnabled: Boolean? = null,
        develocityRemoteBuildCacheEnabled_Untyped: String? = null,
        develocityRemoteBuildCachePush: Boolean? = null,
        develocityRemoteBuildCachePush_Untyped: String? = null,
        develocityRemoteBuildCacheServer: String? = null,
        develocityRemoteBuildCacheServer_Untyped: String? = null,
        develocityRemoteBuildCachePath: String? = null,
        develocityRemoteBuildCachePath_Untyped: String? = null,
        develocityRemoteBuildCacheAllowInsecureProtocol: Boolean? = null,
        develocityRemoteBuildCacheAllowInsecureProtocol_Untyped: String? = null,
        develocityRemoteBuildCacheAllowUntrustedServer: Boolean? = null,
        develocityRemoteBuildCacheAllowUntrustedServer_Untyped: String? = null,
        develocityLocalBuildCacheEnabled: Boolean? = null,
        develocityLocalBuildCacheEnabled_Untyped: String? = null,
        develocityLocalBuildCachePush: Boolean? = null,
        develocityLocalBuildCachePush_Untyped: String? = null,
        gradlePluginRepositoryUrl: String? = null,
        gradlePluginRepositoryUrl_Untyped: String? = null,
        gradlePluginRepositoryUsername: String? = null,
        gradlePluginRepositoryUsername_Untyped: String? = null,
        gradlePluginRepositoryPassword: String? = null,
        gradlePluginRepositoryPassword_Untyped: String? = null,
        validateWrappers: Boolean? = null,
        validateWrappers_Untyped: String? = null,
        allowSnapshotWrappers: Boolean? = null,
        allowSnapshotWrappers_Untyped: String? = null,
        arguments: List<String>? = null,
        arguments_Untyped: String? = null,
        gradleHomeCacheStrictMatch: Boolean? = null,
        gradleHomeCacheStrictMatch_Untyped: String? = null,
        workflowJobContext: String? = null,
        workflowJobContext_Untyped: String? = null,
        githubToken: String? = null,
        githubToken_Untyped: String? = null,
        _customInputs: Map<String, String> = mapOf(),
        _customVersion: String? = null,
    ) : this(gradleVersion = gradleVersion, gradleVersion_Untyped = gradleVersion_Untyped, cacheProvider = cacheProvider, cacheProvider_Untyped = cacheProvider_Untyped, cacheDisabled = cacheDisabled, cacheDisabled_Untyped = cacheDisabled_Untyped, cacheReadOnly = cacheReadOnly, cacheReadOnly_Untyped = cacheReadOnly_Untyped, cacheWriteOnly = cacheWriteOnly, cacheWriteOnly_Untyped = cacheWriteOnly_Untyped, cacheOverwriteExisting = cacheOverwriteExisting, cacheOverwriteExisting_Untyped = cacheOverwriteExisting_Untyped, cacheEncryptionKey = cacheEncryptionKey, cacheEncryptionKey_Untyped = cacheEncryptionKey_Untyped, cacheCleanup = cacheCleanup, cacheCleanup_Untyped = cacheCleanup_Untyped, gradleHomeCacheCleanup = gradleHomeCacheCleanup, gradleHomeCacheCleanup_Untyped = gradleHomeCacheCleanup_Untyped, gradleHomeCacheIncludes = gradleHomeCacheIncludes, gradleHomeCacheIncludes_Untyped = gradleHomeCacheIncludes_Untyped, gradleHomeCacheExcludes = gradleHomeCacheExcludes, gradleHomeCacheExcludes_Untyped = gradleHomeCacheExcludes_Untyped, addJobSummary = addJobSummary, addJobSummary_Untyped = addJobSummary_Untyped, addJobSummaryAsPrComment = addJobSummaryAsPrComment, addJobSummaryAsPrComment_Untyped = addJobSummaryAsPrComment_Untyped, dependencyGraph = dependencyGraph, dependencyGraph_Untyped = dependencyGraph_Untyped, dependencyGraphReportDir = dependencyGraphReportDir, dependencyGraphReportDir_Untyped = dependencyGraphReportDir_Untyped, dependencyGraphContinueOnFailure = dependencyGraphContinueOnFailure, dependencyGraphContinueOnFailure_Untyped = dependencyGraphContinueOnFailure_Untyped, dependencyGraphExcludeProjects = dependencyGraphExcludeProjects, dependencyGraphExcludeProjects_Untyped = dependencyGraphExcludeProjects_Untyped, dependencyGraphIncludeProjects = dependencyGraphIncludeProjects, dependencyGraphIncludeProjects_Untyped = dependencyGraphIncludeProjects_Untyped, dependencyGraphExcludeConfigurations = dependencyGraphExcludeConfigurations, dependencyGraphExcludeConfigurations_Untyped = dependencyGraphExcludeConfigurations_Untyped, dependencyGraphIncludeConfigurations = dependencyGraphIncludeConfigurations, dependencyGraphIncludeConfigurations_Untyped = dependencyGraphIncludeConfigurations_Untyped, artifactRetentionDays = artifactRetentionDays, artifactRetentionDays_Untyped = artifactRetentionDays_Untyped, buildScanPublish = buildScanPublish, buildScanPublish_Untyped = buildScanPublish_Untyped, buildScanTermsOfUseUrl = buildScanTermsOfUseUrl, buildScanTermsOfUseUrl_Untyped = buildScanTermsOfUseUrl_Untyped, buildScanTermsOfUseAgree = buildScanTermsOfUseAgree, buildScanTermsOfUseAgree_Untyped = buildScanTermsOfUseAgree_Untyped, develocityAccessKey = develocityAccessKey, develocityAccessKey_Untyped = develocityAccessKey_Untyped, develocityTokenExpiry = develocityTokenExpiry, develocityTokenExpiry_Untyped = develocityTokenExpiry_Untyped, develocityInjectionEnabled = develocityInjectionEnabled, develocityInjectionEnabled_Untyped = develocityInjectionEnabled_Untyped, develocityUrl = develocityUrl, develocityUrl_Untyped = develocityUrl_Untyped, develocityAllowUntrustedServer = develocityAllowUntrustedServer, develocityAllowUntrustedServer_Untyped = develocityAllowUntrustedServer_Untyped, develocityCaptureFileFingerprints = develocityCaptureFileFingerprints, develocityCaptureFileFingerprints_Untyped = develocityCaptureFileFingerprints_Untyped, develocityEnforceUrl = develocityEnforceUrl, develocityEnforceUrl_Untyped = develocityEnforceUrl_Untyped, develocityPluginVersion = develocityPluginVersion, develocityPluginVersion_Untyped = develocityPluginVersion_Untyped, develocityCcudPluginVersion = develocityCcudPluginVersion, develocityCcudPluginVersion_Untyped = develocityCcudPluginVersion_Untyped, develocityEnforceBuildCache = develocityEnforceBuildCache, develocityEnforceBuildCache_Untyped = develocityEnforceBuildCache_Untyped, develocityRemoteBuildCacheEnabled = develocityRemoteBuildCacheEnabled, develocityRemoteBuildCacheEnabled_Untyped = develocityRemoteBuildCacheEnabled_Untyped, develocityRemoteBuildCachePush = develocityRemoteBuildCachePush, develocityRemoteBuildCachePush_Untyped = develocityRemoteBuildCachePush_Untyped, develocityRemoteBuildCacheServer = develocityRemoteBuildCacheServer, develocityRemoteBuildCacheServer_Untyped = develocityRemoteBuildCacheServer_Untyped, develocityRemoteBuildCachePath = develocityRemoteBuildCachePath, develocityRemoteBuildCachePath_Untyped = develocityRemoteBuildCachePath_Untyped, develocityRemoteBuildCacheAllowInsecureProtocol = develocityRemoteBuildCacheAllowInsecureProtocol, develocityRemoteBuildCacheAllowInsecureProtocol_Untyped = develocityRemoteBuildCacheAllowInsecureProtocol_Untyped, develocityRemoteBuildCacheAllowUntrustedServer = develocityRemoteBuildCacheAllowUntrustedServer, develocityRemoteBuildCacheAllowUntrustedServer_Untyped = develocityRemoteBuildCacheAllowUntrustedServer_Untyped, develocityLocalBuildCacheEnabled = develocityLocalBuildCacheEnabled, develocityLocalBuildCacheEnabled_Untyped = develocityLocalBuildCacheEnabled_Untyped, develocityLocalBuildCachePush = develocityLocalBuildCachePush, develocityLocalBuildCachePush_Untyped = develocityLocalBuildCachePush_Untyped, gradlePluginRepositoryUrl = gradlePluginRepositoryUrl, gradlePluginRepositoryUrl_Untyped = gradlePluginRepositoryUrl_Untyped, gradlePluginRepositoryUsername = gradlePluginRepositoryUsername, gradlePluginRepositoryUsername_Untyped = gradlePluginRepositoryUsername_Untyped, gradlePluginRepositoryPassword = gradlePluginRepositoryPassword, gradlePluginRepositoryPassword_Untyped = gradlePluginRepositoryPassword_Untyped, validateWrappers = validateWrappers, validateWrappers_Untyped = validateWrappers_Untyped, allowSnapshotWrappers = allowSnapshotWrappers, allowSnapshotWrappers_Untyped = allowSnapshotWrappers_Untyped, arguments = arguments, arguments_Untyped = arguments_Untyped, gradleHomeCacheStrictMatch = gradleHomeCacheStrictMatch, gradleHomeCacheStrictMatch_Untyped = gradleHomeCacheStrictMatch_Untyped, workflowJobContext = workflowJobContext, workflowJobContext_Untyped = workflowJobContext_Untyped, githubToken = githubToken, githubToken_Untyped = githubToken_Untyped, _customInputs = _customInputs, _customVersion = _customVersion)

    @Suppress("SpreadOperator")
    override fun toYamlArguments(): LinkedHashMap<String, String> = linkedMapOf(
        *listOfNotNull(
            gradleVersion?.let { "gradle-version" to it },
            gradleVersion_Untyped?.let { "gradle-version" to it },
            cacheProvider?.let { "cache-provider" to it.stringValue },
            cacheProvider_Untyped?.let { "cache-provider" to it },
            cacheDisabled?.let { "cache-disabled" to it.toString() },
            cacheDisabled_Untyped?.let { "cache-disabled" to it },
            cacheReadOnly?.let { "cache-read-only" to it.toString() },
            cacheReadOnly_Untyped?.let { "cache-read-only" to it },
            cacheWriteOnly?.let { "cache-write-only" to it.toString() },
            cacheWriteOnly_Untyped?.let { "cache-write-only" to it },
            cacheOverwriteExisting?.let { "cache-overwrite-existing" to it.toString() },
            cacheOverwriteExisting_Untyped?.let { "cache-overwrite-existing" to it },
            cacheEncryptionKey?.let { "cache-encryption-key" to it },
            cacheEncryptionKey_Untyped?.let { "cache-encryption-key" to it },
            cacheCleanup?.let { "cache-cleanup" to it.stringValue },
            cacheCleanup_Untyped?.let { "cache-cleanup" to it },
            gradleHomeCacheCleanup?.let { "gradle-home-cache-cleanup" to it.toString() },
            gradleHomeCacheCleanup_Untyped?.let { "gradle-home-cache-cleanup" to it },
            gradleHomeCacheIncludes?.let { "gradle-home-cache-includes" to it.joinToString("\n") },
            gradleHomeCacheIncludes_Untyped?.let { "gradle-home-cache-includes" to it },
            gradleHomeCacheExcludes?.let { "gradle-home-cache-excludes" to it.joinToString("\n") },
            gradleHomeCacheExcludes_Untyped?.let { "gradle-home-cache-excludes" to it },
            addJobSummary?.let { "add-job-summary" to it.stringValue },
            addJobSummary_Untyped?.let { "add-job-summary" to it },
            addJobSummaryAsPrComment?.let { "add-job-summary-as-pr-comment" to it.stringValue },
            addJobSummaryAsPrComment_Untyped?.let { "add-job-summary-as-pr-comment" to it },
            dependencyGraph?.let { "dependency-graph" to it.stringValue },
            dependencyGraph_Untyped?.let { "dependency-graph" to it },
            dependencyGraphReportDir?.let { "dependency-graph-report-dir" to it },
            dependencyGraphReportDir_Untyped?.let { "dependency-graph-report-dir" to it },
            dependencyGraphContinueOnFailure?.let { "dependency-graph-continue-on-failure" to it.toString() },
            dependencyGraphContinueOnFailure_Untyped?.let { "dependency-graph-continue-on-failure" to it },
            dependencyGraphExcludeProjects?.let { "dependency-graph-exclude-projects" to it },
            dependencyGraphExcludeProjects_Untyped?.let { "dependency-graph-exclude-projects" to it },
            dependencyGraphIncludeProjects?.let { "dependency-graph-include-projects" to it },
            dependencyGraphIncludeProjects_Untyped?.let { "dependency-graph-include-projects" to it },
            dependencyGraphExcludeConfigurations?.let { "dependency-graph-exclude-configurations" to it },
            dependencyGraphExcludeConfigurations_Untyped?.let { "dependency-graph-exclude-configurations" to it },
            dependencyGraphIncludeConfigurations?.let { "dependency-graph-include-configurations" to it },
            dependencyGraphIncludeConfigurations_Untyped?.let { "dependency-graph-include-configurations" to it },
            artifactRetentionDays?.let { "artifact-retention-days" to it.toString() },
            artifactRetentionDays_Untyped?.let { "artifact-retention-days" to it },
            buildScanPublish?.let { "build-scan-publish" to it.toString() },
            buildScanPublish_Untyped?.let { "build-scan-publish" to it },
            buildScanTermsOfUseUrl?.let { "build-scan-terms-of-use-url" to it.stringValue },
            buildScanTermsOfUseUrl_Untyped?.let { "build-scan-terms-of-use-url" to it },
            buildScanTermsOfUseAgree?.let { "build-scan-terms-of-use-agree" to it.stringValue },
            buildScanTermsOfUseAgree_Untyped?.let { "build-scan-terms-of-use-agree" to it },
            develocityAccessKey?.let { "develocity-access-key" to it },
            develocityAccessKey_Untyped?.let { "develocity-access-key" to it },
            develocityTokenExpiry?.let { "develocity-token-expiry" to it.toString() },
            develocityTokenExpiry_Untyped?.let { "develocity-token-expiry" to it },
            develocityInjectionEnabled?.let { "develocity-injection-enabled" to it.toString() },
            develocityInjectionEnabled_Untyped?.let { "develocity-injection-enabled" to it },
            develocityUrl?.let { "develocity-url" to it },
            develocityUrl_Untyped?.let { "develocity-url" to it },
            develocityAllowUntrustedServer?.let { "develocity-allow-untrusted-server" to it.toString() },
            develocityAllowUntrustedServer_Untyped?.let { "develocity-allow-untrusted-server" to it },
            develocityCaptureFileFingerprints?.let { "develocity-capture-file-fingerprints" to it.toString() },
            develocityCaptureFileFingerprints_Untyped?.let { "develocity-capture-file-fingerprints" to it },
            develocityEnforceUrl?.let { "develocity-enforce-url" to it.toString() },
            develocityEnforceUrl_Untyped?.let { "develocity-enforce-url" to it },
            develocityPluginVersion?.let { "develocity-plugin-version" to it },
            develocityPluginVersion_Untyped?.let { "develocity-plugin-version" to it },
            develocityCcudPluginVersion?.let { "develocity-ccud-plugin-version" to it },
            develocityCcudPluginVersion_Untyped?.let { "develocity-ccud-plugin-version" to it },
            develocityEnforceBuildCache?.let { "develocity-enforce-build-cache" to it.toString() },
            develocityEnforceBuildCache_Untyped?.let { "develocity-enforce-build-cache" to it },
            develocityRemoteBuildCacheEnabled?.let { "develocity-remote-build-cache-enabled" to it.toString() },
            develocityRemoteBuildCacheEnabled_Untyped?.let { "develocity-remote-build-cache-enabled" to it },
            develocityRemoteBuildCachePush?.let { "develocity-remote-build-cache-push" to it.toString() },
            develocityRemoteBuildCachePush_Untyped?.let { "develocity-remote-build-cache-push" to it },
            develocityRemoteBuildCacheServer?.let { "develocity-remote-build-cache-server" to it },
            develocityRemoteBuildCacheServer_Untyped?.let { "develocity-remote-build-cache-server" to it },
            develocityRemoteBuildCachePath?.let { "develocity-remote-build-cache-path" to it },
            develocityRemoteBuildCachePath_Untyped?.let { "develocity-remote-build-cache-path" to it },
            develocityRemoteBuildCacheAllowInsecureProtocol?.let { "develocity-remote-build-cache-allow-insecure-protocol" to it.toString() },
            develocityRemoteBuildCacheAllowInsecureProtocol_Untyped?.let { "develocity-remote-build-cache-allow-insecure-protocol" to it },
            develocityRemoteBuildCacheAllowUntrustedServer?.let { "develocity-remote-build-cache-allow-untrusted-server" to it.toString() },
            develocityRemoteBuildCacheAllowUntrustedServer_Untyped?.let { "develocity-remote-build-cache-allow-untrusted-server" to it },
            develocityLocalBuildCacheEnabled?.let { "develocity-local-build-cache-enabled" to it.toString() },
            develocityLocalBuildCacheEnabled_Untyped?.let { "develocity-local-build-cache-enabled" to it },
            develocityLocalBuildCachePush?.let { "develocity-local-build-cache-push" to it.toString() },
            develocityLocalBuildCachePush_Untyped?.let { "develocity-local-build-cache-push" to it },
            gradlePluginRepositoryUrl?.let { "gradle-plugin-repository-url" to it },
            gradlePluginRepositoryUrl_Untyped?.let { "gradle-plugin-repository-url" to it },
            gradlePluginRepositoryUsername?.let { "gradle-plugin-repository-username" to it },
            gradlePluginRepositoryUsername_Untyped?.let { "gradle-plugin-repository-username" to it },
            gradlePluginRepositoryPassword?.let { "gradle-plugin-repository-password" to it },
            gradlePluginRepositoryPassword_Untyped?.let { "gradle-plugin-repository-password" to it },
            validateWrappers?.let { "validate-wrappers" to it.toString() },
            validateWrappers_Untyped?.let { "validate-wrappers" to it },
            allowSnapshotWrappers?.let { "allow-snapshot-wrappers" to it.toString() },
            allowSnapshotWrappers_Untyped?.let { "allow-snapshot-wrappers" to it },
            arguments?.let { "arguments" to it.joinToString(" ") },
            arguments_Untyped?.let { "arguments" to it },
            gradleHomeCacheStrictMatch?.let { "gradle-home-cache-strict-match" to it.toString() },
            gradleHomeCacheStrictMatch_Untyped?.let { "gradle-home-cache-strict-match" to it },
            workflowJobContext?.let { "workflow-job-context" to it },
            workflowJobContext_Untyped?.let { "workflow-job-context" to it },
            githubToken?.let { "github-token" to it },
            githubToken_Untyped?.let { "github-token" to it },
            *_customInputs.toList().toTypedArray(),
        ).toTypedArray()
    )

    override fun buildOutputObject(stepId: String): Outputs = Outputs(stepId)

    public sealed class CacheProvider(
        public val stringValue: String,
    ) {
        public object Basic : ActionsSetupGradle.CacheProvider("basic")

        public object Enhanced : ActionsSetupGradle.CacheProvider("enhanced")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.CacheProvider(customStringValue)
    }

    public sealed class CacheCleanup(
        public val stringValue: String,
    ) {
        public object Always : ActionsSetupGradle.CacheCleanup("always")

        public object Never : ActionsSetupGradle.CacheCleanup("never")

        public object OnSuccess : ActionsSetupGradle.CacheCleanup("on-success")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.CacheCleanup(customStringValue)
    }

    public sealed class AddJobSummary(
        public val stringValue: String,
    ) {
        public object Always : ActionsSetupGradle.AddJobSummary("always")

        public object Never : ActionsSetupGradle.AddJobSummary("never")

        public object OnFailure : ActionsSetupGradle.AddJobSummary("on-failure")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.AddJobSummary(customStringValue)
    }

    public sealed class AddJobSummaryAsPrComment(
        public val stringValue: String,
    ) {
        public object Always : ActionsSetupGradle.AddJobSummaryAsPrComment("always")

        public object Never : ActionsSetupGradle.AddJobSummaryAsPrComment("never")

        public object OnFailure : ActionsSetupGradle.AddJobSummaryAsPrComment("on-failure")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.AddJobSummaryAsPrComment(customStringValue)
    }

    public sealed class DependencyGraph(
        public val stringValue: String,
    ) {
        public object Disabled : ActionsSetupGradle.DependencyGraph("disabled")

        public object DownloadAndSubmit : ActionsSetupGradle.DependencyGraph("download-and-submit")

        public object Generate : ActionsSetupGradle.DependencyGraph("generate")

        public object GenerateAndSubmit : ActionsSetupGradle.DependencyGraph("generate-and-submit")

        public object GenerateAndUpload : ActionsSetupGradle.DependencyGraph("generate-and-upload")

        public object GenerateSubmitAndUpload : ActionsSetupGradle.DependencyGraph("generate-submit-and-upload")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.DependencyGraph(customStringValue)
    }

    public sealed class BuildScanTermsOfUseUrl(
        public val stringValue: String,
    ) {
        public object HttpsGradleComHelpLegalTermsOfUse : ActionsSetupGradle.BuildScanTermsOfUseUrl("https://gradle.com/help/legal-terms-of-use")

        public object HttpsGradleComTermsOfService : ActionsSetupGradle.BuildScanTermsOfUseUrl("https://gradle.com/terms-of-service")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.BuildScanTermsOfUseUrl(customStringValue)
    }

    public sealed class BuildScanTermsOfUseAgree(
        public val stringValue: String,
    ) {
        public object Yes : ActionsSetupGradle.BuildScanTermsOfUseAgree("yes")

        public class Custom(
            customStringValue: String,
        ) : ActionsSetupGradle.BuildScanTermsOfUseAgree(customStringValue)
    }

    public class Outputs(
        stepId: String,
    ) : Action.Outputs(stepId) {
        /**
         * Link to the Build Scan® generated by a Gradle build. Note that this output applies to a Step executing Gradle, not to the `setup-gradle` Step itself.
         */
        public val buildScanUrl: String = "steps.$stepId.outputs.build-scan-url"

        /**
         * Path to the GitHub Dependency Graph snapshot file generated by a Gradle build. Note that this output applies to a Step executing Gradle, not to the `setup-gradle` Step itself.
         */
        public val dependencyGraphFile: String = "steps.$stepId.outputs.dependency-graph-file"

        /**
         * Version of Gradle that was setup by the action
         */
        public val gradleVersion: String = "steps.$stepId.outputs.gradle-version"
    }
}
