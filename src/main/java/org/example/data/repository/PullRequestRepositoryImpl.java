package org.example.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.example.data.entity.PullRequestEntity;
import org.example.data.mapper.PullRequestMapper;
import org.example.domain.entity.PullRequest;
import org.example.domain.repository.PullRequestRepository;
import org.example.domain.repository.response.Error;
import org.example.domain.repository.response.Response;
import org.example.domain.repository.response.Success;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PullRequestRepositoryImpl implements PullRequestRepository {
    @PersistenceContext
    private EntityManager entityManager;

    private final PullRequestMapper pullRequestMapper;

    @Autowired
    public PullRequestRepositoryImpl(PullRequestMapper pullRequestMapper) {
        this.pullRequestMapper = pullRequestMapper;
    }

    @Override
    public Response<Void> createPullRequest(
            String pullRequestId,
            String pullRequestName,
            String authorId,
            List<String> reviewersList
    ) {
        Query prQuery = entityManager.createNativeQuery(
                """
                insert into pull_requests (pull_request_id, pull_request_name, user_id)
                values (:pullRequestId, :pullRequestName, :authorId)
                """
        );
        prQuery.setParameter("pullRequestId", pullRequestId);
        prQuery.setParameter("pullRequestName", pullRequestName);
        prQuery.setParameter("authorId", authorId);
        prQuery.executeUpdate();

        for (String reviewerId : reviewersList) {
            Query reviewerQuery = entityManager.createNativeQuery(
                    """
                    insert into user_pr (user_id, pull_request_id)
                    values (:userId, :pullRequestId)
                    """
            );
            reviewerQuery.setParameter("userId", reviewerId);
            reviewerQuery.setParameter("pullRequestId", pullRequestId);
            reviewerQuery.executeUpdate();
        }
        
        return null;
    }

    @Override
    public Response<PullRequest> getPullRequestById(String pullRequestId) {
        try {
            PullRequestEntity prEntity = entityManager.find(PullRequestEntity.class, pullRequestId);
            return new Success<>(pullRequestMapper.toDomain(prEntity));
        } catch (Exception e) {
            return new Error<>();
        }
    }
}
