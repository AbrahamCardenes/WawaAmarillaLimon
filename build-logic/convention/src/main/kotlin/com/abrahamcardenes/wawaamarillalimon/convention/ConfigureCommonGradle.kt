package com.abrahamcardenes.wawaamarillalimon.convention

import com.abrahamcardenes.wawaamarillalimon.convention.utils.libs
import com.android.build.api.dsl.CommonExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

internal fun Project.configureCommonGradle(commonExtension: CommonExtension) {
    commonExtension.apply {
        defaultConfig.apply {
            compileSdk = libs.findVersion("projectCompileSdkVersion").get().toString().toInt()
            compileSdkMinor = libs.findVersion("projectCompileSdkMinorVersion").get().toString().toInt()
            minSdk = libs.findVersion("projectMinSdkVersion").get().toString().toInt()
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }

        compileOptions.apply {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }

        tasks.withType<KotlinCompile>().configureEach {
            compilerOptions {
                jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
            }
        }

        packaging.apply {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
                merges += "META-INF/LICENSE.md"
                merges += "META-INF/LICENSE-notice.md"
            }
        }

        ndkVersion = "29.0.14206865"
    }
}
