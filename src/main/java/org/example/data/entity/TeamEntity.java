package org.example.data.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "teams")
public class TeamEntity {
    @Id
    @Column(nullable = false, updatable = false)
    private String name;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserEntity> members;

    public TeamEntity() {}

    public TeamEntity(String name, Set<UserEntity> members) {
        this.name = name;
        this.members = members;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<UserEntity> getMembers() {
        return members;
    }

    public void setMembers(Set<UserEntity> members) {
        this.members = members;
    }
}
