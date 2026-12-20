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
import kotlin.Boolean
import kotlin.ExposedCopyVisibility
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.toList
import kotlin.collections.toTypedArray

/**
 * Action: Setup Java JDK
 *
 * Set up a specific version of the Java JDK and add the command-line tools to the PATH
 *
 * [Action on GitHub](https://github.com/actions/setup-java)
 *
 * @param javaVersion The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
 * @param javaVersion_Untyped The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
 * @param javaVersionFile The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
 * @param javaVersionFile_Untyped The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
 * @param distribution Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
 * @param distribution_Untyped Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
 * @param javaPackage The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
 * @param javaPackage_Untyped The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
 * @param architecture The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
 * @param architecture_Untyped The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
 * @param jdkFile Path to where the compressed JDK is located
 * @param jdkFile_Untyped Path to where the compressed JDK is located
 * @param checkLatest Set this option if you want the action to check for the latest available version that satisfies the version spec
 * @param checkLatest_Untyped Set this option if you want the action to check for the latest available version that satisfies the version spec
 * @param forceDownload Set this option to always download Java and replace any matching version in the tool cache
 * @param forceDownload_Untyped Set this option to always download Java and replace any matching version in the tool cache
 * @param setDefault Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
 * @param setDefault_Untyped Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
 * @param verifySignature Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
 * @param verifySignature_Untyped Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
 * @param verifySignaturePublicKey One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
 * @param verifySignaturePublicKey_Untyped One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
 * @param serverId ID of the distributionManagement repository in the pom.xml file. Default is `github`
 * @param serverId_Untyped ID of the distributionManagement repository in the pom.xml file. Default is `github`
 * @param serverUsernameEnvVar Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
 * @param serverUsernameEnvVar_Untyped Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
 * @param serverUsername Deprecated alias for server-username-env-var
 * @param serverUsername_Untyped Deprecated alias for server-username-env-var
 * @param serverPasswordEnvVar Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
 * @param serverPasswordEnvVar_Untyped Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
 * @param serverPassword Deprecated alias for server-password-env-var
 * @param serverPassword_Untyped Deprecated alias for server-password-env-var
 * @param mvnServerCredentials Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
 * @param mvnServerCredentials_Untyped Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
 * @param mvnServerRepositoryOrigins Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
 * @param mvnServerRepositoryOrigins_Untyped Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
 * @param mvnRepositories Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnRepositories_Untyped Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnPluginRepositories Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnPluginRepositories_Untyped Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
 * @param mvnMirrors Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
 * @param mvnMirrors_Untyped Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
 * @param mvnRepositoriesIncludeCentral Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
 * @param mvnRepositoriesIncludeCentral_Untyped Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
 * @param mvnRepositoriesPrioritizeCentral Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
 * @param mvnRepositoriesPrioritizeCentral_Untyped Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
 * @param settingsPath Path to where the settings.xml file will be written. Default is ~/.m2.
 * @param settingsPath_Untyped Path to where the settings.xml file will be written. Default is ~/.m2.
 * @param overwriteSettings Overwrite the settings.xml file if it exists. Default is "true".
 * @param overwriteSettings_Untyped Overwrite the settings.xml file if it exists. Default is "true".
 * @param gpgPrivateKey GPG private key to import into an isolated temporary keyring. Default is empty string.
 * @param gpgPrivateKey_Untyped GPG private key to import into an isolated temporary keyring. Default is empty string.
 * @param gpgPassphraseEnvVar Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
 * @param gpgPassphraseEnvVar_Untyped Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
 * @param gpgPassphrase Deprecated alias for gpg-passphrase-env-var
 * @param gpgPassphrase_Untyped Deprecated alias for gpg-passphrase-env-var
 * @param cache Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
 * @param cache_Untyped Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
 * @param cacheJdk Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
 * @param cacheJdk_Untyped Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
 * @param cacheDependencyPath The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
 * @param cacheDependencyPath_Untyped The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
 * @param cachePath The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
 * @param cachePath_Untyped The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
 * @param cacheReadOnly Restore caches without saving cache changes in the post action.
 * @param cacheReadOnly_Untyped Restore caches without saving cache changes in the post action.
 * @param jobStatus Workaround to pass job status to post job step. This variable is not intended for manual setting
 * @param jobStatus_Untyped Workaround to pass job status to post job step. This variable is not intended for manual setting
 * @param token The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
 * @param token_Untyped The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
 * @param mvnToolchainId Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
 * @param mvnToolchainId_Untyped Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
 * @param mvnToolchainVendor Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
 * @param mvnToolchainVendor_Untyped Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
 * @param showDownloadProgress Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
 * @param showDownloadProgress_Untyped Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
 * @param problemMatcher Whether to register the Java problem matcher (compiler errors/warnings and uncaught exceptions). Disabled by default; set to "true" to enable annotations.
 * @param problemMatcher_Untyped Whether to register the Java problem matcher (compiler errors/warnings and uncaught exceptions). Disabled by default; set to "true" to enable annotations.
 * @param _customInputs Type-unsafe map where you can put any inputs that are not yet supported by the binding
 * @param _customVersion Allows overriding action's version, for example to use a specific minor version, or a newer version that the binding doesn't yet know about
 */
