plugins {
    `java-library`
}

repositories {
    mavenCentral()
}

dependencies {
    api(libs.json.databind)
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useJUnitJupiter()
        }
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}
