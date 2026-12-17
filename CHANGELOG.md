# Changelog

## 1.8-lakuna.1

- Ported QuestJobs 1.8 to Paper 1.21.1 (Java 21, api-version 1.21).
- 1.10 NMS packets replaced with Bukkit API (action bar via spigot chat, sendTitle, spawnParticle). Vault/Citizens are provided-scope soft-depends; Slimefun reward lookup is reflective so absence is safe. The Swing quest-editor GUI (external tool, openpojo) is excluded from the jar build; sources remain in the repo. Sign checks use Tag.SIGNS and the FRONT sign side. Bundled libs/ (old spigot/craftbukkit sources) and bin/ are not used by the build.
- License text bundled into the jar.
- Fix: quest log inventory size clamped to 9..54 (empty quest log crashed /quest).
