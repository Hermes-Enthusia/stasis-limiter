# Tasks — StasisLimiter

**Date:** 2026-07-22
**Status:** Bootstrap

Tags: `TDD` (failing test before code), `DOC` (markdown / template authoring), `INFRA` (manifests, CI, repo plumbing).
State legend: `[ ]` not started, `[~]` in progress, `[x]` done, `[!]` blocked.

Each task carries `References:` (REQ-IDs + spec sections consulted) and `Evidence:` (sources consulted as work proceeds).

Tasks are ordered to honour state-machine and architectural dependencies.

---

## Milestone M1 — Core distance-limiting plugin

### INFRA tasks

- [x] **INFRA-01** — Add test dependencies (MockBukkit, Konsist) to build.gradle.kts
  References: tech-stack.md §2
  Tag: INFRA
  Description: Add JUnit 5, MockBukkit, and Konsist test dependencies to `build.gradle.kts`. Ensure `./gradlew test` runs.
  Evidence: `enthusia-market/build.gradle.kts:120 (MockBukkit 4.107.0), enthusia-market/build.gradle.kts:125 (Konsist 0.17.3), pieccloak/build.gradle.kts:19 (JUnit Jupiter 5.10.2)`

### TDD tasks

- [ ] **TDD-01** — PearlDistancePolicy: within-range returns true, beyond-range returns false
  References: REQ-001, REQ-003
  Tag: TDD
  Description: Write a failing test in `src/test/java/.../domain/PearlDistancePolicyTest.java` asserting `isWithinRange(500)` returns true and `isWithinRange(501)` returns false. Run it, confirm red.
  Evidence: ` `

- [ ] **TDD-02** — Implement PearlDistancePolicy to pass TDD-01
  References: REQ-001, REQ-003
  Tag: TDD
  Description: Implement `PearlDistancePolicy.java` in `domain/` to flip TDD-01 to green. Single method `boolean isWithinRange(double distance)` with 500-block threshold.
  Evidence: ` `

- [ ] **TDD-03** — TeleportGuard.evaluate returns BLOCK when out of range
  References: REQ-001, REQ-002
  Tag: TDD
  Description: Write a failing test in `src/test/java/.../application/TeleportGuardTest.java` asserting that when the policy says out-of-range, `evaluate()` returns `BLOCK`. Mock the policy.
  Evidence: ` `

- [ ] **TDD-04** — Implement TeleportGuard to pass TDD-03
  References: REQ-001, REQ-002, REQ-003
  Tag: TDD
  Description: Implement `TeleportGuard.java` in `application/` to flip TDD-03 to green. `TeleportResult evaluate(Location player, Location pearl)` delegates distance calc and policy check.
  Evidence: ` `

- [ ] **TDD-05** — PearlTeleportListener cancels event when out of range
  References: REQ-001, REQ-002
  Tag: TDD
  Description: Write a failing test in `src/test/java/.../infrastructure/PearlTeleportListenerTest.java` using MockBukkit. Assert that a `PlayerTeleportEvent(cause=ENDER_PEARL)` with pearl >500 blocks away is cancelled and the pearl entity is removed.
  Evidence: ` `

- [ ] **TDD-06** — Implement PearlTeleportListener to pass TDD-05
  References: REQ-001, REQ-002, REQ-003
  Tag: TDD
  Description: Implement `PearlTeleportListener.java` in `infrastructure/` to flip TDD-05 to green. Register in `StasisLimiterPlugin.onEnable()`.
  Evidence: ` `

---

## Task authoring rules

1. Every task has exactly ONE tag (`TDD`, `DOC`, or `INFRA`).
2. `References:` cites at least one REQ-ID from `requirements.md`.
3. `Evidence:` starts empty. It must be filled before any skill past `spec-done` will run.
4. Task size ceiling: ~1500 tokens of full briefing. If larger, split.
5. A task MUST be achievable by a single SPEAR cycle.
6. Mark state as work proceeds: `[~]` when entering `spec`; `[x]` only when `/spear:refine` has cleared state to `idle`.
