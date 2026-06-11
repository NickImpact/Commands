plugins {
    id("impactdev.loom-conventions")
    id("impactdev.publishing-conventions")
}

architectury {
    platformSetupLoomIde()
    neoForge()
}

dependencies {
    neoForge(libs.neoforge)
    implementation("com.mojang:brigadier:1.3.10")

    api(project(":common"))
    include(implementation("org.incendo:cloud-neoforge:2.0.0-beta.16")!!)
}

tasks {
    processResources {
        inputs.property("version", rootProject.version)

        filesMatching("META-INF/neoforge.mods.toml") {
            expand("version" to rootProject.version)
        }
    }
}