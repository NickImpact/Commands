plugins {
    id("impactdev.base-conventions")
    id("impactdev.publishing-conventions")
}

dependencies {
    implementation("com.mojang:brigadier:1.3.10")

    api(project(":api"))
    api("net.impactdev.impactor.api:plugins:5.3.6-SNAPSHOT")

    implementation("com.github.ben-manes.caffeine:caffeine:3.1.8")
}