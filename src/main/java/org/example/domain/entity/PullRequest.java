package org.example.domain.entity;

import java.util.Date;

public record PullRequest(
    String pullRequestId,
    String pullRequestName,
    String authorId,
    String[] reviewersList,
    Date mergedAt,
    PullRequestStatus status
) {}
