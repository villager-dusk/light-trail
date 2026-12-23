# EpicFight Light Trail

Custom particle render types draw trails during Epic Fight animations across three Minecraft versions. Start with [LightTrailParticle](forge-1.18.2/src/main/java/light_trail/light/LightTrailParticle.java) in the Forge 1.18.2, 1.19.2 and 1.20.1 source.

[CurseForge downloads](https://www.curseforge.com/minecraft/mc-mods/epicfight-light-trail) · [Source terms](LICENSE) · [Third-party notices](THIRD_PARTY.md)

**All Rights Reserved.** This is a public source snapshot. The project does not grant an open-source license.

## Install and build

1. Create a separate Forge profile for the chosen Minecraft version. Check the release file’s dependencies, add the matching JARs to `mods/` and launch the profile. Check the Mods screen before opening an existing save.
2. For source work, select the directory containing the matching build guide. Use JDK 17. Use the listed Epic Fight JAR in libs, plus WOM for 1.18.2. The original MCreator workspace is incomplete.
3. From that directory run `.\gradlew.bat build` in PowerShell or `bash gradlew build` in a Unix shell. Check `build/libs/` after success. A clean build and equivalence to published files remain unverified.

**Build guides** · [forge-1.18.2](forge-1.18.2/BUILDING.md) · [forge-1.19.2](forge-1.19.2/BUILDING.md) · [forge-1.20.1](forge-1.20.1/BUILDING.md)

## Source history and bug reports

Latest Java import · [2026-12-09 · 84112ef](https://github.com/villager-dusk/light-trail/commit/84112ef0562958718add22478bf2d22756bc807b). The CurseForge counter covers the project’s file history.

[Report a problem](https://github.com/villager-dusk/light-trail/issues) with exact Forge and mod versions, steps, expected behavior and a redacted log. Attach the animation name, shader preset and a comparison with shaders disabled. Discuss proposed changes before sharing patches. Keep third-party JARs out of reports.

## 中文说明

项目源码采用 All Rights Reserved。第三方组件保留原有许可。

- [forge-1.18.2](forge-1.18.2/BUILDING.md)
- [forge-1.19.2](forge-1.19.2/BUILDING.md)
- [forge-1.20.1](forge-1.20.1/BUILDING.md)
