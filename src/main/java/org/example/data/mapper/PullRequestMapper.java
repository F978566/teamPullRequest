package org.example.data.mapper;

import org.example.data.entity.PullRequestEntity;
import org.example.data.entity.UserEntity;
import org.example.domain.entity.PullRequest;
import org.springframework.stereotype.Component;

@Component
public class PullRequestMapper {
    public PullRequest toDomain(PullRequestEntity pullRequestEntity) {
        return new PullRequest(
                pullRequestEntity.getPullRequestId(),
                pullRequestEntity.getPullRequestName(),
                pullRequestEntity.getUser().getUserId(),
                pullRequestEntity.getReviewers().stream().map(UserEntity::getUsername).toArray(String[]::new),
                pullRequestEntity.getMergedAt(),
                pullRequestEntity.getStatus()
        );
    }
}
