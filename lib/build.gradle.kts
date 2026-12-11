plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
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
//    toolchain {
//        languageVersion = JavaLanguageVersion.of(25)
//    }
}

tasks {
    compileJava {
        sourceCompatibility = "25"
        targetCompatibility = "25"
    }
}

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)

    signAllPublications()

    coordinates("net.oengus", "java-isocodes", "1.0-SNAPSHOT")

    pom {
        name.set("java-isocodes")
        description.set("Providing country (ISO 3166-1), subdivision (ISO 3166-2), language (ISO 639-3), currency (ISO 4217) and scripts (ISO 15924)")
        inceptionYear.set("2026")
        url.set("https://github.com/oengusio/java-isocodes")

        developers {
            developer {
                id.set("duncte123")
                name.set("Duncan Sterken")
                url.set("https://duncte123.dev")
            }
        }

        licenses {
            license {
                name.set("MIT")
                url.set("https://opensource.org/license/MIT")
            }
        }

        scm {
            connection.set("scm:git:git://github.com/oengusio/java-isocodes.git")
            developerConnection.set("scm:git:ssh://github.com/oengusio/java-isocodes.git")
            url.set("https://github.com/oengusio/java-isocodes")
        }
    }
}
