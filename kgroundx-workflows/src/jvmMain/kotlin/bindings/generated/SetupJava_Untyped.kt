// This file was generated using action-binding-generator. Don't change it by hand, otherwise your
// changes will be overwritten with the next binding code regeneration.
// See https://github.com/typesafegithub/github-workflows-kt for more info.
@file:Suppress(
    "DataClassPrivateConstructor",
    "UNUSED_PARAMETER",
)

package io.github.typesafegithub.workflows.actions.actions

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
 * Action: Setup Java JDK
 *
 * Set up a specific version of the Java JDK and add the command-line tools to the PATH
 *
 * [Action on GitHub](https://github.com/actions/setup-java)
 *
 * @param javaVersion_Untyped The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
 * @param javaVersionFile_Untyped The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
 * @param distribution_Untyped Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
 * @param javaPackage_Untyped The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
 * @param architecture_Untyped The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
 * @param jdkFile_Untyped Path to where the compressed JDK is located
 * @param checkLatest_Untyped Set this option if you want the action to check for the latest available version that satisfies the version spec
 * @param forceDownload_Untyped Set this option to always download Java and replace any matching version in the tool cache
 * @param setDefault_Untyped Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
 * @param verifySignature_Untyped Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
 * @param verifySignaturePublicKey_Untyped One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
 * @param serverId_Untyped ID of the distributionManagement repository in the pom.xml file. Default is `github`
 * @param serverUsernameEnvVar_Untyped Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
 * @param serverUsername_Untyped Deprecated alias for server-username-env-var
 * @param serverPasswordEnvVar_Untyped Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
 * @param serverPassword_Untyped Deprecated alias for server-password-env-var
 * @param mvnServerCredentials_Untyped Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
 * @param mvnServerRepositoryOrigins_Untyped Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
 * @param mvnRepositories_Untyped Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnPluginRepositories_Untyped Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnMirrors_Untyped Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
 * @param mvnRepositoriesIncludeCentral_Untyped Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
 * @param mvnRepositoriesPrioritizeCentral_Untyped Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
 * @param settingsPath_Untyped Path to where the settings.xml file will be written. Default is ~/.m2.
 * @param overwriteSettings_Untyped Overwrite the settings.xml file if it exists. Default is "true".
 * @param gpgPrivateKey_Untyped GPG private key to import into an isolated temporary keyring. Default is empty string.
 * @param gpgPassphraseEnvVar_Untyped Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
 * @param gpgPassphrase_Untyped Deprecated alias for gpg-passphrase-env-var
 * @param cache_Untyped Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
 * @param cacheJdk_Untyped Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
 * @param cacheDependencyPath_Untyped The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
 * @param cachePath_Untyped The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
 * @param cacheReadOnly_Untyped Restore caches without saving cache changes in the post action.
 * @param jobStatus_Untyped Workaround to pass job status to post job step. This variable is not intended for manual setting
 * @param token_Untyped The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
 * @param mvnToolchainId_Untyped Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
 * @param mvnToolchainVendor_Untyped Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
 * @param showDownloadProgress_Untyped Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
 * @param problemMatcher_Untyped Whether to register the Java problem matcher (compiler errors/warnings and uncaught exceptions). Disabled by default; set to "true" to enable annotations.
 * @param _customInputs Type-unsafe map where you can put any inputs that are not yet supported by the binding
 * @param _customVersion Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
 */
@Deprecated(
    "Use the typed class instead",
    ReplaceWith("SetupJava"),
)
@ExposedCopyVisibility
public data class SetupJava_Untyped private constructor(
    /**
     * The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
     */
    public val javaVersion_Untyped: String? = null,
    /**
     * The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
     */
    public val javaVersionFile_Untyped: String? = null,
    /**
     * Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
     */
    public val distribution_Untyped: String? = null,
    /**
     * The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
     */
    public val javaPackage_Untyped: String? = null,
    /**
     * The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
     */
    public val architecture_Untyped: String? = null,
    /**
     * Path to where the compressed JDK is located
     */
    public val jdkFile_Untyped: String? = null,
    /**
     * Set this option if you want the action to check for the latest available version that satisfies the version spec
     */
    public val checkLatest_Untyped: String? = null,
    /**
     * Set this option to always download Java and replace any matching version in the tool cache
     */
    public val forceDownload_Untyped: String? = null,
    /**
     * Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
     */
    public val setDefault_Untyped: String? = null,
    /**
     * Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
     */
    public val verifySignature_Untyped: String? = null,
    /**
     * One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
     */
    public val verifySignaturePublicKey_Untyped: String? = null,
    /**
     * ID of the distributionManagement repository in the pom.xml file. Default is `github`
     */
    public val serverId_Untyped: String? = null,
    /**
     * Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
     */
    public val serverUsernameEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for server-username-env-var
     */
    public val serverUsername_Untyped: String? = null,
    /**
     * Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
     */
    public val serverPasswordEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for server-password-env-var
     */
    public val serverPassword_Untyped: String? = null,
    /**
     * Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
     */
    public val mvnServerCredentials_Untyped: String? = null,
    /**
     * Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
     */
    public val mvnServerRepositoryOrigins_Untyped: String? = null,
    /**
     * Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnRepositories_Untyped: String? = null,
    /**
     * Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnPluginRepositories_Untyped: String? = null,
    /**
     * Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
     */
    public val mvnMirrors_Untyped: String? = null,
    /**
     * Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
     */
    public val mvnRepositoriesIncludeCentral_Untyped: String? = null,
    /**
     * Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
     */
    public val mvnRepositoriesPrioritizeCentral_Untyped: String? = null,
    /**
     * Path to where the settings.xml file will be written. Default is ~/.m2.
     */
    public val settingsPath_Untyped: String? = null,
    /**
     * Overwrite the settings.xml file if it exists. Default is "true".
     */
    public val overwriteSettings_Untyped: String? = null,
    /**
     * GPG private key to import into an isolated temporary keyring. Default is empty string.
     */
    public val gpgPrivateKey_Untyped: String? = null,
    /**
     * Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
     */
    public val gpgPassphraseEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for gpg-passphrase-env-var
     */
    public val gpgPassphrase_Untyped: String? = null,
    /**
     * Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
     */
    public val cache_Untyped: String? = null,
    /**
     * Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
     */
    public val cacheJdk_Untyped: String? = null,
    /**
     * The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
     */
    public val cacheDependencyPath_Untyped: String? = null,
    /**
     * The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
     */
    public val cachePath_Untyped: String? = null,
    /**
     * Restore caches without saving cache changes in the post action.
     */
    public val cacheReadOnly_Untyped: String? = null,
    /**
     * Workaround to pass job status to post job step. This variable is not intended for manual setting
     */
    public val jobStatus_Untyped: String? = null,
    /**
     * The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
     */
    public val token_Untyped: String? = null,
    /**
     * Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainId_Untyped: String? = null,
    /**
     * Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainVendor_Untyped: String? = null,
    /**
     * Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
     */
    public val showDownloadProgress_Untyped: String? = null,
    /**
     * Whether to register the Java problem matcher (compiler errors/warnings and uncaught exceptions). Disabled by default; set to "true" to enable annotations.
     */
    public val problemMatcher_Untyped: String? = null,
    /**
     * Type-unsafe map where you can put any inputs that are not yet supported by the binding
     */
    public val _customInputs: Map<String, String> = mapOf(),
    /**
     * Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
     */
    public val _customVersion: String? = null,
) : RegularAction<SetupJava_Untyped.Outputs>("actions", "setup-java", _customVersion ?: "v6") {
    public constructor(
        vararg pleaseUseNamedArguments: Unit,
        javaVersion_Untyped: String? = null,
        javaVersionFile_Untyped: String? = null,
        distribution_Untyped: String? = null,
        javaPackage_Untyped: String? = null,
        architecture_Untyped: String? = null,
        jdkFile_Untyped: String? = null,
        checkLatest_Untyped: String? = null,
        forceDownload_Untyped: String? = null,
        setDefault_Untyped: String? = null,
        verifySignature_Untyped: String? = null,
        verifySignaturePublicKey_Untyped: String? = null,
        serverId_Untyped: String? = null,
        serverUsernameEnvVar_Untyped: String? = null,
        serverUsername_Untyped: String? = null,
        serverPasswordEnvVar_Untyped: String? = null,
        serverPassword_Untyped: String? = null,
        mvnServerCredentials_Untyped: String? = null,
        mvnServerRepositoryOrigins_Untyped: String? = null,
        mvnRepositories_Untyped: String? = null,
        mvnPluginRepositories_Untyped: String? = null,
        mvnMirrors_Untyped: String? = null,
        mvnRepositoriesIncludeCentral_Untyped: String? = null,
        mvnRepositoriesPrioritizeCentral_Untyped: String? = null,
        settingsPath_Untyped: String? = null,
        overwriteSettings_Untyped: String? = null,
        gpgPrivateKey_Untyped: String? = null,
        gpgPassphraseEnvVar_Untyped: String? = null,
        gpgPassphrase_Untyped: String? = null,
        cache_Untyped: String? = null,
        cacheJdk_Untyped: String? = null,
        cacheDependencyPath_Untyped: String? = null,
        cachePath_Untyped: String? = null,
        cacheReadOnly_Untyped: String? = null,
        jobStatus_Untyped: String? = null,
        token_Untyped: String? = null,
        mvnToolchainId_Untyped: String? = null,
        mvnToolchainVendor_Untyped: String? = null,
        showDownloadProgress_Untyped: String? = null,
        problemMatcher_Untyped: String? = null,
        _customInputs: Map<String, String> = mapOf(),
        _customVersion: String? = null,
    ) : this(javaVersion_Untyped = javaVersion_Untyped, javaVersionFile_Untyped = javaVersionFile_Untyped, distribution_Untyped = distribution_Untyped, javaPackage_Untyped = javaPackage_Untyped, architecture_Untyped = architecture_Untyped, jdkFile_Untyped = jdkFile_Untyped, checkLatest_Untyped = checkLatest_Untyped, forceDownload_Untyped = forceDownload_Untyped, setDefault_Untyped = setDefault_Untyped, verifySignature_Untyped = verifySignature_Untyped, verifySignaturePublicKey_Untyped = verifySignaturePublicKey_Untyped, serverId_Untyped = serverId_Untyped, serverUsernameEnvVar_Untyped = serverUsernameEnvVar_Untyped, serverUsername_Untyped = serverUsername_Untyped, serverPasswordEnvVar_Untyped = serverPasswordEnvVar_Untyped, serverPassword_Untyped = serverPassword_Untyped, mvnServerCredentials_Untyped = mvnServerCredentials_Untyped, mvnServerRepositoryOrigins_Untyped = mvnServerRepositoryOrigins_Untyped, mvnRepositories_Untyped = mvnRepositories_Untyped, mvnPluginRepositories_Untyped = mvnPluginRepositories_Untyped, mvnMirrors_Untyped = mvnMirrors_Untyped, mvnRepositoriesIncludeCentral_Untyped = mvnRepositoriesIncludeCentral_Untyped, mvnRepositoriesPrioritizeCentral_Untyped = mvnRepositoriesPrioritizeCentral_Untyped, settingsPath_Untyped = settingsPath_Untyped, overwriteSettings_Untyped = overwriteSettings_Untyped, gpgPrivateKey_Untyped = gpgPrivateKey_Untyped, gpgPassphraseEnvVar_Untyped = gpgPassphraseEnvVar_Untyped, gpgPassphrase_Untyped = gpgPassphrase_Untyped, cache_Untyped = cache_Untyped, cacheJdk_Untyped = cacheJdk_Untyped, cacheDependencyPath_Untyped = cacheDependencyPath_Untyped, cachePath_Untyped = cachePath_Untyped, cacheReadOnly_Untyped = cacheReadOnly_Untyped, jobStatus_Untyped = jobStatus_Untyped, token_Untyped = token_Untyped, mvnToolchainId_Untyped = mvnToolchainId_Untyped, mvnToolchainVendor_Untyped = mvnToolchainVendor_Untyped, showDownloadProgress_Untyped = showDownloadProgress_Untyped, problemMatcher_Untyped = problemMatcher_Untyped, _customInputs = _customInputs, _customVersion = _customVersion)

    @Suppress("SpreadOperator")
    override fun toYamlArguments(): LinkedHashMap<String, String> = linkedMapOf(
        *listOfNotNull(
            javaVersion_Untyped?.let { "java-version" to it },
            javaVersionFile_Untyped?.let { "java-version-file" to it },
            distribution_Untyped?.let { "distribution" to it },
            javaPackage_Untyped?.let { "java-package" to it },
            architecture_Untyped?.let { "architecture" to it },
            jdkFile_Untyped?.let { "jdk-file" to it },
            checkLatest_Untyped?.let { "check-latest" to it },
            forceDownload_Untyped?.let { "force-download" to it },
            setDefault_Untyped?.let { "set-default" to it },
            verifySignature_Untyped?.let { "verify-signature" to it },
            verifySignaturePublicKey_Untyped?.let { "verify-signature-public-key" to it },
            serverId_Untyped?.let { "server-id" to it },
            serverUsernameEnvVar_Untyped?.let { "server-username-env-var" to it },
            serverUsername_Untyped?.let { "server-username" to it },
            serverPasswordEnvVar_Untyped?.let { "server-password-env-var" to it },
            serverPassword_Untyped?.let { "server-password" to it },
            mvnServerCredentials_Untyped?.let { "mvn-server-credentials" to it },
            mvnServerRepositoryOrigins_Untyped?.let { "mvn-server-repository-origins" to it },
            mvnRepositories_Untyped?.let { "mvn-repositories" to it },
            mvnPluginRepositories_Untyped?.let { "mvn-plugin-repositories" to it },
            mvnMirrors_Untyped?.let { "mvn-mirrors" to it },
            mvnRepositoriesIncludeCentral_Untyped?.let { "mvn-repositories-include-central" to it },
            mvnRepositoriesPrioritizeCentral_Untyped?.let { "mvn-repositories-prioritize-central" to it },
            settingsPath_Untyped?.let { "settings-path" to it },
            overwriteSettings_Untyped?.let { "overwrite-settings" to it },
            gpgPrivateKey_Untyped?.let { "gpg-private-key" to it },
            gpgPassphraseEnvVar_Untyped?.let { "gpg-passphrase-env-var" to it },
            gpgPassphrase_Untyped?.let { "gpg-passphrase" to it },
            cache_Untyped?.let { "cache" to it },
            cacheJdk_Untyped?.let { "cache-jdk" to it },
            cacheDependencyPath_Untyped?.let { "cache-dependency-path" to it },
            cachePath_Untyped?.let { "cache-path" to it },
            cacheReadOnly_Untyped?.let { "cache-read-only" to it },
            jobStatus_Untyped?.let { "job-status" to it },
            token_Untyped?.let { "token" to it },
            mvnToolchainId_Untyped?.let { "mvn-toolchain-id" to it },
            mvnToolchainVendor_Untyped?.let { "mvn-toolchain-vendor" to it },
            showDownloadProgress_Untyped?.let { "show-download-progress" to it },
            problemMatcher_Untyped?.let { "problem-matcher" to it },
            *_customInputs.toList().toTypedArray(),
        ).toTypedArray()
    )

    override fun buildOutputObject(stepId: String): Outputs = Outputs(stepId)

    public class Outputs(
        stepId: String,
    ) : Action.Outputs(stepId) {
        /**
         * Distribution of Java that has been installed
         */
        public val distribution: String = "steps.$stepId.outputs.distribution"

        /**
         * Actual version of the java environment that has been installed
         */
        public val version: String = "steps.$stepId.outputs.version"

        /**
         * Path to where the java environment has been installed (same as $JAVA_HOME)
         */
        public val path: String = "steps.$stepId.outputs.path"

        /**
         * A boolean value to indicate an exact match was found for the primary key
         */
        public val cacheHit: String = "steps.$stepId.outputs.cache-hit"

        /**
         * The primary cache key computed by the action for the configured build tool. Empty when caching is not enabled or when caching is skipped (e.g. cache service unavailable). Useful for composing with actions/cache or actions/cache/restore across jobs.
         */
        public val cachePrimaryKey: String = "steps.$stepId.outputs.cache-primary-key"
    }
}
