package org.example.application.command.handler;

import jakarta.transaction.Transactional;
import org.example.application.command.command.MergePullRequestCommand;
import org.example.application.dto.MergedPullRequestResponseDto;
import org.example.application.exceptions.NotFoundException;
import org.example.domain.entity.PullRequest;
import org.example.domain.entity.PullRequestStatus;
import org.example.domain.repository.PullRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;

@Service
@Transactional
public class MergePullRequestCommandHandler {
    private final PullRequestRepository pullRequestRepository;

    @Autowired
    public MergePullRequestCommandHandler(PullRequestRepository pullRequestRepository) {
        this.pullRequestRepository = pullRequestRepository;
    }

    public MergedPullRequestResponseDto execute(MergePullRequestCommand mergePullRequestCommand) throws NotFoundException {
        PullRequest pr = pullRequestRepository.getPullRequestById(mergePullRequestCommand.pull_request_id()).data;

        if (pr == null)
            throw new NotFoundException(mergePullRequestCommand.pull_request_id() + " not found");

        pullRequestRepository.mergePullRequest(mergePullRequestCommand.pull_request_id());

        return new MergedPullRequestResponseDto(
                pr.pullRequestId(),
                pr.pullRequestName(),
                pr.authorId(),
                PullRequestStatus.MERGED,
                Arrays.asList(pr.reviewersList()),
                LocalDate.now()
        );
    }
}
