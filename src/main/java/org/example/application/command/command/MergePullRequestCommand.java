package org.example.application.command.command;

public record MergePullRequestCommand(
    String pull_request_id
) {}
