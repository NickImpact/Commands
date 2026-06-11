plugins {
    id("impactdev.base-conventions")

    id("dev.architectury.loom-no-remap")
    id("architectury-plugin")
}

architectury {
    minecraft = rootProject.property("minecraft").toString()
}

dependencies {
    minecraft("net.minecraft:minecraft:${rootProject.property("minecraft")}")
}