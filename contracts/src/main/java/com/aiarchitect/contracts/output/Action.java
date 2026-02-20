package com.aiarchitect.contracts.output;

/**
 * The three things the system is allowed to do.
 *
 * Notice what is absent: EXECUTE.
 * There is no action that directly mutates external state.
 * This is the Approval Boundary.
 */
public enum Action {
    REQUEST_INFO,     // missing input — ask user
    ROUTE_TO_HUMAN,   // decision requires human approval
    DRAFT_REPLY       // verified response ready to render
}
