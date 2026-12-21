
// region [[Basic MPP App Build Imports and Plugs]]

import org.jetbrains.kotlin.gradle.dsl.*
import org.jetbrains.kotlin.gradle.plugin.*
import pl.mareklangiewicz.defaults.*
import pl.mareklangiewicz.deps.*
import pl.mareklangiewicz.utils.*
import pl.mareklangiewicz.templatefun.*

plugins {
  plugAll(plugs.TemplateFunNoVer, plugs.KotlinMulti)
}

// endregion [[Basic MPP App Build Imports and Plugs]]


defaultBuildTemplateForBasicMppApp(publish = LibPublish()) {
  implementation(project(":template-basic-lib"))
}
