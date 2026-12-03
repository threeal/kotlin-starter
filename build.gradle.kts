plugins {
    alias(libs.plugins.buildconfig)
    alias(libs.plugins.detekt)
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kover)
    alias(libs.plugins.ktfmt)
    alias(libs.plugins.maven.publish)
    application
}

group = "io.github.threeal"

version = "0.1.0"

description = "An example library and CLI for generating a Fibonacci sequence"

repositories { mavenCentral() }

dependencies {
    implementation(libs.clikt.core)
    testImplementation(libs.kotlin.test)
}

dependencyLocking { lockAllConfigurations() }

application { mainClass = "io.github.threeal.bonacci.cli.MainKt" }

buildConfig {
    packageName("io.github.threeal.bonacci.cli")
    buildConfigField("VERSION", version.toString())
}

detekt { allRules = true }

kotlin { compilerOptions { allWarningsAsErrors = true } }

kover {
    reports {
        filters { excludes { packages("io.github.threeal.bonacci.cli") } }
        verify { rule { minBound(100) } }
    }
}

ktfmt { kotlinLangStyle() }

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    pom {
        name = "Bonacci"
        description = project.description
        url = "https://github.com/threeal/kotlin-starter"
        licenses {
            license {
                name = "The Unlicense"
                url = "https://unlicense.org/"
            }
        }
        developers { developer { name = "Leonardo Bonacci" } }
        scm {
            url = "https://github.com/threeal/kotlin-starter"
            connection = "scm:git:https://github.com/threeal/kotlin-starter.git"
            developerConnection = "scm:git:ssh://git@github.com/threeal/kotlin-starter.git"
        }
    }
}

tasks.test { useJUnitPlatform() }
