# Tech Stack — StasisLimiter

**Date:** 2026-07-22
**Status:** Bootstrap
**Owner:** BadgersMC

## 1. What this project is

A Paper plugin for Minecraft 1.21+ that limits ender pearl stasis chamber teleportation. If a player is more than 500 blocks from their thrown ender pearl when it lands (or is triggered), the teleport is cancelled and the pearl despawns. Deployed as a single plugin JAR on Paper servers.

## 2. Runtimes & languages

| Layer | Language / Tool | Min version | Reason |
|---|---|---|---|
| Plugin runtime | Paper API | 1.21.4 | Target server platform |
| Language | Java | 21 | Paper 1.21+ requires JDK 21 |
| Build tool | Gradle (Kotlin DSL) | 8.x | Shadow plugin, run-paper for integration testing |
| Test framework | JUnit 5 + MockBukkit | 5.10 / 4.0 | Unit test Bukkit plugins without a running server |
| Architecture tests | Konsist | 0.17+ | SPEAR layer discipline enforcement |
| CI runner | GitHub Actions | — | Standard for BadgersMC plugins |

Detected by `/spear:init` from `build.gradle.kts` (Gradle Kotlin DSL).

## 3. Runtime dependencies

| Package | Version | Why |
|---|---|---|
| io.papermc.paper:paper-api | 1.21.4-R0.1-SNAPSHOT | Bukkit/Paper API for event listeners and entity management |
| com.gradleup.shadow | 8.3.6 | Fat JAR packaging |
| xyz.jpenilla:run-paper | 2.3.1 | Local Paper server for manual testing |

## 4. Pinned external schemas

| Schema | Source of truth | Snapshot location |
|---|---|---|
| PlayerTeleportEvent (Paper API) | Paper Javadoc / source | `docs/refs/player-teleport-event.md` |

## 5. AI / agent rules

1. **Verify, don't guess.** Before writing code, confirm library APIs via context7 MCP, library source on disk, official docs via WebFetch, or project codebase in that order.
2. **Use context7 MCP** for up-to-date library docs.
3. **Briefing contract.** Any subagent dispatch carries: file paths, pre-verified signatures, the failing test (for TDD tasks), acceptance criteria, forbidden actions, and the task's Evidence block.
4. **Task sizing.** If a worker briefing exceeds ~1500 tokens, `/spear:spec` decomposes further.

## 6. Versioning

Semantic versioning. Start at `1.0.0`. Bump major on breaking config or behaviour change.

## 7. CI

GitHub Actions — single workflow at `.github/workflows/build.yml`.

1. Build / compile
2. Unit tests
3. Architecture tests (Konsist)
4. Shadow JAR assembly

## 8. Out of stack

- No external database or persistence — plugin is stateless
- No command or GUI framework — pure event listener
- No Kotlin — Java-only for this example plugin
