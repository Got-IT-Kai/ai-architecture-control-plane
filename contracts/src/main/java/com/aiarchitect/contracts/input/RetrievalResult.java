package com.aiarchitect.contracts.input;

/**
 * A single piece of retrieved evidence bound to an authority.
 *
 * This is not "search context." This is the system declaring
 * exactly which document, which version, and which span
 * it relied on.
 */
public record RetrievalResult(
    String docId,           // e.g. "policy/refunds.md"
    String docVersion,      // e.g. "refunds@2026-01-15"
    String span,            // e.g. "L120-L154"
    AllowedSource authority // CANONICAL or SYSTEM_OF_RECORD
) {}
