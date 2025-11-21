package org.example.data.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class UserEntity {
    @Id
    @Column(name = "user_id", nullable = false, updatable = false)
    private String userId;

    @Column
    private String username;

    @Column(name = "is_active")
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "team_name", referencedColumnName = "name", nullable = false)
    private TeamEntity team;

    @OneToMany(
        mappedBy = "user",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private Set<PullRequestEntity> pullRequests;

    @ManyToMany(cascade = { CascadeType.ALL })
    @JoinTable(
            name = "user_pr",
            joinColumns = { @JoinColumn(name = "user_id") },
            inverseJoinColumns = { @JoinColumn(name = "pull_request_id") }
    )
    private Set<PullRequestEntity> reviewedPullRequests;

    public UserEntity() {}

    public UserEntity(
        String userId,
        String username,
        TeamEntity teamEntity,
        Boolean isActive
    ) {
        this.userId = userId;
        this.username = username;
        this.team = teamEntity;
        this.isActive = isActive;
    }

    public UserEntity(
            String userId,
            String username,
            Boolean isActive
    ) {
        this.userId = userId;
        this.username = username;
        this.isActive = isActive;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public TeamEntity getTeam() {
        return team;
    }

    public void setTeam(TeamEntity team) {
        this.team = team;
    }
}
