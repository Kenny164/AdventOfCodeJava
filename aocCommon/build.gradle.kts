plugins {
    id("java")
}

group = "com.peeekay.aocCommon"
version = "unspecified"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

sourceSets {
    main {
        resources.srcDirs(
            "../resources"
        )
    }
}