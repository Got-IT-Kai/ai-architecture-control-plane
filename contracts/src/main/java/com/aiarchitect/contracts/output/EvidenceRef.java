package com.aiarchitect.contracts.output;

/**
 * A reference to evidence that supports a specific claim.
 *
 * Not decoration. Audit artifact.
 */
public record EvidenceRef(
    String docId,        // e.g. "policy/refunds.md"
    String docVersion,   // e.g. "refunds@2026-01-15"
    String span          // e.g. "L120-L154"
) {}
