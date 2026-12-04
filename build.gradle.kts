plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

dependencies {
    implementation(libs.z3.turnkey)
}
