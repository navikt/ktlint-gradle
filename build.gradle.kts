buildscript {
    repositories {
        google()
        mavenCentral()
    }
}

plugins {
    kotlin("jvm") apply false
    id("com.android.application") apply false
    kotlin("multiplatform") apply false
    // Nav fork: applies the plugin under its Nav-specific id, since this build's own
    // ktlint task dogfoods the plugin defined by the included `plugin` build.
    id("no.nav.ktlintgradle.ktlint")
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

tasks.withType(Wrapper::class.java).configureEach {
    gradleVersion = pluginLibs.versions.gradleWrapper.get()
    distributionSha256Sum = pluginLibs.versions.gradleWrapperSha.get()
    distributionType = Wrapper.DistributionType.BIN
}
