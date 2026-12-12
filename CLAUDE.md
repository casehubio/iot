# CLAUDE.md

**Name:** casehub-iot

## CaseHub Platform Context

This repo is one of 31 in the CaseHub platform — a multi-repo Quarkus/Java
infrastructure stack for accountable multi-agent AI systems. You are working
in ONE repo. Other repos own adjacent capabilities. Before designing anything,
check what already exists and where boundaries are.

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

## Repository Role

Foundation IoT device abstraction layer. Typed device class hierarchy, provider SPIs,
and platform implementations for Home Assistant and OpenHAB. Consumed by application-tier
repos (casehub-life, future property management, elder care).

---

## Work Tracking

**Issue tracking:** enabled
**GitHub repo:** casehubio/iot

---

## Routing

| Artifact   | Destination | Notes |
|------------|-------------|-------|
| adr        | project     | `docs/adr/` |
| specs      | project     | `docs/specs/` |
| blog       | project     | `docs/blog/` — promoted at work end |
| plans      | workspace   | stay permanently |
| snapshots  | workspace   | stay permanently |
| handover   | workspace   | |

---

## Build & Test

```bash
mvn --batch-mode install                       # build all modules
mvn --batch-mode deploy -DskipTests            # CI only
cd webapp/src/main/webapp && yarn test          # frontend tests
```

**GitHub Packages:** `server-id: github` at `https://maven.pkg.github.com/casehubio/*`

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

Two servers available: `mcp__intellij__*` and `mcp__intellij-index__*`. Prefer
IntelliJ over Bash for all code navigation. Check availability at session start.

---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
