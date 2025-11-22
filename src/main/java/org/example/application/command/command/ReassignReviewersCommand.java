package org.example.application.command.command;

public record ReassignReviewersCommand(
    String pull_request_id,
    String old_reviewer_id
) {}
