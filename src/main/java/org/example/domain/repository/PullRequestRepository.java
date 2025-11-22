package org.example.domain.repository;

import org.example.domain.entity.PullRequest;
import org.example.domain.repository.response.Response;

import java.util.List;

public interface PullRequestRepository {
    Response<Void> createPullRequest(
        String pullRequestId,
        String pullRequestName,
        String authorId,
        List<String> reviewersList
    );

    Response<PullRequest> getPullRequestById(
        String pullRequestId
    );

    Response<Void> reassignReviewer(
            String oldUserId,
            String newUserId,
            String pullRequestId
    );

    Response<Void> mergePullRequest(
        String pullRequestId
    );

    Response<List<PullRequest>> getAllUsersPullRequest(
        String userId
    );
}
