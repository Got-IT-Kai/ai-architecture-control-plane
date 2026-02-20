# Book-to-Module Mapping

| Chapter | Concept | Module | Key File | What It Proves |
|---|---|---|---|---|
| Ch.11 | Input Contract | contracts/input/ | InputEnvelope.java | Identity is fixed before processing |
| Ch.12 | Output Contract | contracts/output/ | OutputIR.java | Decisions are structures, not paragraphs |
| Ch.13 | Metric Contract | golden-set/ | GoldenSetTest.java | Pain is encoded as regression tests |
| Ch.14 | Constraint Contract | contracts/constraint/ | BudgetConfig.java | Budget cannot cut safety |
| Ch.16 | Text ≠ Product | message/ | MessageCatalog.java | Users see templates, not raw LLM output |
| Ch.17 | Automation Danger | contracts/output/ | Action.java | EXECUTE does not exist in the enum |
| Ch.22 | Feature Contract | config/ | feature-contract.yaml | One page governs everything |
| Ch.25 | Externalize Memory | contracts/input/ | RetrievalResult.java | RAG is authorization, not search |
| Ch.26 | Workflow | workflow/ | RefundAdvisorWorkflow.java | Single call → 6 verifiable stages |
| Ch.27 | Operations | ops/ | KillSwitch.java | Stop is a product feature |

## Related

- *The AI Orchestrator* — Earlier work on system design foundations for AI-integrated systems.
- *AI Architecture: Contracts, Gates, and Control Planes* — Conceptual background for the contract model implemented here.
