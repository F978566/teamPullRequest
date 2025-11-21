package org.example.domain.repository;

import org.example.domain.repository.response.Response;

public interface PullRequestRepository {
    Response<Void> createPullRequest(
        String pullRequestId,
        String pullRequestName,
        String authorId,
        String[] reviewersList
    );
}
