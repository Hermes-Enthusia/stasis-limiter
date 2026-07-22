# Requirements — StasisLimiter

**Date:** 2026-07-22
**Status:** Bootstrap
**EARS subset enforced:** Ubiquitous, Event-driven, State-driven, Unwanted. Optional Feature pattern (`WHERE …`) accepted without validation.

Each requirement carries a stable ID. Tasks reference requirements by ID. New requirements append at the next free integer ID (three-digit padded); IDs are never re-used or renumbered.

---

## Product (what the system is for)

### REQ-001 — Cancel teleport beyond 500 blocks
**Event-driven.** WHEN a player is about to be teleported by an ender pearl THE SYSTEM SHALL cancel the teleport if the distance between the player and the ender pearl exceeds 500 blocks.

### REQ-002 — Despawn out-of-range pearl
**Event-driven.** WHEN a pearl teleport is cancelled because the player is out of range THE SYSTEM SHALL despawn the ender pearl entity.

### REQ-003 — Allow teleport within 500 blocks
**Event-driven.** WHEN a player is about to be teleported by an ender pearl AND the distance is 500 blocks or less THE SYSTEM SHALL allow the teleport to proceed normally.

---

## Interfaces & contracts

This plugin has no external API surface. It operates purely through Paper's built-in event system (`PlayerTeleportEvent` with cause `ENDER_PEARL`).

---

## Non-functional

### REQ-004 — Zero-config operation
**Ubiquitous.** THE SYSTEM SHALL operate with a hardcoded 500-block limit requiring no configuration file.

### REQ-005 — Minimal performance impact
**Ubiquitous.** THE SYSTEM SHALL perform distance checks in constant time O(1) with no per-tick scanning or scheduled tasks.

---

## Acceptance

### REQ-100 — Pearl within range teleports normally
**Event-driven.** WHEN a player throws an ender pearl AND is within 500 blocks of the pearl when it triggers THE SYSTEM SHALL teleport the player normally.

### REQ-101 — Pearl beyond range is blocked and despawned
**Event-driven.** WHEN a player throws an ender pearl AND is more than 500 blocks from the pearl when it triggers THE SYSTEM SHALL cancel the teleport and despawn the pearl.

---

## Authoring rules

1. Every REQ has a single ID, a heading, and exactly one EARS-formatted sentence under a **pattern label** (Ubiquitous / Event-driven / State-driven / Unwanted / Optional).
2. Use `/spear:spec` to add or revise REQ entries.
3. Never reuse an ID. When a requirement is obsolete, strike it through and note the deprecation date; do not renumber.
