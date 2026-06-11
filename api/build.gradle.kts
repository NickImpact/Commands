plugins {
    id("impactdev.base-conventions")
    id("impactdev.publishing-conventions")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

dependencies {
    implementation("com.mojang:brigadier:1.3.10")

    // Cloud 2
    api("org.incendo:cloud-core:2.0.0")
    api("org.incendo:cloud-annotations:2.0.0")
    api("org.incendo:cloud-brigadier:2.0.0-beta.15")
    api("org.incendo:cloud-minecraft-extras:2.0.0-beta.15")
    api("org.incendo:cloud-processors-confirmation:1.0.0-rc.1")
    api("org.incendo:cloud-processors-cooldown:1.0.0-rc.1")
    api("org.incendo:cloud-processors-requirements:1.0.0-rc.1")


    // Impactor
    api("net.impactdev.impactor.api:players:5.3.6-SNAPSHOT")
}