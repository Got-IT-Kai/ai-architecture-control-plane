package com.aiarchitect.contracts.input;

/**
 * Authority level of a retrieval source.
 *
 * Allowlist-first: only sources with a declared authority
 * are permitted to enter the system.
 */
public enum AllowedSource {
    CANONICAL,       // versioned, approved policy corpus
    SYSTEM_OF_RECORD // billing, account state — live system data
}
