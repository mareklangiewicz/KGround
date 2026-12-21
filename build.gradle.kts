// region [[Basic Root Build Imports and Plugs]]

import pl.mareklangiewicz.defaults.*
import pl.mareklangiewicz.utils.*
import pl.mareklangiewicz.deps.*
import pl.mareklangiewicz.templatefun.*

plugins {
  plug(plugs.TemplateFun) apply false
  plug(plugs.KotlinMulti) apply false
  plug(plugs.KotlinJvm) apply false
}

// endregion [[Basic Root Build Imports and Plugs]]

defaultGroupAndVerAndDescription(gradle.extLib)

tasks.register("checkReleaseTag") {
  val expected = "refs/tags/v${project.version}"
  val ref = providers.environmentVariable("GITHUB_REF")
  doLast {
    check(ref.orNull == expected) { "Expected release ref $expected, got ${ref.orNull}" }
  }
}
