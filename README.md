# Modular Movements Revived

![Minecraft 1.12.2](https://img.shields.io/badge/Minecraft-1.12.2-green)
![Forge](https://img.shields.io/badge/Loader-Forge-orange)
[![Version](https://img.shields.io/github/v/release/duckysmacky/modular-movements-revived-mod?include_prereleases&label=version)](https://github.com/duckysmacky/modular-movements-revived-mod/releases)
[![CurseForge](https://img.shields.io/curseforge/dt/1832990?logo=curseforge&label=CurseForge&color=F16436)](https://www.curseforge.com/minecraft/mc-mods/modular-movements-revived)
[![Modrinth](https://img.shields.io/modrinth/dt/modular-movements-revived?logo=modrinth&label=Modrinth&color=00AF5C)](https://modrinth.com/mod/modular-movements-revived)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENCE.md)

Tactical movement mod for Minecraft 1.12.2 (Forge): sit, slide, crawl and lean.

> **Modular Movements Revived is an unofficial, community-maintained fork of
> [ModularMovements](https://www.curseforge.com/minecraft/mc-mods/modularmovements).**
> It is not affiliated with or endorsed by the original authors. Please do not
> report problems with this fork to them.

## About

Modular Movements Revived is a mod that adds tactical-shooter style movement to the game. It is best used in combination with combat mods and made to work with Modular Warfare.

This mod is a modern fork of the original ModularMovements, which sadly doesn't receive any updates anymore. This fork fixes several exiting bugs, adds new features to the mod and will be actively maintained.

The mod adds the following movement:

- **Sit and slide:** sit down, or slide when you crouch while sprinting
- **Crawl:** go prone and crawl through one-block gaps
- **Lean:** peek around corners left and right (like in Siege)

Everything can be tuned via the `modular_movement_config.toml` file. Operators can apply changes without a restart using `/mmrevived reload_config`.

## Install

You can download the latest version of the mod from the mod's official pages:

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/modular-movements-revived)
- [Modrinth](https://modrinth.com/mod/modular-movements-revived)

The mod needs to be installed on both client and server.

## Compatibility with other mods

This section describes the known incompatible, compatible and mods with functional intergraion

- **Modular Warfare**: first-class intergraion, as the original mod was written to be used together with this mod from the start
- **Vic's Modern Warfare** and **Modern Warfare Cubed**: full intergraion, with proper hitbox adjustments, weapon leaning and correct bullet sources and hits *(since v1.1.0)*
- **Mo'Bends**: full support, custom animations for sitting and crawling *(since v1.2.0)*
- **Aqua Acrobatics**: proper support, correctly applies hitboxes *(since v1.2.0)*

If you are having compatibility issues with some other mod - let me know! You can either leave a comment on mod's page on CurseForge or Modrinth, or *even better* [create an issue on the Github page](https://github.com/duckysmacky/modular-movements-revived-mod/issues) for a faster fix

## Credits and attribution

This project would not exist without the people who built the original mod.
Almost all of the code in this repository was written by them.

| Who | Role in the original ModularMovements |
|-----|----------------------------------------|
| **Hueihuea** | Original author. Credited on the CurseForge page with about 90% of the code. Named as author in the original README. |
| **Protoxy22** | CurseForge project owner and maintainer of the original GitHub repository. |
| **SIZ_Stan** | Contributor. |

Original project links:

- Source: <https://github.com/ModularMods/ModularMovements>
- CurseForge: <https://www.curseforge.com/minecraft/mc-mods/modularmovements>

This fork is based on the version 1.1.1f of the original mod. It does **not** include any
code from later releases (such as 1.2.0) whose source has not been published.

