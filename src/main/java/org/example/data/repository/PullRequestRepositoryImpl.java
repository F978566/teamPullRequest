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
                insert into pull_requests (pull_request_id, pull_request_name, user_id, status)
                values (:pullRequestId, :pullRequestName, :authorId, 'OPEN')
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

    @Override
    public Response<Void> reassignReviewer(String oldUserId, String newUserId, String pullRequestId) {
        try {
            Query deleteOldIdQuery = entityManager.createNativeQuery(
        """
                delete from user_pr where (user_id = :oldUserId) and (pull_request_id = :pullRequestId)
                """
            );

            deleteOldIdQuery.setParameter("oldUserId", oldUserId);
            deleteOldIdQuery.setParameter("pullRequestId", pullRequestId);
            int deletedRows = deleteOldIdQuery.executeUpdate();

            Query assignNewUserId = entityManager.createNativeQuery(
        """
                insert into user_pr (user_id, pull_request_id) values (:newUserId, :pullRequestId)
                """
            );

            assignNewUserId.setParameter("newUserId", newUserId);
            assignNewUserId.setParameter("pullRequestId", pullRequestId);
            assignNewUserId.executeUpdate();

            return new Success<>();
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<Void> mergePullRequest(String pullRequestId) {
        try {
            Query q = entityManager.createNativeQuery(
        """
                update pull_requests set status = 'MERGED', merged_at = CURRENT_DATE
                where pull_request_id = :pullRequestId
                """
            );

            q.setParameter("pullRequestId", pullRequestId);

            q.executeUpdate();
            return new Success<>();
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<List<PullRequest>> getAllUsersPullRequest(String userId) {
        try {
            Query q = entityManager.createNativeQuery(
        """
                SELECT pr.* FROM user_entity u
                JOIN user_pr upr ON upr.user_id = u.user_id
                JOIN pull_requests pr ON pr.pull_request_id = upr.pull_request_id
                WHERE u.user_id = :userId
                """,
                PullRequestEntity.class
            );

            q.setParameter("userId", userId);

            List<PullRequestEntity> prEntityList = q.getResultList();

            return new Success<>(prEntityList.stream().map(pullRequestMapper::toDomain).toList());
        } catch (Exception e) {
            return new Error<>();
        }
    }
}
