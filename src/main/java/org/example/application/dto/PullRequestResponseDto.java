package org.example.application.dto;

import org.example.domain.entity.PullRequestStatus;

import java.util.List;

public record PullRequestResponseDto(
    String pull_request_id,
    String pull_request_name,
    String author_id,
    PullRequestStatus status,
    List<String> assigned_reviewers
) {}
