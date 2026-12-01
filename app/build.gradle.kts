import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.serialization)
}

// Las credenciales viven únicamente en local.properties (ignorado por Git).
val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")
if (localPropertiesFile.exists()) {
    localPropertiesFile.inputStream().use { localProperties.load(it) }
}

fun propiedadLocal(nombre: String): String =
    (localProperties.getProperty(nombre) ?: "")
        .trim()
        .removeSurrounding("\"")

fun cadenaBuildConfig(valor: String): String {
    val escapado = valor.replace("\\", "\\\\").replace("\"", "\\\"")
    return "\"$escapado\""
}

android {
    namespace = "com.uteq.software.infouteq"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.uteq.software.infouteq"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Se inyectan en BuildConfig y nunca se escriben en código versionado.
        buildConfigField("String", "SUPABASE_URL", cadenaBuildConfig(propiedadLocal("SUPABASE_URL")))
        buildConfigField("String", "SUPABASE_KEY", cadenaBuildConfig(propiedadLocal("SUPABASE_KEY")))
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.material)

    // Supabase + Ktor + serialización JSON
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.ktor.client.android)
    implementation(libs.kotlinx.serialization.json)

    // Carga de imágenes
    implementation(libs.glide)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}
