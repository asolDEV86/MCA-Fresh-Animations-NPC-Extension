# Project Rules

- Output JAR naming: `mca-fa-ne-<mod_version>-<loader>-<minecraft_version>.jar` (`archives_base_name=mca-fa-ne`).
- Do **not** change `mod_version` unless the user explicitly asks to change or bump the version. When asked, increment the last (patch) number of `mod_version` in `gradle.properties` (e.g., `0.1.1` -> `0.1.2`).
