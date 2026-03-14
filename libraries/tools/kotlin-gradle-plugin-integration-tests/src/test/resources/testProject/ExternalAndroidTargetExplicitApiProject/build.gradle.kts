plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
    id("org.jetbrains.kotlin.test.fixes.android")
}

repositories {
    google()
    mavenCentral()
}

kotlin {
    androidLibrary {
        namespace = "com.jetbrains"
        compileSdk = 34
        minSdk = 21
    }

    jvmToolchain(17)

    sourceSets {
        remove(getByName("commonTest"))

        commonMain {
            kotlin.srcDir("src/main/kotlin")
        }

        val androidMain by getting {
            dependencies {
                compileOnly("com.google.android:android:4.1.1.4")
            }
        }
    }
}
