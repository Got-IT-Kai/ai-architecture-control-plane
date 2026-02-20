package com.aiarchitect.contracts.input;

import java.util.List;

/**
 * The complete evidence supply chain for one request.
 *
 * One request, one envelope.
 * If you cannot produce this envelope, you cannot honestly say
 * what entered the system.
 */
public record InputEnvelope(
    String requestId,       // unique per request — traceability
    String tenantId,        // multi-tenant isolation
    String userId,          // who is asking
    String channel,         // web_chat, api, mobile — rendering context
    String purchaseId,      // domain-specific required field (nullable)
    String userMessage,     // the user's raw text
    List<RetrievalResult> retrievalResults  // evidence supply chain
) {}
