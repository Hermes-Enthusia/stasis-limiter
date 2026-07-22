# Implementation — StasisLimiter

**Date:** 2026-07-22
**Status:** Bootstrap
**Owner:** BadgersMC

## 1. Repo layout (canonical)

```
stasis-limiter/
├── src/main/java/com/example/stasislimiter/
│   ├── domain/             # rules of the game — zero framework imports
│   ├── application/        # use cases — imports domain only
│   └── infrastructure/     # adapters — imports anything
├── src/test/java/com/example/stasislimiter/
│   └── ...                 # JUnit 5 + MockBukkit tests
├── src/test/kotlin/com/example/stasislimiter/
│   └── architecture/       # Konsist layer rule tests
├── docs/
│   ├── tech-stack.md
│   ├── requirements.md
│   ├── implementation.md
│   └── tasks.md
└── build.gradle.kts
```

## 2. Layer Dependency Rules

The three-layer discipline SPEAR enforces.

| Layer | Concrete files | May depend on |
|---|---|---|
| `domain/` (rules-of-the-game) | `src/main/java/.../domain/**` | nothing outside `domain/` + language stdlib |
| `application/` (use cases / workflow) | `src/main/java/.../application/**` | `domain/` only |
| `infrastructure/` (adapters, frameworks, I/O) | `src/main/java/.../infrastructure/**` | anything |

Violations are reported as `file:line:symbol`. Suggested fixes: move the offending type, introduce a port interface in `domain/`, or relocate framework wiring to `infrastructure/`.

## Forbidden Domain Annotations

Framework annotations that must NOT appear on any type under `domain/**`.

```yaml
# Default denylist (always active on JVM projects):
#   org.springframework.*
#   jakarta.persistence.*
#   javax.persistence.*
#   com.fasterxml.jackson.*
#   io.micronaut.*
#   lombok.*
#
# Add project-specific patterns here. Glob-style; checked as prefix match.
forbidden: []
```

## 3. Component design

### 3.1 PearlDistancePolicy (domain)

Pure domain logic: decides whether a teleport is allowed based on distance.

- Layer: domain
- Ports / interfaces: `PearlDistancePolicy` — single method `boolean isWithinRange(double distance)` returning `true` when distance ≤ 500
- Adapters: none (pure logic, no I/O)
- Evidence sources consulted: user requirements

### 3.2 TeleportGuard (application)

Orchestrates the teleport decision: checks the distance policy, cancels or allows.

- Layer: application
- Ports / interfaces: `TeleportGuard` — `TeleportResult evaluate(Location player, Location pearl)` returning `ALLOW` or `BLOCK`
- Adapters: none (imports domain only, called by infrastructure)
- Evidence sources consulted: REQ-001, REQ-002, REQ-003

### 3.3 PearlTeleportListener (infrastructure)

Bukkit event listener. Intercepts `PlayerTeleportEvent` with cause `ENDER_PEARL`, delegates to `TeleportGuard`, cancels event and removes pearl entity when blocked.

- Layer: infrastructure
- Ports / interfaces: none exposed — hooks into Bukkit event bus
- Adapters: `PearlTeleportListener` implements `org.bukkit.event.Listener`
- Evidence sources consulted: Paper API `PlayerTeleportEvent`, `EnderPearl`

## 4. Data flows

### 4.1 Ender pearl teleport (normal path)

1. Player throws ender pearl → pearl entity spawns in world
2. Pearl lands or is triggered by bubble column → Bukkit fires `PlayerTeleportEvent(cause=ENDER_PEARL)`
3. `PearlTeleportListener` receives event → calls `TeleportGuard.evaluate(playerLoc, pearlLoc)`
4. `TeleportGuard` calls `PearlDistancePolicy.isWithinRange(distance)`
5. Distance ≤ 500: returns `ALLOW` → listener does nothing, teleport proceeds
6. Distance > 500: returns `BLOCK` → listener cancels event, removes pearl entity, logs info

## 5. Briefing contract for subagent dispatch

Every worker dispatch carries:
- Exact file paths to create / modify
- Pre-verified signatures (from context7, Paper API source, or project codebase)
- The failing test (path + test name) for TDD tasks
- Acceptance criteria — which test goes green; which files MUST NOT change
- Forbidden actions — scope fences
- The task's `Evidence:` block verbatim

Tasks whose full briefing exceeds ~1500 tokens are decomposed further.

## 6. Versioning

Semantic versioning. Start at `1.0.0`. Bump major on breaking config or behaviour change.

## 7. Out of scope (this doc)

- Per-component code-level docs — owned by each component's own KDoc/Javadoc
- CI configuration — owned by `tech-stack.md` §CI and the workflow file itself
