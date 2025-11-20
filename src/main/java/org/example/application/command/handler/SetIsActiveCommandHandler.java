package org.example.application.command.handler;

import jakarta.transaction.Transactional;
import org.example.application.command.command.SetIsActiveCommand;
import org.example.application.dto.UserDto;
import org.example.application.exceptions.NotFoundException;
import org.example.application.mapper.UserMapper;
import org.example.domain.entity.User;
import org.example.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class SetIsActiveCommandHandler {
    public final UserRepository userRepository;
    public final UserMapper userMapper;

    @Autowired
    public SetIsActiveCommandHandler(
            UserRepository userRepository,
            @Qualifier("userDtoMapper") UserMapper userMapper
    ) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserDto execute(SetIsActiveCommand setIsActiveCommand) throws NotFoundException {
        User user = userRepository.getUserById(setIsActiveCommand.user_id()).data;

        if (user == null)
            throw new NotFoundException(setIsActiveCommand.user_id() + " not found");

        userRepository.setIsActive(
            setIsActiveCommand.user_id(),
            setIsActiveCommand.is_active()
        );

        user = new User(
            user.userId(),
            user.username(),
            setIsActiveCommand.is_active(),
            user.teamName()
        );

        return userMapper.fromDomain(user);
    }
}
