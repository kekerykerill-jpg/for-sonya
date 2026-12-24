plugins {
    id("com.android.application")
}

val copyWebPage by tasks.registering(Copy::class) {
    from(rootProject.file("index.html"))
    into(layout.buildDirectory.dir("generated/webAssets"))
}

android {
    namespace = "ru.kekerykerill.forsonya"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.kekerykerill.forsonya"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    sourceSets {
        getByName("main").assets.srcDir(layout.buildDirectory.dir("generated/webAssets"))
    }
}

tasks.named("preBuild").configure {
    dependsOn(copyWebPage)
}
