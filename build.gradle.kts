@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
    alias(libs.plugins.dokka)
    alias(libs.plugins.gitSemVer)
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.qa)
    alias(libs.plugins.npm.publish)
    alias(libs.plugins.multiJvmTesting)
    alias(libs.plugins.publishOnCentral)
    alias(libs.plugins.taskTree)
}

group = "org.danilopianini"

repositories {
    google()
    mavenCentral()
}

multiJvm {
    jvmVersionForCompilation.set(8)
}

kotlin {
    jvmToolchain(8)

    jvm {
        testRuns["test"].executionTask.configure {
            useJUnitPlatform()
        }
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget = JvmTarget.JVM_1_8
                }
            }
        }
    }

    sourceSets {
        commonTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
    js {
        browser()
        nodejs()
        binaries.library()
    }
    wasmJs {
        browser()
        nodejs()
        d8()
        binaries.library()
    }
    wasmWasi {
        wasmtime()
        binaries.library()
    }
    val nativeSetup: KotlinNativeTarget.() -> Unit = {
        binaries {
            // uncomment these lines to produce native executables. Not needed for a pure Kotlin library.
//            sharedLib()
//            staticLib()
        }
    }
    applyDefaultHierarchyTemplate()
    /*
     * Linux 64
     */
    linuxX64(nativeSetup)
    linuxArm64(nativeSetup)
    /*
     * Win 64
     */
    mingwX64(nativeSetup)
    /*
     * Apple OSs
     */
    macosArm64(nativeSetup)
    iosArm64(nativeSetup)
    iosSimulatorArm64(nativeSetup)
    iosX64(nativeSetup)
    tvosArm64(nativeSetup)
    tvosSimulatorArm64(nativeSetup)
    watchosArm64(nativeSetup)
    watchosSimulatorArm64(nativeSetup)
    watchosDeviceArm64(nativeSetup)
    // Shared configuration
    targets.all {
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    allWarningsAsErrors = true
                    freeCompilerArgs.add("-Xexpect-actual-classes")
                }
            }
        }
    }
}

signing {
    if (System.getenv("CI") == "true") {
        val signingKey = project.findProperty("signingKey")?.toString()
        val signingPassword = project.findProperty("signingPassword")?.toString()
        useInMemoryPgpKeys(signingKey, signingPassword)
    }
}

publishOnCentral {
    repoOwner.set("DanySK")
    projectLongName.set("Template for Kotlin Multiplatform Project")
    projectDescription.set("A template repository for Kotlin Multiplatform projects")
    repository("https://maven.pkg.github.com/danysk/${rootProject.name}".lowercase()) {
        user.set("DanySK")
        password.set(System.getenv("GITHUB_TOKEN"))
    }
    publishing {
        publications {
            withType<MavenPublication> {
                pom {
                    developers {
                        developer {
                            name.set("Danilo Pianini")
                            email.set("danilo.pianini@gmail.com")
                            url.set("https://www.danilopianini.org/")
                        }
                    }
                }
            }
        }
    }
}

npmPublish {
    packages.configureEach {
        packageJson {
            // Required by npm trusted publishing: it must match the repository publishing the package
            repository {
                type.set("git")
                url.set("git+https://github.com/DanySK/${rootProject.name}.git")
            }
        }
    }
    registries {
        register("npmjs") {
            uri.set("https://registry.npmjs.org")
            /*
             * Trusted publishing: in GitHub Actions with the `id-token: write` permission,
             * npm authenticates through OIDC and needs no token.
             * A token (if provided) is still supported, e.g., for manual publications.
             */
            val npmToken = providers.gradleProperty("npmToken").filter { it.isNotBlank() }
            authToken.set(npmToken)
            val oidcAvailable = providers.environmentVariable("ACTIONS_ID_TOKEN_REQUEST_URL")
                .map { it.isNotBlank() }
                .orElse(false)
            dry.set(npmToken.map { false }.orElse(oidcAvailable.map { !it }))
        }
    }
}
