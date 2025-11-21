package org.example.application.command.handler;

import jakarta.transaction.Transactional;
import org.example.application.command.command.CreatePullRequestCommand;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.exceptions.AlreadyExistException;
import org.example.application.exceptions.NotFoundException;
import org.example.domain.entity.PullRequest;
import org.example.domain.entity.PullRequestStatus;
import org.example.domain.entity.User;
import org.example.domain.repository.PullRequestRepository;
import org.example.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Transactional
public class CreatePullRequestCommandHandler {
    private final UserRepository userRepository;
    private final PullRequestRepository pullRequestRepository;

    @Autowired
    public CreatePullRequestCommandHandler(UserRepository userRepository, PullRequestRepository pullRequestRepository) {
        this.userRepository = userRepository;
        this.pullRequestRepository = pullRequestRepository;
    }

    public PullRequestResponseDto execute(
        CreatePullRequestCommand createPullRequestCommand
    ) throws NotFoundException, AlreadyExistException {
        String[] excludedUsers = { createPullRequestCommand.author_id() };
        User user = userRepository.getUserById(createPullRequestCommand.author_id()).data;

        if (user == null)
            throw new NotFoundException(createPullRequestCommand.author_id() + " user id not found");

        PullRequest pr = pullRequestRepository.getPullRequestById(createPullRequestCommand.pull_request_id()).data;

        if (pr != null)
            throw new AlreadyExistException(createPullRequestCommand.pull_request_id() + " aready exist");

        List<String> reviewersList = userRepository.getLessBusyUsersFromTeam(
                excludedUsers,
                user.teamName()
            ).data;

        pullRequestRepository.createPullRequest(
                createPullRequestCommand.pull_request_id(),
                createPullRequestCommand.pull_request_name(),
                createPullRequestCommand.author_id(),
                reviewersList
        );

        return new PullRequestResponseDto(
                createPullRequestCommand.pull_request_id(),
                createPullRequestCommand.pull_request_name(),
                createPullRequestCommand.author_id(),
                PullRequestStatus.OPEN,
                reviewersList
        );
    }
}
