plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.sqldelight)
}

kotlin {
    jvmToolchain(17)
    androidTarget()
    jvm("desktop")
    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(libs.sqldelight.runtime)
                implementation(libs.sqldelight.coroutines)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.koin.core)
            }
        }
        val androidMain by getting {
            dependencies { implementation(libs.sqldelight.android.driver) }
        }
        val desktopMain by getting {
            dependencies { implementation(libs.sqldelight.sqlite.driver) }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(libs.kotlinx.coroutines.test)
            }
        }
    }
}

android {
    namespace = "com.orbit.app.database"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    defaultConfig { minSdk = libs.versions.android.minSdk.get().toInt() }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

sqldelight {
    databases {
        create("OrbitDatabase") {
            packageName.set("com.orbit.app.database")
            // Dibutuhkan untuk sintaks UPSERT (ON CONFLICT ... DO UPDATE), SQLite >= 3.24
            dialect(libs.sqldelight.dialect.sqlite324)
        }
    }
}
