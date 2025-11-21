package org.example.application.command.handler;

import jakarta.transaction.Transactional;
import org.example.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Transactional
public class CreatePullRequestCommandHandler {
    private final UserRepository userRepository;

    @Autowired
    public CreatePullRequestCommandHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute() {
        String[] us = { "u1" };
        List<String> reviewersList = userRepository.getLessBusyUsersFromTeam(
                us,
                "payments"
            ).data;

    }
}
