## v1.2.0

#### Added

- Added Mo'Bends support. Sitting uses existing Mo'Bends animation for sitting and crawling uses a custom Mo'Bends animation.

#### Fixed

- Fixed camera eye height jumping when Aqua Acrobatics is installed.
- Fixed player size not restoring after crawling when Aqua Acrobatics is installed.

## v1.1.0

#### Added

- Added support for Modern Warfare 2.0, Modern Warfare 3.0 and Modern Warfare Cubed. Bullets fire from the leaned position, hits register against leaning players, and lean with guns only works with their weapons.
- Added the "/mmrevived reload_config" command to apply config changes without a restart.

#### Changed

- The config is now a TOML file, modular_movement_config.toml, in the config/ folder instead of a JSON file in the profile directory. Missing options are filled with defaults, and the version field is removed.
- Leaning no longer swaps the held item to the other hand when Modern Warfare mods are installed, because their guns only render correctly in the right hand.

## v1.0.0

Initial release of the mod. The fork was created from tag `v1.1.1f` of the original mod (see README), so this release includes everything from that version plus two additional very major bug fixes.

#### Changed

- Updated base Forge version to `14.23.5.2864`

#### Fixed

- Fixed armor not rendering on players
- Fixed camera roll being overriden not allowing other mods to change it

