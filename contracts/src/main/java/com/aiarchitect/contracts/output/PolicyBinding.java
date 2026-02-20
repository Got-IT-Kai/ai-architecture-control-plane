package com.aiarchitect.contracts.output;

/**
 * Which policy version this decision relies on.
 *
 * Without binding, claims float free of authority.
 */
public record PolicyBinding(
    String policyId,       // e.g. "policy.refunds"
    String policyVersion   // e.g. "refunds@2026-01-15"
) {}
