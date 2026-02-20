package com.aiarchitect.contracts.output;

/**
 * What is true in system terms — not in model opinion.
 *
 * Maps to known states that verification can check.
 */
public enum DecisionState {
    REQUEST_INFO,              // insufficient input to decide
    ELIGIBLE_PENDING_REVIEW,   // evidence supports eligibility, needs human
    INELIGIBLE,                // evidence does not support eligibility
    FEATURE_DISABLED           // kill switch active
}
