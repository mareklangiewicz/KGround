@file:Suppress("PackageDirectoryMismatch")

package pl.mareklangiewicz.kgroundx.workflows

import io.github.typesafegithub.workflows.domain.triggers.Push
import io.github.typesafegithub.workflows.domain.triggers.Trigger
import io.github.typesafegithub.workflows.domain.triggers.WorkflowDispatch
import io.github.typesafegithub.workflows.yaml.generateYaml
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.fail

class MyWorkflowsTest {

  @Test fun kgroundDBuildYamlIsUpToDate() = checkCommittedWorkflow("dbuild")
  @Test fun kgroundDReleaseYamlIsUpToDate() = checkCommittedWorkflow("drelease")
  @Test fun kgroundDDepsubYamlIsUpToDate() = checkCommittedWorkflow("ddepsub")

  @Test fun gradleActionsUseOpenSourceCaching() {
    for (name in myDWorkflowNames(isPublic = true)) {
      val yaml = myDefaultWorkflowForProject(name, "KGround", isPublic = true).generateYaml()
      val steps = yaml.split("    - id:").filter { "uses: 'gradle/actions/" in it }
      assertTrue(steps.isNotEmpty() && steps.all { "cache-provider: 'basic'" in it }, yaml)
    }
  }

  private fun checkCommittedWorkflow(name: String) {
    val committed = File("../.github/workflows/$name.yml")
    val expected = myDefaultWorkflowForProject(name, "KGround", isPublic = true).generateYaml()
    if (committed.readText() == expected) return
    val out = File("build/generated/$name.yml").apply { parentFile.mkdirs(); writeText(expected) }
    fail("${committed.canonicalPath} is out of date with the generator.\nRegenerate: cp ${out.canonicalPath} ${committed.canonicalPath}")
  }

  @Test fun kgroundReleaseChecksTheTagAndStagedArchivesBeforeUploadingOrPublishing() {
    val yaml = myDefaultWorkflowForProject("drelease", "KGround", isPublic = true).generateYaml()
    val steps = yaml.split("    - id:")
    val required = listOf(
      "actions/checkout@", "./gradlew :checkReleaseTag ", "./gradlew build ",
      "bash checks/kar/run.sh", "actions/upload-artifact@", "./gradlew publishAndReleaseToMavenCentral ",
    )
    val positions = required.map { action -> steps.indexOfFirst { action in it } }
    assertTrue(positions.first() > 0 && positions.zipWithNext().all { (a, b) -> a < b }, yaml)
    assertTrue("continue-on-error: true" !in yaml, yaml)
  }

  @Test fun publishingSecretsAreOnlyAvailableToTheFinalCentralStep() {
    for (project in listOf("KGround", "SMokK")) {
      val yaml = myDefaultWorkflowForProject("drelease", project, isPublic = true).generateYaml()
      val steps = yaml.split("    - id:")
      assertTrue("./gradlew publishAndReleaseToMavenCentral " in steps.last(), yaml)
      assertTrue(steps.dropLast(1).none { "secrets." in it }, yaml)
      assertEquals(5, steps.last().lines().count { "secrets.KL_" in it }, yaml)
    }
  }

  /** Private repos pay for Actions minutes, and nothing in them is released or watched by others. */
  @Test fun privateProjectsGetOnlyDBuild() {
    assertEquals(listOf("dbuild"), myDWorkflowNames(isPublic = false))
    assertEquals(listOf("dbuild", "drelease", "ddepsub"), myDWorkflowNames(isPublic = true))
  }

  @Test fun privateDBuildRunsOnlyWhenDispatchedByHand() {
    val on = myDefaultBuildWorkflowForProject("AreaKim", isPublic = false).on
    assertEquals(listOf<Trigger>(WorkflowDispatch()), on)
  }

  /** kthreelhu is public but publishes nothing (no publish plugin): the task would not even exist. */
  @Test fun releaseOfUnpublishedPublicProjectDoesNotPublishToCentral() {
    val yaml = myDefaultWorkflowForProject("drelease", "kthreelhu", isPublic = true).generateYaml()
    assertTrue("publishAndReleaseToMavenCentral" !in yaml, yaml)
    assertTrue("secrets." !in yaml, yaml)
    val yamlPublishing = myDefaultWorkflowForProject("drelease", "SMokK", isPublic = true).generateYaml()
    assertTrue("checkReleaseTag" !in yamlPublishing && "checks/kar" !in yamlPublishing, yamlPublishing)
    assertTrue("publishAndReleaseToMavenCentral" in yamlPublishing, yamlPublishing)
  }

  @Test fun publicDBuildStillRunsOnPush() {
    val on = myDefaultBuildWorkflowForProject("KGround", isPublic = true).on
    assertTrue(on.any { it is Push }, "public dbuild lost its push trigger: $on")
  }
}
