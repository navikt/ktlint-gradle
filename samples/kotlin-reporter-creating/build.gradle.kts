plugins {
    id("no.nav.ktlintgradle.ktlint")
    kotlin("jvm")
}

dependencies {
    compileOnly("com.pinterest.ktlint:ktlint-cli-reporter-core:1.0.1")
}

ktlint {
    version = "1.0.1"
}
