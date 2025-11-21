package org.example.data.entity;

import jakarta.persistence.*;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "pull_requests")
public class PullRequestEntity {
    @Id
    @Column(name = "pull_request_id", nullable = false, updatable = false)
    private String pullRequestId;

    @Column(name = "pull_request_name")
    private String pullRequestName;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "merged_at")
    private Date mergedAt;

    @ManyToMany(mappedBy = "reviewedPullRequests")
    private Set<UserEntity> reviewers;

    public PullRequestEntity() {}

    public PullRequestEntity(
            String pullRequestId,
            String pullRequestName,
            UserEntity user
    ) {
        this.pullRequestId = pullRequestId;
        this.pullRequestName = pullRequestName;
        this.user = user;
    }

    public PullRequestEntity(
            String pullRequestId,
            String pullRequestName,
            UserEntity user,
            Date mergedAt
    ) {
        this.pullRequestId = pullRequestId;
        this.pullRequestName = pullRequestName;
        this.user = user;
        this.mergedAt = mergedAt;
    }

    public String getPullRequestId() {
        return pullRequestId;
    }

    public void setPullRequestId(String pullRequestId) {
        this.pullRequestId = pullRequestId;
    }

    public String getPullRequestName() {
        return pullRequestName;
    }

    public void setPullRequestName(String pullRequestName) {
        this.pullRequestName = pullRequestName;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public Date getMergedAt() {
        return mergedAt;
    }

    public void setMergedAt(Date mergedAt) {
        this.mergedAt = mergedAt;
    }
}
