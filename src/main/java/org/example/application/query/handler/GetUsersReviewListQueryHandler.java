package org.example.application.query.handler;

import jakarta.transaction.Transactional;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.exceptions.NotFoundException;
import org.example.application.mapper.PullRequestMapping;
import org.example.application.query.query.GetUsersReviewListQuery;
import org.example.domain.entity.PullRequest;
import org.example.domain.entity.User;
import org.example.domain.repository.PullRequestRepository;
import org.example.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@Transactional
public class GetUsersReviewListQueryHandler {
    private final PullRequestRepository pullRequestRepository;
    private final UserRepository userRepository;
    private final PullRequestMapping pullRequestMapping;

    @Autowired
    public GetUsersReviewListQueryHandler(
            PullRequestRepository pullRequestRepository,
            UserRepository userRepository,
            PullRequestMapping pullRequestMapping
    ) {
        this.pullRequestRepository = pullRequestRepository;
        this.userRepository = userRepository;
        this.pullRequestMapping = pullRequestMapping;
    }

    public List<PullRequestResponseDto> execute(
        GetUsersReviewListQuery getUsersReviewListQuery
    ) throws NotFoundException {
        User user = userRepository.getUserById(getUsersReviewListQuery.userId()).data;

        if (user == null)
            throw new NotFoundException(getUsersReviewListQuery.userId() + " not found");

        List<PullRequest> prList = pullRequestRepository.getAllUsersPullRequest(getUsersReviewListQuery.userId()).data;

        if (prList == null || prList.isEmpty())
            return new LinkedList<>();

        return prList.stream().map(pullRequestMapping::fromDomain).toList();
    }
}
