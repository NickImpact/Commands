plugins {
    id("impactdev.loom-conventions")
    id("impactdev.publishing-conventions")
}

architectury {
    platformSetupLoomIde()
    fabric()
}

dependencies {
    implementation("net.fabricmc:fabric-loader:${rootProject.property("fabric-loader")}")
    implementation(fabricApi.module("fabric-lifecycle-events-v1", rootProject.property("fabric-api").toString()))
    implementation("com.mojang:brigadier:1.3.10")

    api(project(":common"))
    include(implementation("org.incendo:cloud-fabric:2.0.0-beta.16") {
        exclude("net.fabricmc.fabric-api")
    }!!)
}

tasks {
    processResources {
        inputs.property("version", rootProject.version)

        filesMatching("fabric.mod.json") {
            expand("version" to rootProject.version)
        }
    }
}