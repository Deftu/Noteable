package dev.deftu.noteable.config

import dev.deftu.noteable.NoteActions
import dev.deftu.noteable.Noteable
import dev.deftu.noteable.gui.PinnedNotesList
import org.polyfrost.oneconfig.api.config.v1.KtConfig
import org.polyfrost.oneconfig.api.config.v1.MetaKeys
import org.polyfrost.oneconfig.api.config.v1.Visualizer
import org.polyfrost.oneconfig.api.config.v1.set
import org.polyfrost.oneconfig.api.platform.v1.DesktopHelper
import java.net.URI

object NoteableConfig : KtConfig("noteable.json", Noteable.NAME, Category.QOL, Noteable.ICON) {
    private const val GENERAL = "General"
    private const val SUPPORT = "Support"

    val openNotes by button(
        name = "Notes",
        description = "Write, edit, pin and delete your notes.",
        category = GENERAL,
        subcategory = "Notes",
        text = "Open",
    ) { NoteActions.openNotes() }

    val openFolder by button(
        name = "Notes folder",
        description = "Each note is stored as its own file in this folder.",
        category = GENERAL,
        subcategory = "Notes",
        text = "Open",
    ) { NoteActions.openFolder() }

    var pinNewNotes by switch(
        name = "Pin new notes",
        def = false,
        description = "Pins each new note to your HUD as soon as it is created.",
        category = GENERAL,
        subcategory = "Notes",
    )

    val pinnedNotes by DummyProvider(
        "Pinned notes",
        "Each pinned note is its own HUD. Move, style and duplicate them in the HUD editor.",
        GENERAL,
        "HUD",
        Visualizer { PinnedNotesList() },
    ) { this[MetaKeys.FULL_WIDTH] = true }

    val openDiscord by button(
        name = "Discord",
        text = "Join",
        description = "Get help or suggest features.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://discord.gg/ubpYRpUknB")) }

    val reportBug by button(
        name = "Report a bug",
        text = "Open",
        description = "Open an issue on GitHub.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://github.com/Deftu/Noteable/issues")) }

    val copyDebugInfo by button(
        name = "Debug info",
        text = "Copy",
        description = "Copies your versions and mod list, so you can paste them into a bug report.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DebugInfo.copy() }

    val openKofi by button(
        name = "Ko-fi",
        text = "Open",
        description = "Leave a tip if you enjoy the mod.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://go.deftu.dev/kofi")) }

    val moreMods by button(
        name = "More of my mods",
        text = "Open",
        description = "See my other mods on Modrinth.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://go.deftu.dev/modrinth")) }
}