@ExposedCopyVisibility
public data class SetupJava private constructor(
    /**
     * The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
     */
    public val javaVersion: String? = null,
    /**
     * The Java version to set up. Takes a whole or semver Java version, or the "latest" alias to use the newest available stable release. See examples of supported syntax in README file
     */
    public val javaVersion_Untyped: String? = null,
    /**
     * The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
     */
    public val javaVersionFile: String? = null,
    /**
     * The path to a file containing the Java version to set up (.java-version, .tool-versions, .sdkmanrc). Used when java-version is not set. See examples of supported syntax in README file
     */
    public val javaVersionFile_Untyped: String? = null,
    /**
     * Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
     */
    public val distribution: SetupJava.Distribution? = null,
    /**
     * Java distribution. See the list of supported distributions in README file. This input is required except when java-version-file points to .sdkmanrc with a recognized distribution suffix (e.g., java=21.0.5-tem).
     */
    public val distribution_Untyped: String? = null,
    /**
     * The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
     */
    public val javaPackage: SetupJava.JavaPackage? = null,
    /**
     * The package type (`jdk`, `jre`, `jdk+fx`, `jre+fx`, `jdk+crac`, `jre+crac`, `jdk+jmods`, `jdk+jcef`, `jre+jcef`, `jdk+ft`, or `jre+ft`). Supported values vary by distribution.
     */
    public val javaPackage_Untyped: String? = null,
    /**
     * The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
     */
    public val architecture: String? = null,
    /**
     * The architecture of the package (`x86`, `x64`, `armv7`, `aarch64`, `ppc64le`, `ppc64`, `riscv64`, or `s390x`). Aliases `ia32`, `amd64`, `arm`, and `arm64` are normalized to `x86`, `x64`, `armv7`, and `aarch64`. Supported values vary by distribution and operating system. Defaults to the action runner's architecture.
     */
    public val architecture_Untyped: String? = null,
    /**
     * Path to where the compressed JDK is located
     */
    public val jdkFile: String? = null,
    /**
     * Path to where the compressed JDK is located
     */
    public val jdkFile_Untyped: String? = null,
    /**
     * Set this option if you want the action to check for the latest available version that satisfies the version spec
     */
    public val checkLatest: Boolean? = null,
    /**
     * Set this option if you want the action to check for the latest available version that satisfies the version spec
     */
    public val checkLatest_Untyped: String? = null,
    /**
     * Set this option to always download Java and replace any matching version in the tool cache
     */
    public val forceDownload: Boolean? = null,
    /**
     * Set this option to always download Java and replace any matching version in the tool cache
     */
    public val forceDownload_Untyped: String? = null,
    /**
     * Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
     */
    public val setDefault: Boolean? = null,
    /**
     * Set this option to false if you want to install a JDK but not make it the default. When false, JAVA_HOME and PATH are not updated, but JAVA_HOME_&lt;major&gt;_&lt;arch&gt; is still set.
     */
    public val setDefault_Untyped: String? = null,
    /**
     * Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
     */
    public val verifySignature: Boolean? = null,
    /**
     * Check downloaded Java package signatures when supported by the selected distribution. When omitted, failures produce warnings. Explicitly setting this to true enforces verification and makes failures fatal, including failures caused by an unexpected vendor signing-key rotation.
     */
    public val verifySignature_Untyped: String? = null,
    /**
     * One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
     */
    public val verifySignaturePublicKey: String? = null,
    /**
     * One or more ASCII-armored GPG public keys used to verify downloaded package signatures. Concatenate multiple armored key blocks. Custom keys replace the bundled keys for the selected distribution.
     */
    public val verifySignaturePublicKey_Untyped: String? = null,
    /**
     * ID of the distributionManagement repository in the pom.xml file. Default is `github`
     */
    public val serverId: String? = null,
    /**
     * ID of the distributionManagement repository in the pom.xml file. Default is `github`
     */
    public val serverId_Untyped: String? = null,
    /**
     * Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
     */
    public val serverUsernameEnvVar: String? = null,
    /**
     * Environment variable name for the username for authentication to the Apache Maven repository. Default is $GITHUB_ACTOR
     */
    public val serverUsernameEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for server-username-env-var
     */
    public val serverUsername: String? = null,
    /**
     * Deprecated alias for server-username-env-var
     */
    public val serverUsername_Untyped: String? = null,
    /**
     * Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
     */
    public val serverPasswordEnvVar: String? = null,
    /**
     * Environment variable name for password or token for authentication to the Apache Maven repository. Default is $GITHUB_TOKEN
     */
    public val serverPasswordEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for server-password-env-var
     */
    public val serverPassword: String? = null,
    /**
     * Deprecated alias for server-password-env-var
     */
    public val serverPassword_Untyped: String? = null,
    /**
     * Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
     */
    public val mvnServerCredentials: String? = null,
    /**
     * Multiline list of Maven server credentials in the format `server-id:USERNAME_ENV:PASSWORD_ENV`. When set, replaces the single server configured by server-id, server-username-env-var, and server-password-env-var.
     */
    public val mvnServerCredentials_Untyped: String? = null,
    /**
     * Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
     */
    public val mvnServerRepositoryOrigins: List<String>? = null,
    /**
     * Multiline list of Maven credential origins in the format `server-id:repository-origin`. Each origin must belong to a configured server ID. Requires Maven 3.10+.
     */
    public val mvnServerRepositoryOrigins_Untyped: String? = null,
    /**
     * Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnRepositories: List<String>? = null,
    /**
     * Multiline list of Maven dependency repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnRepositories_Untyped: String? = null,
    /**
     * Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnPluginRepositories: List<String>? = null,
    /**
     * Multiline list of Maven plugin repositories in the format `repository-id:repository-url:snapshots-enabled`.
     */
    public val mvnPluginRepositories_Untyped: String? = null,
    /**
     * Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
     */
    public val mvnMirrors: List<String>? = null,
    /**
     * Multiline list of Maven mirrors in the format `mirror-id:mirror-url:mirror-of`. The URL must include a scheme; percent-encode colons in its path, query, or fragment. Use a matching server ID for authentication. Can be used independently of repository inputs.
     */
    public val mvnMirrors_Untyped: String? = null,
    /**
     * Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
     */
    public val mvnRepositoriesIncludeCentral: Boolean? = null,
    /**
     * Include Maven Central for dependency and plugin repositories in the generated profile. When false, Central is disabled for both types unless that type explicitly declares ID `central`. Has no effect when neither repository list is configured.
     */
    public val mvnRepositoriesIncludeCentral_Untyped: String? = null,
    /**
     * Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
     */
    public val mvnRepositoriesPrioritizeCentral: Boolean? = null,
    /**
     * Place Maven Central before custom dependency and plugin repositories. Has no effect when Maven Central is excluded or neither repository list is configured.
     */
    public val mvnRepositoriesPrioritizeCentral_Untyped: String? = null,
    /**
     * Path to where the settings.xml file will be written. Default is ~/.m2.
     */
    public val settingsPath: String? = null,
    /**
     * Path to where the settings.xml file will be written. Default is ~/.m2.
     */
    public val settingsPath_Untyped: String? = null,
    /**
     * Overwrite the settings.xml file if it exists. Default is "true".
     */
    public val overwriteSettings: Boolean? = null,
    /**
     * Overwrite the settings.xml file if it exists. Default is "true".
     */
    public val overwriteSettings_Untyped: String? = null,
    /**
     * GPG private key to import into an isolated temporary keyring. Default is empty string.
     */
    public val gpgPrivateKey: String? = null,
    /**
     * GPG private key to import into an isolated temporary keyring. Default is empty string.
     */
    public val gpgPrivateKey_Untyped: String? = null,
    /**
     * Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
     */
    public val gpgPassphraseEnvVar: String? = null,
    /**
     * Environment variable name for the GPG private key passphrase. Defaults to GPG_PASSPHRASE when gpg-private-key is set.
     */
    public val gpgPassphraseEnvVar_Untyped: String? = null,
    /**
     * Deprecated alias for gpg-passphrase-env-var
     */
    public val gpgPassphrase: String? = null,
    /**
     * Deprecated alias for gpg-passphrase-env-var
     */
    public val gpgPassphrase_Untyped: String? = null,
    /**
     * Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
     */
    public val cache: SetupJava.BuildPlatform? = null,
    /**
     * Name of the build platform to cache dependencies. It can be "maven", "gradle" or "sbt".
     */
    public val cache_Untyped: String? = null,
    /**
     * Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
     */
    public val cacheJdk: Boolean? = null,
    /**
     * Cache downloaded JDK installations between jobs. Defaults to enabled when dependency caching is configured with `cache`; set explicitly to "true" or "false" to override.
     */
    public val cacheJdk_Untyped: String? = null,
    /**
     * The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
     */
    public val cacheDependencyPath: String? = null,
    /**
     * The path to a dependency file: pom.xml, build.gradle, build.sbt, etc. This option can be used with the `cache` option. If this option is omitted, the action searches for the dependency file in the entire repository. This option supports wildcards and a list of file names for caching multiple dependencies.
     */
    public val cacheDependencyPath_Untyped: String? = null,
    /**
     * The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
     */
    public val cachePath: String? = null,
    /**
     * The path to cache instead of the default dependency cache path for the selected package manager. This option can be used with the `cache` option and supports a list of paths and exclusion patterns.
     */
    public val cachePath_Untyped: String? = null,
    /**
     * Restore caches without saving cache changes in the post action.
     */
    public val cacheReadOnly: Boolean? = null,
    /**
     * Restore caches without saving cache changes in the post action.
     */
    public val cacheReadOnly_Untyped: String? = null,
    /**
     * Workaround to pass job status to post job step. This variable is not intended for manual setting
     */
    public val jobStatus: String? = null,
    /**
     * Workaround to pass job status to post job step. This variable is not intended for manual setting
     */
    public val jobStatus_Untyped: String? = null,
    /**
     * The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
     */
    public val token: String? = null,
    /**
     * The token used to authenticate when fetching version manifests hosted on github.com, such as for the Microsoft Build of OpenJDK. When running this action on github.com, the default value is sufficient. When running on GHES, you can pass a personal access token for github.com if you are experiencing rate limiting.
     */
    public val token_Untyped: String? = null,
    /**
     * Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainId: String? = null,
    /**
     * Name of Maven Toolchain ID if the default name of "${mvn-toolchain-vendor}_${java-version}" is not wanted. The toolchain vendor defaults to the "distribution" input. When supplied, the number of IDs must match the number of Java versions. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainId_Untyped: String? = null,
    /**
     * Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainVendor: String? = null,
    /**
     * Name of Maven Toolchain Vendor if the default name of "${distribution}" is not wanted. See examples of supported syntax in Advanced Usage file
     */
    public val mvnToolchainVendor_Untyped: String? = null,
    /**
     * Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
     */
    public val showDownloadProgress: Boolean? = null,
    /**
     * Whether Maven should print artifact download/transfer progress to the build log. When "false" (default) the action sets "-ntp" (--no-transfer-progress) in MAVEN_ARGS to produce cleaner logs. Set to "true" to keep the progress output. Has no effect on non-Maven builds.
     */
    public val showDownloadProgress_Untyped: String? = null,
    /**
     * Whether to register the Java problem matcher (compiler errors/warnings and uncaught exceptions). Disabled by default; set to "true" to enable annotations.
     */
    public val problemMatcher: Boolean? = null,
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
) : RegularAction<SetupJava.Outputs>("actions", "setup-java", _customVersion ?: "v6") {
    init {
        require(!((javaVersion != null) && (javaVersion_Untyped != null))) {
            "Only javaVersion or javaVersion_Untyped must be set, but not both"
        }

        require(!((javaVersionFile != null) && (javaVersionFile_Untyped != null))) {
            "Only javaVersionFile or javaVersionFile_Untyped must be set, but not both"
        }

        require(!((distribution != null) && (distribution_Untyped != null))) {
            "Only distribution or distribution_Untyped must be set, but not both"
        }

        require(!((javaPackage != null) && (javaPackage_Untyped != null))) {
            "Only javaPackage or javaPackage_Untyped must be set, but not both"
        }

        require(!((architecture != null) && (architecture_Untyped != null))) {
            "Only architecture or architecture_Untyped must be set, but not both"
        }

        require(!((jdkFile != null) && (jdkFile_Untyped != null))) {
            "Only jdkFile or jdkFile_Untyped must be set, but not both"
        }

        require(!((checkLatest != null) && (checkLatest_Untyped != null))) {
            "Only checkLatest or checkLatest_Untyped must be set, but not both"
        }

        require(!((forceDownload != null) && (forceDownload_Untyped != null))) {
            "Only forceDownload or forceDownload_Untyped must be set, but not both"
        }

        require(!((setDefault != null) && (setDefault_Untyped != null))) {
            "Only setDefault or setDefault_Untyped must be set, but not both"
        }

        require(!((verifySignature != null) && (verifySignature_Untyped != null))) {
            "Only verifySignature or verifySignature_Untyped must be set, but not both"
        }

        require(!((verifySignaturePublicKey != null) && (verifySignaturePublicKey_Untyped != null))) {
            "Only verifySignaturePublicKey or verifySignaturePublicKey_Untyped must be set, but not both"
        }

        require(!((serverId != null) && (serverId_Untyped != null))) {
            "Only serverId or serverId_Untyped must be set, but not both"
        }

        require(!((serverUsernameEnvVar != null) && (serverUsernameEnvVar_Untyped != null))) {
            "Only serverUsernameEnvVar or serverUsernameEnvVar_Untyped must be set, but not both"
        }

        require(!((serverUsername != null) && (serverUsername_Untyped != null))) {
            "Only serverUsername or serverUsername_Untyped must be set, but not both"
        }

        require(!((serverPasswordEnvVar != null) && (serverPasswordEnvVar_Untyped != null))) {
            "Only serverPasswordEnvVar or serverPasswordEnvVar_Untyped must be set, but not both"
        }

        require(!((serverPassword != null) && (serverPassword_Untyped != null))) {
            "Only serverPassword or serverPassword_Untyped must be set, but not both"
        }

        require(!((mvnServerCredentials != null) && (mvnServerCredentials_Untyped != null))) {
            "Only mvnServerCredentials or mvnServerCredentials_Untyped must be set, but not both"
        }

        require(!((mvnServerRepositoryOrigins != null) && (mvnServerRepositoryOrigins_Untyped != null))) {
            "Only mvnServerRepositoryOrigins or mvnServerRepositoryOrigins_Untyped must be set, but not both"
        }

        require(!((mvnRepositories != null) && (mvnRepositories_Untyped != null))) {
            "Only mvnRepositories or mvnRepositories_Untyped must be set, but not both"
        }

        require(!((mvnPluginRepositories != null) && (mvnPluginRepositories_Untyped != null))) {
            "Only mvnPluginRepositories or mvnPluginRepositories_Untyped must be set, but not both"
        }

        require(!((mvnMirrors != null) && (mvnMirrors_Untyped != null))) {
            "Only mvnMirrors or mvnMirrors_Untyped must be set, but not both"
        }

        require(!((mvnRepositoriesIncludeCentral != null) && (mvnRepositoriesIncludeCentral_Untyped != null))) {
            "Only mvnRepositoriesIncludeCentral or mvnRepositoriesIncludeCentral_Untyped must be set, but not both"
        }

        require(!((mvnRepositoriesPrioritizeCentral != null) && (mvnRepositoriesPrioritizeCentral_Untyped != null))) {
            "Only mvnRepositoriesPrioritizeCentral or mvnRepositoriesPrioritizeCentral_Untyped must be set, but not both"
        }

        require(!((settingsPath != null) && (settingsPath_Untyped != null))) {
            "Only settingsPath or settingsPath_Untyped must be set, but not both"
        }

        require(!((overwriteSettings != null) && (overwriteSettings_Untyped != null))) {
            "Only overwriteSettings or overwriteSettings_Untyped must be set, but not both"
        }

        require(!((gpgPrivateKey != null) && (gpgPrivateKey_Untyped != null))) {
            "Only gpgPrivateKey or gpgPrivateKey_Untyped must be set, but not both"
        }

        require(!((gpgPassphraseEnvVar != null) && (gpgPassphraseEnvVar_Untyped != null))) {
            "Only gpgPassphraseEnvVar or gpgPassphraseEnvVar_Untyped must be set, but not both"
        }

        require(!((gpgPassphrase != null) && (gpgPassphrase_Untyped != null))) {
            "Only gpgPassphrase or gpgPassphrase_Untyped must be set, but not both"
        }

        require(!((cache != null) && (cache_Untyped != null))) {
            "Only cache or cache_Untyped must be set, but not both"
        }

        require(!((cacheJdk != null) && (cacheJdk_Untyped != null))) {
            "Only cacheJdk or cacheJdk_Untyped must be set, but not both"
        }

        require(!((cacheDependencyPath != null) && (cacheDependencyPath_Untyped != null))) {
            "Only cacheDependencyPath or cacheDependencyPath_Untyped must be set, but not both"
        }

        require(!((cachePath != null) && (cachePath_Untyped != null))) {
            "Only cachePath or cachePath_Untyped must be set, but not both"
        }

        require(!((cacheReadOnly != null) && (cacheReadOnly_Untyped != null))) {
            "Only cacheReadOnly or cacheReadOnly_Untyped must be set, but not both"
        }

        require(!((jobStatus != null) && (jobStatus_Untyped != null))) {
            "Only jobStatus or jobStatus_Untyped must be set, but not both"
        }

        require(!((token != null) && (token_Untyped != null))) {
            "Only token or token_Untyped must be set, but not both"
        }

        require(!((mvnToolchainId != null) && (mvnToolchainId_Untyped != null))) {
            "Only mvnToolchainId or mvnToolchainId_Untyped must be set, but not both"
        }

        require(!((mvnToolchainVendor != null) && (mvnToolchainVendor_Untyped != null))) {
            "Only mvnToolchainVendor or mvnToolchainVendor_Untyped must be set, but not both"
        }

        require(!((showDownloadProgress != null) && (showDownloadProgress_Untyped != null))) {
            "Only showDownloadProgress or showDownloadProgress_Untyped must be set, but not both"
        }

        require(!((problemMatcher != null) && (problemMatcher_Untyped != null))) {
            "Only problemMatcher or problemMatcher_Untyped must be set, but not both"
        }
    }

    public constructor(
        vararg pleaseUseNamedArguments: Unit,
        javaVersion: String? = null,
        javaVersion_Untyped: String? = null,
        javaVersionFile: String? = null,
        javaVersionFile_Untyped: String? = null,
        distribution: SetupJava.Distribution? = null,
        distribution_Untyped: String? = null,
        javaPackage: SetupJava.JavaPackage? = null,
        javaPackage_Untyped: String? = null,
        architecture: String? = null,
        architecture_Untyped: String? = null,
        jdkFile: String? = null,
        jdkFile_Untyped: String? = null,
        checkLatest: Boolean? = null,
        checkLatest_Untyped: String? = null,
        forceDownload: Boolean? = null,
        forceDownload_Untyped: String? = null,
        setDefault: Boolean? = null,
        setDefault_Untyped: String? = null,
        verifySignature: Boolean? = null,
        verifySignature_Untyped: String? = null,
        verifySignaturePublicKey: String? = null,
        verifySignaturePublicKey_Untyped: String? = null,
        serverId: String? = null,
        serverId_Untyped: String? = null,
        serverUsernameEnvVar: String? = null,
        serverUsernameEnvVar_Untyped: String? = null,
        serverUsername: String? = null,
        serverUsername_Untyped: String? = null,
        serverPasswordEnvVar: String? = null,
        serverPasswordEnvVar_Untyped: String? = null,
        serverPassword: String? = null,
        serverPassword_Untyped: String? = null,
        mvnServerCredentials: String? = null,
        mvnServerCredentials_Untyped: String? = null,
        mvnServerRepositoryOrigins: List<String>? = null,
        mvnServerRepositoryOrigins_Untyped: String? = null,
        mvnRepositories: List<String>? = null,
        mvnRepositories_Untyped: String? = null,
        mvnPluginRepositories: List<String>? = null,
        mvnPluginRepositories_Untyped: String? = null,
        mvnMirrors: List<String>? = null,
        mvnMirrors_Untyped: String? = null,
        mvnRepositoriesIncludeCentral: Boolean? = null,
        mvnRepositoriesIncludeCentral_Untyped: String? = null,
        mvnRepositoriesPrioritizeCentral: Boolean? = null,
        mvnRepositoriesPrioritizeCentral_Untyped: String? = null,
        settingsPath: String? = null,
        settingsPath_Untyped: String? = null,
        overwriteSettings: Boolean? = null,
        overwriteSettings_Untyped: String? = null,
        gpgPrivateKey: String? = null,
        gpgPrivateKey_Untyped: String? = null,
        gpgPassphraseEnvVar: String? = null,
        gpgPassphraseEnvVar_Untyped: String? = null,
        gpgPassphrase: String? = null,
        gpgPassphrase_Untyped: String? = null,
        cache: SetupJava.BuildPlatform? = null,
        cache_Untyped: String? = null,
        cacheJdk: Boolean? = null,
        cacheJdk_Untyped: String? = null,
        cacheDependencyPath: String? = null,
        cacheDependencyPath_Untyped: String? = null,
        cachePath: String? = null,
        cachePath_Untyped: String? = null,
        cacheReadOnly: Boolean? = null,
        cacheReadOnly_Untyped: String? = null,
        jobStatus: String? = null,
        jobStatus_Untyped: String? = null,
        token: String? = null,
        token_Untyped: String? = null,
        mvnToolchainId: String? = null,
        mvnToolchainId_Untyped: String? = null,
        mvnToolchainVendor: String? = null,
        mvnToolchainVendor_Untyped: String? = null,
        showDownloadProgress: Boolean? = null,
        showDownloadProgress_Untyped: String? = null,
        problemMatcher: Boolean? = null,
        problemMatcher_Untyped: String? = null,
        _customInputs: Map<String, String> = mapOf(),
        _customVersion: String? = null,
    ) : this(javaVersion = javaVersion, javaVersion_Untyped = javaVersion_Untyped, javaVersionFile = javaVersionFile, javaVersionFile_Untyped = javaVersionFile_Untyped, distribution = distribution, distribution_Untyped = distribution_Untyped, javaPackage = javaPackage, javaPackage_Untyped = javaPackage_Untyped, architecture = architecture, architecture_Untyped = architecture_Untyped, jdkFile = jdkFile, jdkFile_Untyped = jdkFile_Untyped, checkLatest = checkLatest, checkLatest_Untyped = checkLatest_Untyped, forceDownload = forceDownload, forceDownload_Untyped = forceDownload_Untyped, setDefault = setDefault, setDefault_Untyped = setDefault_Untyped, verifySignature = verifySignature, verifySignature_Untyped = verifySignature_Untyped, verifySignaturePublicKey = verifySignaturePublicKey, verifySignaturePublicKey_Untyped = verifySignaturePublicKey_Untyped, serverId = serverId, serverId_Untyped = serverId_Untyped, serverUsernameEnvVar = serverUsernameEnvVar, serverUsernameEnvVar_Untyped = serverUsernameEnvVar_Untyped, serverUsername = serverUsername, serverUsername_Untyped = serverUsername_Untyped, serverPasswordEnvVar = serverPasswordEnvVar, serverPasswordEnvVar_Untyped = serverPasswordEnvVar_Untyped, serverPassword = serverPassword, serverPassword_Untyped = serverPassword_Untyped, mvnServerCredentials = mvnServerCredentials, mvnServerCredentials_Untyped = mvnServerCredentials_Untyped, mvnServerRepositoryOrigins = mvnServerRepositoryOrigins, mvnServerRepositoryOrigins_Untyped = mvnServerRepositoryOrigins_Untyped, mvnRepositories = mvnRepositories, mvnRepositories_Untyped = mvnRepositories_Untyped, mvnPluginRepositories = mvnPluginRepositories, mvnPluginRepositories_Untyped = mvnPluginRepositories_Untyped, mvnMirrors = mvnMirrors, mvnMirrors_Untyped = mvnMirrors_Untyped, mvnRepositoriesIncludeCentral = mvnRepositoriesIncludeCentral, mvnRepositoriesIncludeCentral_Untyped = mvnRepositoriesIncludeCentral_Untyped, mvnRepositoriesPrioritizeCentral = mvnRepositoriesPrioritizeCentral, mvnRepositoriesPrioritizeCentral_Untyped = mvnRepositoriesPrioritizeCentral_Untyped, settingsPath = settingsPath, settingsPath_Untyped = settingsPath_Untyped, overwriteSettings = overwriteSettings, overwriteSettings_Untyped = overwriteSettings_Untyped, gpgPrivateKey = gpgPrivateKey, gpgPrivateKey_Untyped = gpgPrivateKey_Untyped, gpgPassphraseEnvVar = gpgPassphraseEnvVar, gpgPassphraseEnvVar_Untyped = gpgPassphraseEnvVar_Untyped, gpgPassphrase = gpgPassphrase, gpgPassphrase_Untyped = gpgPassphrase_Untyped, cache = cache, cache_Untyped = cache_Untyped, cacheJdk = cacheJdk, cacheJdk_Untyped = cacheJdk_Untyped, cacheDependencyPath = cacheDependencyPath, cacheDependencyPath_Untyped = cacheDependencyPath_Untyped, cachePath = cachePath, cachePath_Untyped = cachePath_Untyped, cacheReadOnly = cacheReadOnly, cacheReadOnly_Untyped = cacheReadOnly_Untyped, jobStatus = jobStatus, jobStatus_Untyped = jobStatus_Untyped, token = token, token_Untyped = token_Untyped, mvnToolchainId = mvnToolchainId, mvnToolchainId_Untyped = mvnToolchainId_Untyped, mvnToolchainVendor = mvnToolchainVendor, mvnToolchainVendor_Untyped = mvnToolchainVendor_Untyped, showDownloadProgress = showDownloadProgress, showDownloadProgress_Untyped = showDownloadProgress_Untyped, problemMatcher = problemMatcher, problemMatcher_Untyped = problemMatcher_Untyped, _customInputs = _customInputs, _customVersion = _customVersion)

    @Suppress("SpreadOperator")
    override fun toYamlArguments(): LinkedHashMap<String, String> = linkedMapOf(
        *listOfNotNull(
            javaVersion?.let { "java-version" to it },
            javaVersion_Untyped?.let { "java-version" to it },
            javaVersionFile?.let { "java-version-file" to it },
            javaVersionFile_Untyped?.let { "java-version-file" to it },
            distribution?.let { "distribution" to it.stringValue },
            distribution_Untyped?.let { "distribution" to it },
            javaPackage?.let { "java-package" to it.stringValue },
            javaPackage_Untyped?.let { "java-package" to it },
            architecture?.let { "architecture" to it },
            architecture_Untyped?.let { "architecture" to it },
            jdkFile?.let { "jdk-file" to it },
            jdkFile_Untyped?.let { "jdk-file" to it },
            checkLatest?.let { "check-latest" to it.toString() },
            checkLatest_Untyped?.let { "check-latest" to it },
            forceDownload?.let { "force-download" to it.toString() },
            forceDownload_Untyped?.let { "force-download" to it },
            setDefault?.let { "set-default" to it.toString() },
            setDefault_Untyped?.let { "set-default" to it },
            verifySignature?.let { "verify-signature" to it.toString() },
            verifySignature_Untyped?.let { "verify-signature" to it },
            verifySignaturePublicKey?.let { "verify-signature-public-key" to it },
            verifySignaturePublicKey_Untyped?.let { "verify-signature-public-key" to it },
            serverId?.let { "server-id" to it },
            serverId_Untyped?.let { "server-id" to it },
            serverUsernameEnvVar?.let { "server-username-env-var" to it },
            serverUsernameEnvVar_Untyped?.let { "server-username-env-var" to it },
            serverUsername?.let { "server-username" to it },
            serverUsername_Untyped?.let { "server-username" to it },
            serverPasswordEnvVar?.let { "server-password-env-var" to it },
            serverPasswordEnvVar_Untyped?.let { "server-password-env-var" to it },
            serverPassword?.let { "server-password" to it },
            serverPassword_Untyped?.let { "server-password" to it },
            mvnServerCredentials?.let { "mvn-server-credentials" to it },
            mvnServerCredentials_Untyped?.let { "mvn-server-credentials" to it },
            mvnServerRepositoryOrigins?.let { "mvn-server-repository-origins" to it.joinToString("\n") },
            mvnServerRepositoryOrigins_Untyped?.let { "mvn-server-repository-origins" to it },
            mvnRepositories?.let { "mvn-repositories" to it.joinToString("\n") },
            mvnRepositories_Untyped?.let { "mvn-repositories" to it },
            mvnPluginRepositories?.let { "mvn-plugin-repositories" to it.joinToString("\n") },
            mvnPluginRepositories_Untyped?.let { "mvn-plugin-repositories" to it },
            mvnMirrors?.let { "mvn-mirrors" to it.joinToString("\n") },
            mvnMirrors_Untyped?.let { "mvn-mirrors" to it },
            mvnRepositoriesIncludeCentral?.let { "mvn-repositories-include-central" to it.toString() },
            mvnRepositoriesIncludeCentral_Untyped?.let { "mvn-repositories-include-central" to it },
            mvnRepositoriesPrioritizeCentral?.let { "mvn-repositories-prioritize-central" to it.toString() },
            mvnRepositoriesPrioritizeCentral_Untyped?.let { "mvn-repositories-prioritize-central" to it },
            settingsPath?.let { "settings-path" to it },
            settingsPath_Untyped?.let { "settings-path" to it },
            overwriteSettings?.let { "overwrite-settings" to it.toString() },
            overwriteSettings_Untyped?.let { "overwrite-settings" to it },
            gpgPrivateKey?.let { "gpg-private-key" to it },
            gpgPrivateKey_Untyped?.let { "gpg-private-key" to it },
            gpgPassphraseEnvVar?.let { "gpg-passphrase-env-var" to it },
            gpgPassphraseEnvVar_Untyped?.let { "gpg-passphrase-env-var" to it },
            gpgPassphrase?.let { "gpg-passphrase" to it },
            gpgPassphrase_Untyped?.let { "gpg-passphrase" to it },
            cache?.let { "cache" to it.stringValue },
            cache_Untyped?.let { "cache" to it },
            cacheJdk?.let { "cache-jdk" to it.toString() },
            cacheJdk_Untyped?.let { "cache-jdk" to it },
            cacheDependencyPath?.let { "cache-dependency-path" to it },
            cacheDependencyPath_Untyped?.let { "cache-dependency-path" to it },
            cachePath?.let { "cache-path" to it },
            cachePath_Untyped?.let { "cache-path" to it },
            cacheReadOnly?.let { "cache-read-only" to it.toString() },
            cacheReadOnly_Untyped?.let { "cache-read-only" to it },
            jobStatus?.let { "job-status" to it },
            jobStatus_Untyped?.let { "job-status" to it },
            token?.let { "token" to it },
            token_Untyped?.let { "token" to it },
            mvnToolchainId?.let { "mvn-toolchain-id" to it },
            mvnToolchainId_Untyped?.let { "mvn-toolchain-id" to it },
            mvnToolchainVendor?.let { "mvn-toolchain-vendor" to it },
            mvnToolchainVendor_Untyped?.let { "mvn-toolchain-vendor" to it },
            showDownloadProgress?.let { "show-download-progress" to it.toString() },
            showDownloadProgress_Untyped?.let { "show-download-progress" to it },
            problemMatcher?.let { "problem-matcher" to it.toString() },
            problemMatcher_Untyped?.let { "problem-matcher" to it },
            *_customInputs.toList().toTypedArray(),
        ).toTypedArray()
    )

    override fun buildOutputObject(stepId: String): Outputs = Outputs(stepId)

    public sealed class Distribution(
        public val stringValue: String,
    ) {
        public object Corretto : SetupJava.Distribution("corretto")

        public object Dragonwell : SetupJava.Distribution("dragonwell")

        public object Graalvm : SetupJava.Distribution("graalvm")

        public object GraalvmCommunity : SetupJava.Distribution("graalvm-community")

        public object Jdkfile : SetupJava.Distribution("jdkfile")

        public object Jetbrains : SetupJava.Distribution("jetbrains")

        public object Kona : SetupJava.Distribution("kona")

        public object Liberica : SetupJava.Distribution("liberica")

        public object LibericaNik : SetupJava.Distribution("liberica-nik")

        public object Microsoft : SetupJava.Distribution("microsoft")

        public object Oracle : SetupJava.Distribution("oracle")

        public object OracleOpenjdk : SetupJava.Distribution("oracle-openjdk")

        public object Redhat : SetupJava.Distribution("redhat")

        public object Sapmachine : SetupJava.Distribution("sapmachine")

        public object Semeru : SetupJava.Distribution("semeru")

        public object Temurin : SetupJava.Distribution("temurin")

        public object Zulu : SetupJava.Distribution("zulu")

        public class Custom(
            customStringValue: String,
        ) : SetupJava.Distribution(customStringValue)
    }

    public sealed class JavaPackage(
        public val stringValue: String,
    ) {
        public object Jdk : SetupJava.JavaPackage("jdk")

        public object JdkPlusCrac : SetupJava.JavaPackage("jdk+crac")

        public object JdkPlusFt : SetupJava.JavaPackage("jdk+ft")

        public object JdkPlusFx : SetupJava.JavaPackage("jdk+fx")

        public object JdkPlusJcef : SetupJava.JavaPackage("jdk+jcef")

        public object JdkPlusJmods : SetupJava.JavaPackage("jdk+jmods")

        public object Jre : SetupJava.JavaPackage("jre")

        public object JrePlusCrac : SetupJava.JavaPackage("jre+crac")

        public object JrePlusFt : SetupJava.JavaPackage("jre+ft")

        public object JrePlusFx : SetupJava.JavaPackage("jre+fx")

        public object JrePlusJcef : SetupJava.JavaPackage("jre+jcef")

        public class Custom(
            customStringValue: String,
        ) : SetupJava.JavaPackage(customStringValue)
    }

    public sealed class BuildPlatform(
        public val stringValue: String,
    ) {
        public object Gradle : SetupJava.BuildPlatform("gradle")

        public object Maven : SetupJava.BuildPlatform("maven")

        public object Sbt : SetupJava.BuildPlatform("sbt")

        public class Custom(
            customStringValue: String,
        ) : SetupJava.BuildPlatform(customStringValue)
    }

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
