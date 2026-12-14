
import java.util.Properties

plugins {
    id("com.android.application")
}

val signingFile = file(
    "${System.getProperty("user.home")}/.config/HC4Lab/signing.properties"
)

check(signingFile.isFile) {
    "HC4Lab signing.properties not found"
}

val signingProps = Properties().apply {
    signingFile.inputStream().use { load(it) }
}

val requiredKeys = listOf(
    "storeFile",
    "storePassword",
    "keyAlias",
    "keyPassword"
)

requiredKeys.forEach {
    check(!signingProps.getProperty(it).isNullOrBlank()) {
        "Missing '$it' in signing.properties"
    }
}

android {
    namespace = "org.corruptlabs.vulnlab"
    compileSdk = 36

    defaultConfig {
        applicationId = "org.corruptlabs.vulnlab"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("release") {
            storeFile = file(signingProps.getProperty("storeFile"))
            storePassword = signingProps.getProperty("storePassword")
            keyAlias = signingProps.getProperty("keyAlias")
            keyPassword = signingProps.getProperty("keyPassword")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
        }
    }
}

