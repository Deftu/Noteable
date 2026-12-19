plugins {
    id("dev.kikugie.stonecutter")
    id("org.polyfrost.mod.root")
}

stonecutter active "26.3-fabric" /* [SC] DO NOT EDIT */

polyfrost {
    format { ratchetFrom = "origin/oneconfig" }
}

stonecutter parameters {
    replacements {
        string(eval(current.version, "<1.21.11")) {
            replace("net.minecraft.Util", "net.minecraft.util.Util")
        }
    }
}
