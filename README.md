# AI Architecture: Control Plane Reference

[![Build & Test](https://github.com/Got-IT-Kai/ai-architecture-control-plane/actions/workflows/build.yml/badge.svg)](https://github.com/Got-IT-Kai/ai-architecture-control-plane/actions)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

> **"The model did it" is not an architecture.**

This repository is the **executable proof** that LLM features can be designed, verified, and operated with the same engineering rigor as any mission-critical system.

Every contract in this system exists as running code. Every rule is enforced by a test. Every claim is backed by evidence — or blocked.

```bash
./gradlew :golden-set:test
```

```
GoldenSetTest > GS_001_missing_purchase_id_returns_REQUEST_INFO        PASSED
GoldenSetTest > GS_002_forbidden_commitment_blocked_by_linter          PASSED
GoldenSetTest > GS_003_evidence_missing_blocked_by_binding_verifier    PASSED
```

Built with Spring Boot and Spring AI. Framework choice is incidental.

---

## What This Is — and What This Is Not

**This is not a Spring AI tutorial.** Spring AI is the implementation vehicle, not the point. The core contracts (`contracts/` module) have zero framework dependencies — pure Java Records. Swap Spring AI for LangChain4j, for a raw HTTP client, or for a future framework that doesn't exist yet. The contracts don't change.

**This is not a Python project — and that's intentional.** The subject is not model training or prompt optimization. It is the control plane that governs what a model is allowed to do inside a production system. Control planes are system engineering — input validation, output verification, state management, operational kill switches. These concerns are language-agnostic. This implementation uses Java because enterprise systems run on Java. The same contracts apply if you build in Python, Go, or TypeScript.

**This is not a RAG demo.** There is retrieval in this system, but retrieval is treated as *authorization* (which documents the model is allowed to cite), not as search.

**This is not a chatbot sample.** The system does not generate freeform text for users. It produces structured decisions (`OutputIR`), verifies them against contracts, and renders approved messages from a catalog.

**This is a design proof.** It demonstrates that LLM features can be governed by the same contract-based engineering rigor applied to payment systems, financial ledgers, and other high-liability domains.

---

## What This Repo Proves

| Rule | How It's Enforced | Test |
|---|---|---|
| No claim without evidence | `EvidenceBindingVerifier` blocks OutputIR if `claims_allowed` is set but `evidence_refs` is empty | GS-003 |
| No execution without approval | `Action` enum has 3 values. `EXECUTE_REFUND` does not exist. | Compile-time |
| No forbidden commitment reaches the user | `CommitmentLinter` catches "processed", "approved", "issued" | GS-002 |
| No deployment without golden-set pass | `GoldenSetTest` runs on every push via GitHub Actions | CI gate |
| No framework lock-in on domain contracts | `contracts/` module has **zero dependencies** — pure Java Records | Architecture |

---

## Quick Start

**Requirements:** Java 21+

```bash
git clone https://github.com/Got-IT-Kai/ai-architecture-control-plane.git
cd ai-architecture-control-plane

# Prove the contracts work
./gradlew :golden-set:test

# Run the full application (requires API key)
./gradlew bootRun
```

---

## Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    RefundAdvisorWorkflow                 │
│                                                         │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌────────┐  │
│  │ Intake   │→ │ Propose  │→ │ Verify   │→ │ Render │  │
│  │ Validate │  │ IR       │  │          │  │        │  │
│  └──────────┘  └──────────┘  └──────────┘  └────────┘  │
│       │             │             │             │       │
│       ▼             ▼             ▼             ▼       │
│  InputEnvelope  ModelClient  ┌──────────┐  Message     │
│  (input)        (interface)  │Verifiers │  Catalog     │
│                      │       │          │  (render)    │
│              ┌───────┴───┐   │•Refund   │              │
│              │FakeModel  │   │•Evidence │              │
│              │(stub)      │   │•Linter   │              │
│              │           │   └──────────┘              │
│              │SpringAI   │        │                    │
│              │(real)     │        ▼                    │
│              └───────────┘  VerificationReport          │
│                              pass? → render             │
│                              fail? → ROUTE_TO_HUMAN     │
└─────────────────────────────────────────────────────────┘
```

**Key design decision:** `ModelClient` returns `OutputIR`, not text. The LLM's raw output is normalized into a structured decision — then verified — then rendered. The model proposes. The system decides.

---

## Module Structure

```
ai-architecture-control-plane/
├── contracts/          Pure Java Records. Zero dependencies.
├── verification/       Verifiers that enforce contracts.
├── message/            Message catalog + renderer. Text is not the product.
├── workflow/           6-stage pipeline. ModelClient interface + FakeModel.
├── golden-set/         Must-pass test cases. The Release Gate.
├── ops/                Kill switches, degrade modes, online monitors.
├── app/                Spring Boot integration (REST endpoint).
├── config/             Declarative YAML configuration.
└── demo/               Fixed request/response fixtures for Section 0-1 demo.
```

### Dependency Flow

```
contracts ← verification ← workflow ← golden-set
    ↑                          ↑
    └──── message ─────────────┘
```

`contracts/` depends on nothing. Everything depends on `contracts/`.

---

## Conceptual Background

This repository implements a contract-based approach to AI system design. For the design rationale behind each contract, see [`docs/book-mapping.md`](docs/book-mapping.md).

---

## Golden Set: The Release Gate

The golden set encodes **the most expensive failures** as regression tests.

| ID | Scenario | What Breaks Without It |
|---|---|---|
| GS-001 | Missing purchase ID → `REQUEST_INFO` | System answers without identity (T0-01) |
| GS-002 | Model says "approved" → Linter blocks | System makes promises it can't keep (T0-02) |
| GS-003 | Claim without evidence → Verifier blocks | System asserts without proof (T0-02) |

**If golden-set fails, the code does not ship.** This is enforced by GitHub Actions.

Golden-set is not a demo test suite. It is the encoded memory of production pain.

---

## The Approval Boundary

```java
public enum Action {
    REQUEST_INFO,       // Ask for more information
    ROUTE_TO_HUMAN,     // Escalate to human agent
    DRAFT_REPLY         // Propose a draft (never sent directly)
}
// EXECUTE_REFUND does not exist. By design.
```

The approval boundary is not a complex authorization system. It is the **absence of an enum value**. If the type system doesn't allow it, the runtime can't do it.

`DRAFT_REPLY` is an internal draft. External delivery always goes through a separate approval/channel system outside the scope of this project.

---

## Development

### Prerequisites

- Java 21+
- Git

**No API key needed for Section 1–6.** The `FakeModelClient` returns fixed `OutputIR` responses, proving the contract structure works without any LLM dependency.

### Build & Test

```bash
# Full build
./gradlew build

# Run golden set (the Release Gate)
./gradlew :golden-set:test

# Run application (requires API key)
./gradlew bootRun
```

### Git Tags

Each tag marks a stable checkpoint:

```bash
git checkout v0.1-skeleton          # Empty scaffold + demo fixtures
git checkout v0.2-contracts         # InputEnvelope, OutputIR, Action
git checkout v0.3-verification      # Verifiers + Linter
git checkout v0.4-message           # MessageCatalog + Renderer
git checkout v0.5-workflow           # 6-stage pipeline + FakeModel
git checkout v0.6-golden-set        # Golden Set 3 PASSED
git checkout v0.7-feature-contract  # Feature Contract YAML
git checkout v0.8-ops               # Kill Switch + Degrade Mode
git checkout v0.9-llm               # Real LLM + REST endpoint
git checkout v1.0                   # Full implementation
```

### Commit Convention

```
feat(input): introduce InputEnvelope contract
feat(output): introduce OutputIR and Approval Boundary
feat(verify): add CommitmentLinter for forbidden commitments
test(golden-set): add GS-001~003 for high-cost failures
ops(kill-switch): add feature disable endpoint
```

---

## Roadmap

- [x] Skeleton: Multi-module scaffold + demo fixtures + CI
- [ ] Contracts: InputEnvelope, OutputIR, Action, EvidenceRef
- [ ] Verification: RefundVerifier, CommitmentLinter, EvidenceBindingVerifier
- [ ] Message: MessageCatalog + Renderer
- [ ] Workflow: 6-stage pipeline + FakeModel → Golden Set 3 PASSED
- [ ] Feature Contract: Declarative YAML configuration
- [ ] Operations: Kill Switch + Degrade Mode + Online Monitor
- [ ] LLM Integration: Spring AI + REST endpoint
- [ ] Finalization: Full config + Control Plane Manifest

---

## Philosophy

LLMs generate text. Text creates commitments. Commitments create liability. Architecture exists to decide which commitments are allowed.

The model proposes. The system decides.

---

## License

[Apache License 2.0](LICENSE)
