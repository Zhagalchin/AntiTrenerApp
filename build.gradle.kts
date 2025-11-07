// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    id("com.google.devtools.ksp") version libs.versions.ksp apply false
    kotlin("jvm") version "2.2.21" apply false
    kotlin("plugin.serialization") version "2.2.21"
    id ("com.google.dagger.hilt.android") version "2.57.2" apply false

}
buildscript {
    dependencies {
        classpath(kotlin("gradle-plugin", version = "2.2.10"))
    }
}