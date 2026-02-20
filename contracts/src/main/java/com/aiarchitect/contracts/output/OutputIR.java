package com.aiarchitect.contracts.output;

import java.util.List;

/**
 * The decision artifact. Not text. Not prose. A structure.
 *
 * Text is not an interface. Text is a rendering.
 * OutputIR is where responsibility lives before language
 * touches the user.
 */
public record OutputIR(
    String requestId,                // traces back to InputEnvelope
    DecisionState decisionState,     // what is true in system terms
    Action action,                   // what happens next
    PolicyBinding policyBinding,     // which policy version (nullable)
    List<EvidenceRef> evidenceRefs,  // proof for claims
    List<String> claimsAllowed,      // what the message may say
    List<String> claimsForbidden,    // what the message must never say
    String userMessageKey            // key into MessageCatalog
) {}
