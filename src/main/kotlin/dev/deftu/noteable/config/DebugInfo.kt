package dev.deftu.noteable.config

import dev.deftu.noteable.Noteable
import net.fabricmc.loader.api.FabricLoader
import net.fabricmc.loader.api.ModContainer
import org.polyfrost.oneconfig.api.notifications.v1.Notifications
import org.polyfrost.oneconfig.utils.v1.ClipboardHelper

object DebugInfo {
    private val VERSIONS = listOf(Noteable.ID, "minecraft", "fabricloader", "oneconfig", "java")

    fun copy() {
        if (ClipboardHelper.setString(build())) {
            Notifications.success("Copied", "Paste it into your bug report or support ticket.")
        } else {
            Notifications.error("Couldn't copy", "Your clipboard isn't available right now.")
        }
    }

    private fun build(): String {
        val loader = FabricLoader.getInstance()
        val versions = VERSIONS.mapNotNull { loader.getModContainer(it).orElse(null) }
            .map { "${it.metadata.name} ${it.version}" }
        val mods = loader.allMods
            .filter { it.metadata.id !in VERSIONS && !it.containingMod.isPresent }
            .map { "${it.metadata.id} ${it.version}" }
            .sorted()
        return (versions + "" + "Mods (${mods.size}):" + mods).joinToString("\n")
    }

    private val ModContainer.version: String
        get() = metadata.version.friendlyString
}
