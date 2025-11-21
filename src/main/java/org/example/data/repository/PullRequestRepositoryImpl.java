package org.example.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.domain.repository.PullRequestRepository;
import org.example.domain.repository.response.Response;
import org.springframework.stereotype.Repository;

@Repository
public class PullRequestRepositoryImpl implements PullRequestRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Response<Void> createPullRequest(
            String pullRequestId,
            String pullRequestName,
            String authorId,
            String[] reviewersList
    ) {
        entityManager.createNativeQuery(
    """
            insert into pull_requests (pull_request_id, pull_request_name, user_id)
            values (:pullRequestId, :, :, :)
            """
        );
        
        return null;
    }
}
