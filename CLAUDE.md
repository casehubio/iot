<!-- GENERATED FILE — do not edit directly.
     Edit claude-md.yaml in this repo + platform.yaml in parent,
     then run: python3 ../parent/docs/claude-md/generate.py
     Source: docs/claude-md/template.md + platform.yaml + claude-md.yaml -->

# CLAUDE.md

**Name:** casehub-iot

## CaseHub Platform Context

**This repo:** Device abstraction, Matter-aligned, HA/OpenHAB providers

**CaseHub** is a 31-repo Quarkus/Java platform for accountable multi-agent AI systems.
Four tiers:
- **Foundation:** platform, ledger, work, qhorus, eidos, neocortex, connectors, worker, ras, desiredstate, iot, pages, mosaic
- **Orchestration:** engine
- **Integration:** agency, claudony, workers, openclaw, ops, chat-app, casehub-langchain4j
- **Applications:** aml, clinical, devtown, life, drafthouse, quarkmind, soc, fsitrading, scaffold

This repo sits in the **foundation** tier.

**Pre-release discipline:**
- Best design is paramount — APIs can change across repos. No backward compatibility constraints.
- Right work in the right repo. Check platform docs first: does this already exist? Is this the right owner?
- Check decisions against the platform for coherence. Don't reinvent what another repo provides.

**Documentation — read via parent, write locally:**

Read all docs — including this repo's — through parent:
- `../parent/docs/INDEX.md` — start here, links to every repo and topic
- `../parent/docs/brief/PLATFORM-BRIEF.md` — full capability catalog
- `../parent/docs/repos/<name>/` — any repo's guides via submodule
- GitHub fallback: `https://raw.githubusercontent.com/casehubio/parent/main/docs/`

Parent aggregates all 31 repos as submodules under `docs/repos/<name>/`.
That includes this repo — don't follow links back into your own repo
through parent; you're already here.

Parent is READ-ONLY. Never commit or write to parent.

Write guide updates to this repo's local copies:
- `docs/guides/consumer-guide.md`
- `docs/guides/contributor-guide.md`

CI syncs local guides into parent's copies automatically.

---

## Project Type

**Type:** java
**Stack:** Java 21 (on Java 26 JVM), Quarkus 3.39.3

---

## Work Tracking

**Issue tracking:** enabled
**Repository:** casehubio/iot

All commits reference an issue — `Refs #N` or `Closes #N`. Before implementation,
check for an active issue. If none, run issue-workflow Phase 1 first.

---

## Routing

| Artifact | Destination | Notes |
|----------|-------------|-------|
| adr | project | `docs/adr/` |
| specs | project | `docs/specs/` |
| blog | project | `docs/blog/` — promoted at work end |
| plans | workspace | stay permanently |
| snapshots | workspace | stay permanently |
| handover | workspace |  |

---

## Documentation Index

| Topic | Document | Section |
|-------|----------|---------|
| DeviceProvider SPI & provider architecture | `docs/guides/contributor-guide.md` | §Provider Architecture |
| Bridge architecture (local + cloud) | `docs/guides/contributor-guide.md` | §Bridge Architecture |
| Webapp architecture (REST, ganglia, CBR, triage) | `docs/guides/contributor-guide.md` | §Webapp Architecture |
| Desired state architecture | `docs/guides/contributor-guide.md` | §Desired State Architecture |
| Testing infrastructure (mocks, fixtures) | `docs/guides/contributor-guide.md` | §Testing Infrastructure |
| Device class hierarchy & types | `docs/guides/consumer-guide.md` | §Device Class Hierarchy |
| DeviceRegistry SPI | `docs/guides/consumer-guide.md` | §DeviceRegistry SPI |
| Scenario orchestration (playbook steps) | `docs/guides/consumer-guide.md` | §Scenario Orchestration |
| MCP tools & KPI endpoints | `docs/guides/consumer-guide.md` | §MCP Tools |
| Configuration (tenancy, HA, OpenHAB) | `docs/guides/consumer-guide.md` | §Configuration |

---

## Build & Test

```bash
mvn --batch-mode install                       # build all modules
mvn --batch-mode deploy -DskipTests            # CI only
```

**GitHub Packages:** `server-id: github` at `https://maven.pkg.github.com/casehubio/*`

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`. Bump together across all repos.

---

## Frontend Dependencies

Consumes casehub-pages and casehub-mosaic via Maven SNAPSHOT artifacts (WebJar pattern).
Do not use npm `file:` references for cross-repo dependencies — they break in CI.


---

## Key Rules

- All SPIs are **blocking** — designed for virtual threads per ADR-0005. No `Uni<>` return types.
- `casehub-iot-api` is a **public API surface** — semver discipline.
- Device class vocabulary aligned with the Matter Device Type Library.
- `iot-testing` is **test scope only** — never compile or runtime for downstream consumers.
- Provider activation: `@LookupIfProperty` — disabled providers invisible to `Instance<DeviceProvider>`.
- All provider config properties must be `Optional<String>` to prevent SmallRye startup validation failure.


---

## IntelliJ MCP Tools

Two servers available: `mcp__intellij__*` and `mcp__intellij-index__*`. Prefer IntelliJ over Bash for all code navigation. Check availability at session start.


---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
