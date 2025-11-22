package org.example.application.mapper;

import org.example.application.dto.PullRequestResponseDto;
import org.example.domain.entity.PullRequest;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component("pullRequestDtoMapping")
public class PullRequestMapping {
    public PullRequestResponseDto fromDomain(PullRequest pullRequest) {
        return new PullRequestResponseDto(
                pullRequest.pullRequestId(),
                pullRequest.pullRequestName(),
                pullRequest.authorId(),
                pullRequest.status(),
                Arrays.asList(pullRequest.reviewersList())
        );
    }
}
