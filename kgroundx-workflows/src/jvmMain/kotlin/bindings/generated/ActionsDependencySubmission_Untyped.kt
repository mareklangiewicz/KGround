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
import kotlin.Deprecated
import kotlin.ExposedCopyVisibility
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.Map
import kotlin.collections.toList
import kotlin.collections.toTypedArray

/**
 * ```text
 * !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
 * !!!                             WARNING                             !!!
 * !!!                                                                 !!!
 * !!! This action binding has no typings provided. All inputs will    !!!
 * !!! have a default type of String.                                  !!!
 * !!! To be able to use this action in a type-safe way, ask the       !!!
 * !!! action's owner to provide the typings using                     !!!
 * !!!                                                                 !!!
 * !!! https://github.com/typesafegithub/github-actions-typing         !!!
 * !!!                                                                 !!!
 * !!! or if it's impossible, contribute typings to a community-driven !!!
 * !!!                                                                 !!!
 * !!! https://github.com/typesafegithub/github-actions-typing-catalog !!!
 * !!!                                                                 !!!
 * !!! This '_Untyped' binding will be available even once the typings !!!
 * !!! are added.                                                      !!!
 * !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
 * ```
 *
 * Action: Gradle Dependency Submission
 *
 * Generates a dependency graph for a Gradle project and submits it via the Dependency Submission API
 *
 * [Action on GitHub](https://github.com/gradle/actions/tree/v6/dependency-submission)
 *
 * @param gradleVersion_Untyped Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
 * If not provided, it is assumed that the project uses the Gradle Wrapper.
 * @param buildRootDirectory_Untyped Path to the root directory of the build. Default is the root of the GitHub workspace.
 * @param dependencyResolutionTask_Untyped Task(s) that should be executed in order to resolve all project dependencies.
 * By default, the built-in `:ForceDependencyResolutionPlugin_resolveAllDependencies` task is executed.
 * @param additionalArguments_Untyped Additional arguments to pass to Gradle when generating the dependency graph.
 * For example, `--no-configuration-cache --stacktrace`.
 * @param cacheProvider_Untyped Specifies how this action saves and restores Gradle build state between jobs.
 * 'enhanced' (default) uses the full-featured commercial caching library (gradle-actions-caching).
 * 'basic' uses a simple open-source implementation based on the GitHub Actions cache, which saves and restores Gradle User Home state only.
 * 'external' means this action does not save or restore any Gradle build state, for use when Gradle User Home is already saved and restored by another mechanism (e.g. Develocity Artifact Cache).
 * @param cacheDisabled_Untyped When 'true', this action does not restore previous Gradle build state when the job starts, and does not save state at the end.
 * This does not affect Gradle's own build cache or configuration cache, which still work as configured by the build.
 * @param cacheReadOnly_Untyped When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
 * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
 * @param cacheWriteOnly_Untyped When 'true', this action does not restore previous Gradle build state when the job starts, but saves state at the end.
 * Setting this to 'true' overrides cache-read-only. Not supported by the 'basic' cache provider.
 * @param cacheOverwriteExisting_Untyped By default, if Gradle User Home already exists when the job starts, this action does not restore or save Gradle build state.
 * When 'true', previous Gradle build state is restored into the existing Gradle User Home, and state is saved at the end of the job.
 * Not supported by the 'basic' cache provider.
 * @param cacheEncryptionKey_Untyped A base64 encoded AES key, required for this action to save and restore configuration-cache data as part of the project's Gradle build state.
 * The key is exported as 'GRADLE_ENCRYPTION_KEY' for later steps, so that Gradle uses it to encrypt the configuration cache.
 * This input does not enable Gradle's configuration cache: that is configured by the build.
 * A suitable key can be generated with `openssl rand -base64 16`.
 * @param cacheCleanup_Untyped Specifies when this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * By default ('on-success'), cleanup is performed when all Gradle builds in the job succeed.
 * Cleanup can be disabled ('never'), or configured to run irrespective of the build outcome ('always').
 * Valid values are 'never', 'on-success' and 'always'. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheCleanup_Untyped When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
 * @param gradleHomeCacheIncludes_Untyped Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param gradleHomeCacheExcludes_Untyped Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
 * @param addJobSummary_Untyped Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
 * @param addJobSummaryAsPrComment_Untyped Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
 * @param dependencyGraph_Untyped Specifies how the dependency-graph should be handled by this action.
 * By default a dependency-graph will be generated, submitted to the dependency-submission API, and saved as a workflow artifact.
 * Valid values are:
 *   'generate-and-submit': Generates a dependency graph for the project and submits it in the same Job.
 *   'generate-submit-and-upload (default)': As per 'generate-and-submit', but also saves the dependency graph as a workflow artifact.
 *   'generate-and-upload': Generates a dependency graph for the project and saves it as a workflow artifact. Does not submit it to the repository.
 *   'download-and-submit': Retrieves a previously saved dependency-graph and submits it to the repository.
 *
 * Use `generate-and-submit` if you prefer not to save the dependency-graph as a workflow artifact.
 * The `generate-and-upload` and `download-and-submit` options are designed to be used in an untrusted workflow scenario,
 * where the workflow generating the dependency-graph cannot (or should not) be given the `contents: write` permissions
 * required to submit via the Dependency Submission API.
 * @param dependencyGraphReportDir_Untyped Specifies where the dependency graph report will be generated.
 * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
 * @param dependencyGraphContinueOnFailure_Untyped When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
 * @param dependencyGraphExcludeProjects_Untyped Gradle projects that should be excluded from dependency graph (regular expression).
 * When set, any matching project will be excluded.
 * @param dependencyGraphIncludeProjects_Untyped Gradle projects that should be included in dependency graph (regular expression).
 * When set, only matching projects will be included.
 * @param dependencyGraphExcludeConfigurations_Untyped Gradle configurations that should be included in dependency graph (regular expression).
 * When set, anymatching configurations will be excluded.
 * @param dependencyGraphIncludeConfigurations_Untyped Gradle configurations that should be included in dependency graph (regular expression).
 * When set, only matching configurations will be included.
 * @param artifactRetentionDays_Untyped Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
 * @param buildScanPublish_Untyped Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
 * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
 * @param buildScanTermsOfUseUrl_Untyped The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
 * @param buildScanTermsOfUseAgree_Untyped Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
 * @param develocityAccessKey_Untyped Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
 * @param develocityTokenExpiry_Untyped The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
 * @param develocityUrl_Untyped The URL of the Develocity server used by this job. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. When `build-scan-publish` is enabled, the injected Develocity plugin publishes Build Scans to this server instead of scans.gradle.com. Otherwise, setting it does not change the build.
 * @param develocityAllowUntrustedServer_Untyped Allow communication with an untrusted Develocity server; set to _true_ if your Develocity instance is using a self-signed certificate. Applies when obtaining a short-lived access token, and to Build Scans published with `build-scan-publish`.
 * @param validateWrappers_Untyped When 'true' the action will automatically validate all wrapper jars found in the repository.
 * If the wrapper checksums are not valid, the action will fail.
 * @param allowSnapshotWrappers_Untyped When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
 * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
 * @param gradleHomeCacheStrictMatch_Untyped When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
 * @param workflowJobContext_Untyped Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
 * @param githubToken_Untyped The GitHub token used to authenticate when submitting via the Dependency Submission API.
 * @param _customInputs Type-unsafe map where you can put any inputs that are not yet supported by the binding
 * @param _customVersion Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
 */
