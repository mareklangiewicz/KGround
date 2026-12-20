plugins {
  kotlin("multiplatform") version "2.5.0"
}

val stagedVersion = providers.gradleProperty("karCheckVersion").get()
val stagedRepo = providers.gradleProperty("karCheckRepo").get()

repositories {
  exclusiveContent {
    forRepository {
      maven {
        url = uri(stagedRepo)
        metadataSources { gradleMetadata() }
      }
    }
    filter { includeGroup("pl.mareklangiewicz") }
  }
  mavenCentral()
}

kotlin {
  jvm()
  js { nodejs() }
  linuxX64()

  sourceSets.commonMain.dependencies {
    implementation("pl.mareklangiewicz:kground:$stagedVersion")
  }
}
