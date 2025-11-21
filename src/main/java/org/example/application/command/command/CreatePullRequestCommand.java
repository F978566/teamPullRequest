package org.example.application.command.command;

public record CreatePullRequestCommand(
    String pull_request_id,
    String pull_request_name,
    String author_id
) {}