@Deprecated(
    "Use the typed class instead",
    ReplaceWith("ActionsDependencySubmission"),
)
@ExposedCopyVisibility
public data class ActionsDependencySubmission_Untyped private constructor(
    /**
     * Gradle version to use. If specified, this Gradle version will be downloaded, added to the PATH and used for invoking Gradle.
     * If not provided, it is assumed that the project uses the Gradle Wrapper.
     */
    public val gradleVersion_Untyped: String? = null,
    /**
     * Path to the root directory of the build. Default is the root of the GitHub workspace.
     */
    public val buildRootDirectory_Untyped: String? = null,
    /**
     * Task(s) that should be executed in order to resolve all project dependencies.
     * By default, the built-in `:ForceDependencyResolutionPlugin_resolveAllDependencies` task is executed.
     */
    public val dependencyResolutionTask_Untyped: String? = null,
    /**
     * Additional arguments to pass to Gradle when generating the dependency graph.
     * For example, `--no-configuration-cache --stacktrace`.
     */
    public val additionalArguments_Untyped: String? = null,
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
    public val cacheDisabled_Untyped: String? = null,
    /**
     * When 'true', this action restores previous Gradle build state when the job starts, but does not save state at the end.
     * By default this value is 'false' for workflows on the GitHub default branch and 'true' for workflows on other branches.
     */
    public val cacheReadOnly_Untyped: String? = null,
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
    public val cacheOverwriteExisting_Untyped: String? = null,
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
    public val cacheCleanup_Untyped: String? = null,
    /**
     * When 'true', this action removes unused files from Gradle User Home before saving Gradle build state at the end of the job.
     */
    public val gradleHomeCacheCleanup_Untyped: String? = null,
    /**
     * Paths within Gradle User Home to include when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheIncludes_Untyped: String? = null,
    /**
     * Paths within Gradle User Home to exclude when saving and restoring Gradle build state. Not supported by the 'basic' cache provider.
     */
    public val gradleHomeCacheExcludes_Untyped: String? = null,
    /**
     * Specifies when a Job Summary should be inluded in the action results. Valid values are 'never', 'always' (default), and 'on-failure'.
     */
    public val addJobSummary_Untyped: String? = null,
    /**
     * Specifies when each Job Summary should be added as a PR comment. Valid values are 'never' (default), 'always', and 'on-failure'. No action will be taken if the workflow was not triggered from a pull request.
     */
    public val addJobSummaryAsPrComment_Untyped: String? = null,
    /**
     * Specifies how the dependency-graph should be handled by this action.
     * By default a dependency-graph will be generated, submitted to the dependency-submission API, and saved as a workflow artifact.
     * Valid values are:
     *   'generate-and-submit': Generates a dependency graph for the project and submits it in the same Job.
     *   'generate-submit-and-upload (default)': As per 'generate-and-submit', but also saves the dependency graph as a workflow artifact.
     *   'generate-and-upload': Generates a dependency graph for the project and saves it as a workflow artifact. Does not submit it to the repository.
     *   'download-and-submit': Retrieves a previously saved dependency-graph and submits it to the repository.
     *
     * Use `generate-and-submit` if you prefer not to save the dependency-graph as a workflow artifact.
     * The `generate-and-upload` and `download-and-submit` options are designed to be used in an untrusted workflow scenario,
     * where the workflow generating the dependency-graph cannot (or should not) be given the `contents: write` permissions
     * required to submit via the Dependency Submission API.
     */
    public val dependencyGraph_Untyped: String? = null,
    /**
     * Specifies where the dependency graph report will be generated.
     * Paths can relative or absolute. Relative paths are resolved relative to the workspace directory.
     */
    public val dependencyGraphReportDir_Untyped: String? = null,
    /**
     * When 'false' a failure to generate or submit a dependency graph will fail the Step or Job. When 'true' a warning will be emitted but no failure will result.
     */
    public val dependencyGraphContinueOnFailure_Untyped: String? = null,
    /**
     * Gradle projects that should be excluded from dependency graph (regular expression).
     * When set, any matching project will be excluded.
     */
    public val dependencyGraphExcludeProjects_Untyped: String? = null,
    /**
     * Gradle projects that should be included in dependency graph (regular expression).
     * When set, only matching projects will be included.
     */
    public val dependencyGraphIncludeProjects_Untyped: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, anymatching configurations will be excluded.
     */
    public val dependencyGraphExcludeConfigurations_Untyped: String? = null,
    /**
     * Gradle configurations that should be included in dependency graph (regular expression).
     * When set, only matching configurations will be included.
     */
    public val dependencyGraphIncludeConfigurations_Untyped: String? = null,
    /**
     * Specifies the number of days to retain any artifacts generated by the action. If not set, the default retention settings for the repository will apply.
     */
    public val artifactRetentionDays_Untyped: String? = null,
    /**
     * Set to 'true' to automatically publish build results as a Build Scan on scans.gradle.com.
     * For publication to succeed without user input, you must also provide values for `build-scan-terms-of-use-url` and 'build-scan-terms-of-use-agree'.
     */
    public val buildScanPublish_Untyped: String? = null,
    /**
     * The URL to the Build Scan® terms of use. This input must be set to 'https://gradle.com/terms-of-service' or 'https://gradle.com/help/legal-terms-of-use'.
     */
    public val buildScanTermsOfUseUrl_Untyped: String? = null,
    /**
     * Indicate that you agree to the Build Scan® terms of use. This input value must be "yes".
     */
    public val buildScanTermsOfUseAgree_Untyped: String? = null,
    /**
     * Develocity access key. Should be set to a secret containing the Develocity Access key. If omitted and `develocity-url` is set, the action authenticates with a GitHub Actions OIDC token when the workflow grants `id-token: write`.
     */
    public val develocityAccessKey_Untyped: String? = null,
    /**
     * The Develocity short-lived access tokens expiry in hours. Default is 2 hours.
     */
    public val develocityTokenExpiry_Untyped: String? = null,
    /**
     * The URL of the Develocity server used by this job. When no Develocity access key is configured, the action authenticates to this server with a GitHub Actions OIDC token: it requests the token with this exact value as its audience, then exchanges it with this server for a short-lived access token. When `build-scan-publish` is enabled, the injected Develocity plugin publishes Build Scans to this server instead of scans.gradle.com. Otherwise, setting it does not change the build.
     */
    public val develocityUrl_Untyped: String? = null,
    /**
     * Allow communication with an untrusted Develocity server; set to _true_ if your Develocity instance is using a self-signed certificate. Applies when obtaining a short-lived access token, and to Build Scans published with `build-scan-publish`.
     */
    public val develocityAllowUntrustedServer_Untyped: String? = null,
    /**
     * When 'true' the action will automatically validate all wrapper jars found in the repository.
     * If the wrapper checksums are not valid, the action will fail.
     */
    public val validateWrappers_Untyped: String? = null,
    /**
     * When 'true', wrapper validation will include the checksums of snapshot wrapper jars.
     * Use this if you are running with nightly or snapshot versions of the Gradle wrapper.
     */
    public val allowSnapshotWrappers_Untyped: String? = null,
    /**
     * When 'true', this action only restores Gradle User Home state saved by the same job, and never state saved by other jobs.
     */
    public val gradleHomeCacheStrictMatch_Untyped: String? = null,
    /**
     * Used to uniquely identify the current job invocation. Defaults to the matrix values for this job; this should not be overridden by users (INTERNAL).
     */
    public val workflowJobContext_Untyped: String? = null,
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
) : RegularAction<ActionsDependencySubmission_Untyped.Outputs>("gradle", "actions/dependency-submission", _customVersion ?: "v6") {
    public constructor(
        vararg pleaseUseNamedArguments: Unit,
        gradleVersion_Untyped: String? = null,
        buildRootDirectory_Untyped: String? = null,
        dependencyResolutionTask_Untyped: String? = null,
        additionalArguments_Untyped: String? = null,
        cacheProvider_Untyped: String? = null,
        cacheDisabled_Untyped: String? = null,
        cacheReadOnly_Untyped: String? = null,
        cacheWriteOnly_Untyped: String? = null,
        cacheOverwriteExisting_Untyped: String? = null,
        cacheEncryptionKey_Untyped: String? = null,
        cacheCleanup_Untyped: String? = null,
        gradleHomeCacheCleanup_Untyped: String? = null,
        gradleHomeCacheIncludes_Untyped: String? = null,
        gradleHomeCacheExcludes_Untyped: String? = null,
        addJobSummary_Untyped: String? = null,
        addJobSummaryAsPrComment_Untyped: String? = null,
        dependencyGraph_Untyped: String? = null,
        dependencyGraphReportDir_Untyped: String? = null,
        dependencyGraphContinueOnFailure_Untyped: String? = null,
        dependencyGraphExcludeProjects_Untyped: String? = null,
        dependencyGraphIncludeProjects_Untyped: String? = null,
        dependencyGraphExcludeConfigurations_Untyped: String? = null,
        dependencyGraphIncludeConfigurations_Untyped: String? = null,
        artifactRetentionDays_Untyped: String? = null,
        buildScanPublish_Untyped: String? = null,
        buildScanTermsOfUseUrl_Untyped: String? = null,
        buildScanTermsOfUseAgree_Untyped: String? = null,
        develocityAccessKey_Untyped: String? = null,
        develocityTokenExpiry_Untyped: String? = null,
        develocityUrl_Untyped: String? = null,
        develocityAllowUntrustedServer_Untyped: String? = null,
        validateWrappers_Untyped: String? = null,
        allowSnapshotWrappers_Untyped: String? = null,
        gradleHomeCacheStrictMatch_Untyped: String? = null,
        workflowJobContext_Untyped: String? = null,
        githubToken_Untyped: String? = null,
        _customInputs: Map<String, String> = mapOf(),
        _customVersion: String? = null,
    ) : this(gradleVersion_Untyped = gradleVersion_Untyped, buildRootDirectory_Untyped = buildRootDirectory_Untyped, dependencyResolutionTask_Untyped = dependencyResolutionTask_Untyped, additionalArguments_Untyped = additionalArguments_Untyped, cacheProvider_Untyped = cacheProvider_Untyped, cacheDisabled_Untyped = cacheDisabled_Untyped, cacheReadOnly_Untyped = cacheReadOnly_Untyped, cacheWriteOnly_Untyped = cacheWriteOnly_Untyped, cacheOverwriteExisting_Untyped = cacheOverwriteExisting_Untyped, cacheEncryptionKey_Untyped = cacheEncryptionKey_Untyped, cacheCleanup_Untyped = cacheCleanup_Untyped, gradleHomeCacheCleanup_Untyped = gradleHomeCacheCleanup_Untyped, gradleHomeCacheIncludes_Untyped = gradleHomeCacheIncludes_Untyped, gradleHomeCacheExcludes_Untyped = gradleHomeCacheExcludes_Untyped, addJobSummary_Untyped = addJobSummary_Untyped, addJobSummaryAsPrComment_Untyped = addJobSummaryAsPrComment_Untyped, dependencyGraph_Untyped = dependencyGraph_Untyped, dependencyGraphReportDir_Untyped = dependencyGraphReportDir_Untyped, dependencyGraphContinueOnFailure_Untyped = dependencyGraphContinueOnFailure_Untyped, dependencyGraphExcludeProjects_Untyped = dependencyGraphExcludeProjects_Untyped, dependencyGraphIncludeProjects_Untyped = dependencyGraphIncludeProjects_Untyped, dependencyGraphExcludeConfigurations_Untyped = dependencyGraphExcludeConfigurations_Untyped, dependencyGraphIncludeConfigurations_Untyped = dependencyGraphIncludeConfigurations_Untyped, artifactRetentionDays_Untyped = artifactRetentionDays_Untyped, buildScanPublish_Untyped = buildScanPublish_Untyped, buildScanTermsOfUseUrl_Untyped = buildScanTermsOfUseUrl_Untyped, buildScanTermsOfUseAgree_Untyped = buildScanTermsOfUseAgree_Untyped, develocityAccessKey_Untyped = develocityAccessKey_Untyped, develocityTokenExpiry_Untyped = develocityTokenExpiry_Untyped, develocityUrl_Untyped = develocityUrl_Untyped, develocityAllowUntrustedServer_Untyped = develocityAllowUntrustedServer_Untyped, validateWrappers_Untyped = validateWrappers_Untyped, allowSnapshotWrappers_Untyped = allowSnapshotWrappers_Untyped, gradleHomeCacheStrictMatch_Untyped = gradleHomeCacheStrictMatch_Untyped, workflowJobContext_Untyped = workflowJobContext_Untyped, githubToken_Untyped = githubToken_Untyped, _customInputs = _customInputs, _customVersion = _customVersion)

    @Suppress("SpreadOperator")
    override fun toYamlArguments(): LinkedHashMap<String, String> = linkedMapOf(
        *listOfNotNull(
            gradleVersion_Untyped?.let { "gradle-version" to it },
            buildRootDirectory_Untyped?.let { "build-root-directory" to it },
            dependencyResolutionTask_Untyped?.let { "dependency-resolution-task" to it },
            additionalArguments_Untyped?.let { "additional-arguments" to it },
            cacheProvider_Untyped?.let { "cache-provider" to it },
            cacheDisabled_Untyped?.let { "cache-disabled" to it },
            cacheReadOnly_Untyped?.let { "cache-read-only" to it },
            cacheWriteOnly_Untyped?.let { "cache-write-only" to it },
            cacheOverwriteExisting_Untyped?.let { "cache-overwrite-existing" to it },
            cacheEncryptionKey_Untyped?.let { "cache-encryption-key" to it },
            cacheCleanup_Untyped?.let { "cache-cleanup" to it },
            gradleHomeCacheCleanup_Untyped?.let { "gradle-home-cache-cleanup" to it },
            gradleHomeCacheIncludes_Untyped?.let { "gradle-home-cache-includes" to it },
            gradleHomeCacheExcludes_Untyped?.let { "gradle-home-cache-excludes" to it },
            addJobSummary_Untyped?.let { "add-job-summary" to it },
            addJobSummaryAsPrComment_Untyped?.let { "add-job-summary-as-pr-comment" to it },
            dependencyGraph_Untyped?.let { "dependency-graph" to it },
            dependencyGraphReportDir_Untyped?.let { "dependency-graph-report-dir" to it },
            dependencyGraphContinueOnFailure_Untyped?.let { "dependency-graph-continue-on-failure" to it },
            dependencyGraphExcludeProjects_Untyped?.let { "dependency-graph-exclude-projects" to it },
            dependencyGraphIncludeProjects_Untyped?.let { "dependency-graph-include-projects" to it },
            dependencyGraphExcludeConfigurations_Untyped?.let { "dependency-graph-exclude-configurations" to it },
            dependencyGraphIncludeConfigurations_Untyped?.let { "dependency-graph-include-configurations" to it },
            artifactRetentionDays_Untyped?.let { "artifact-retention-days" to it },
            buildScanPublish_Untyped?.let { "build-scan-publish" to it },
            buildScanTermsOfUseUrl_Untyped?.let { "build-scan-terms-of-use-url" to it },
            buildScanTermsOfUseAgree_Untyped?.let { "build-scan-terms-of-use-agree" to it },
            develocityAccessKey_Untyped?.let { "develocity-access-key" to it },
            develocityTokenExpiry_Untyped?.let { "develocity-token-expiry" to it },
            develocityUrl_Untyped?.let { "develocity-url" to it },
            develocityAllowUntrustedServer_Untyped?.let { "develocity-allow-untrusted-server" to it },
            validateWrappers_Untyped?.let { "validate-wrappers" to it },
            allowSnapshotWrappers_Untyped?.let { "allow-snapshot-wrappers" to it },
            gradleHomeCacheStrictMatch_Untyped?.let { "gradle-home-cache-strict-match" to it },
            workflowJobContext_Untyped?.let { "workflow-job-context" to it },
            githubToken_Untyped?.let { "github-token" to it },
            *_customInputs.toList().toTypedArray(),
        ).toTypedArray()
    )

    override fun buildOutputObject(stepId: String): Outputs = Outputs(stepId)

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
