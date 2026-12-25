# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [3.5.2] - 2026-12-25

### Fixed

- `/noteable` and `/notes` not working.

## [3.5.1] - 2026-12-25

### Added

- A Discord link in Mod Menu, which also shows in the mod's settings with OneConfig 1.13.0 or newer.

### Changed

- The Discord button in the Support category now opens the invite directly.

## [3.5.0] - 2026-12-24

### Added

- A Support category in the settings, with links to Discord, the bug tracker, Ko-fi and my other mods, plus a button that copies debug info for bug reports.

## [3.4.0] - 2026-12-20

### Changed

- Now needs OneConfig 1.12.1 or newer.
- Now needs Fabric Loader 0.19.5 or newer, or 0.20.1 or newer on 26.4.
- The 26.4 build now targets 26.4.1.

### Removed

- Dropped support for Minecraft 1.21.4 to 1.21.10.

## [3.3.0] - 2026-12-09

### Added

- Works on Minecraft 26.4, where it needs OneConfig 1.11.2 or newer.

## [3.2.0] - 2026-12-01

### Added

- The Notes page works with a controller through Controlify on 1.21.1 and newer. Press Y on a note to pin or unpin it, and B to close the note you're editing.

### Changed

- Updated to OneConfig 1.10.0.

## [3.1.0] - 2026-11-21

### Changed

- Updated to OneConfig 1.9.0, which needs PolyCompose installed.

## [3.0.1] - 2026-11-17

### Changed

- Updated to OneConfig 1.8.0.

## [3.0.0] - 2026-11-08

### Added

- Added a Notes page to the OneConfig sidebar, where you write, edit, pin, copy and delete notes.
- Notes can have an icon, which their HUD shows beside the title.
- The editor's toolbar inserts your coordinates, dimension, biome, facing, world or server, player name or the current date at the cursor.
- The toolbar also adds checklist items, bullets and dividers. HUDs draw them as real checkboxes, bullets and lines, and you can tick a checklist item on the HUD while chat is open.
- Notes remember when they were created and last edited.
- Added `/noteable new`, `list`, `open`, `pin`, `copy` and `folder`, with `/notes` as a shorter alias.

### Changed

- Noteable now runs on OneConfig and needs it installed. All of its settings are in the OneConfig menu.
- Each pinned note is its own HUD. Move, resize and style it in the OneConfig HUD editor like any other HUD. You can duplicate a HUD to show a note twice, or point it at a different note in its settings.
- Each note is now saved as its own file in `config/Noteable`. Notes from older versions move over on first launch, and the ones you had pinned get a HUD.
- Supports Minecraft 1.21.1 to 26.3 on Fabric and 1.8.9 on Ornithe.
- Noteable is now licensed under AGPL-3.0-or-later.

### Removed

- Dropped support for Forge, NeoForge and Minecraft 1.12.2 to 1.20.6.

## [2.1.0] - 2025-03-21

### Changed

- Switched text rendering to Textualizer and updated OmniCore.

## [2.0.0] - 2025-03-18

### Added

- Added support for Minecraft 1.8.9, 1.12.2 and 1.16.5 to 1.21.4 on Fabric, Forge and NeoForge

## [1.2.1] - 2022-11-06

### Added

- Added precise movements to the draggable HUD (use your arrow keys).

### Fixed

- Fixed toggle button text in the draggable HUD.

## [1.2.0] - 2022-11-02

### Added

- Added a keybind to open the note editor
- Added a toggle for the whole mod and one for update checking
- Added translation support

## [1.1.0] - 2022-10-30

### Changed

- Noteable now uses DeftuLib

## [1.0.0] - 2022-10-19

### Added

- First release
