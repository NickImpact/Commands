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

    api(project(":common"))
    include(modImplementation("org.incendo:cloud-neoforge:2.0.0-beta.9")!!)
}

tasks {
    processResources {
        inputs.property("version", rootProject.version)

        filesMatching("META-INF/neoforge.mods.toml") {
            expand("version" to rootProject.version)
        }
    }
}