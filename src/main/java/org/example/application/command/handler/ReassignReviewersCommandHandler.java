package org.example.application.command.handler;

import jakarta.transaction.Transactional;
import org.example.application.command.command.ReassignReviewersCommand;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.dto.ReassignReviewerResponseDto;
import org.example.application.exceptions.MergedPullRequest;
import org.example.application.exceptions.NoAccessibleReviewer;
import org.example.application.exceptions.NotFoundException;
import org.example.application.exceptions.UserIsNotReviewer;
import org.example.application.mapper.PullRequestMapping;
import org.example.domain.entity.PullRequest;
import org.example.domain.entity.PullRequestStatus;
import org.example.domain.entity.User;
import org.example.domain.repository.PullRequestRepository;
import org.example.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReassignReviewersCommandHandler {
    private final UserRepository userRepository;
    private final PullRequestRepository pullRequestRepository;
    private final PullRequestMapping pullRequestMapping;

    @Autowired
    public ReassignReviewersCommandHandler(
            UserRepository userRepository,
            PullRequestRepository pullRequestRepository,
            PullRequestMapping pullRequestMapping
    ) {
        this.userRepository = userRepository;
        this.pullRequestRepository = pullRequestRepository;
        this.pullRequestMapping = pullRequestMapping;
    }

    public ReassignReviewerResponseDto execute(
            ReassignReviewersCommand reassignReviewersCommand
    ) throws NotFoundException, UserIsNotReviewer, MergedPullRequest, NoAccessibleReviewer {
        User user = userRepository.getUserById(reassignReviewersCommand.old_reviewer_id()).data;

        if (user == null)
            throw new NotFoundException(reassignReviewersCommand.old_reviewer_id() + " not found");

        PullRequest pr = pullRequestRepository.getPullRequestById(reassignReviewersCommand.pull_request_id()).data;

        if (pr == null)
            throw new NotFoundException(reassignReviewersCommand.pull_request_id() + " not found");

        if (!Arrays.stream(pr.reviewersList()).toList().contains(user.userId()))
            throw new UserIsNotReviewer(user.userId() + " is not reviewer");

        if (pr.status() == PullRequestStatus.MERGED)
            throw new MergedPullRequest(
                "Can't reassign reviewers to merged pr " + reassignReviewersCommand.pull_request_id()
            );

        List<String> excludedUserIds = Arrays.stream(pr.reviewersList())
                .collect(Collectors.toList());
        excludedUserIds.add(pr.authorId());

        List<String> lessBusyReviewers = userRepository.getLessBusyUsersFromTeam(
                excludedUserIds.toArray(String[]::new),
                user.teamName()
        ).data;

        if (lessBusyReviewers == null || lessBusyReviewers.isEmpty())
            throw new NoAccessibleReviewer("Can't find reviewers in team " + user.teamName());

        pullRequestRepository.reassignReviewer(
            reassignReviewersCommand.old_reviewer_id(),
            lessBusyReviewers.getFirst(),
            reassignReviewersCommand.pull_request_id()
        );


        List<String> prReviewers = Arrays.stream(pr.reviewersList())
                .collect(Collectors.toList());
        prReviewers.set(prReviewers.indexOf(reassignReviewersCommand.old_reviewer_id()), lessBusyReviewers.getFirst());
        String[] newReviewersArray =  prReviewers.toArray(String[]::new);
        PullRequest newPr = new PullRequest(
                pr.pullRequestId(),
                pr.pullRequestName(),
                pr.authorId(),
                newReviewersArray,
                pr.mergedAt(),
                pr.status()
        );
        return new ReassignReviewerResponseDto(
                pullRequestMapping.fromDomain(newPr),
                lessBusyReviewers.getFirst()
        );
    }
}
