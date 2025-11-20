package org.example.presentation.api;

import org.example.application.command.command.SetIsActiveCommand;
import org.example.application.command.handler.SetIsActiveCommandHandler;
import org.example.application.dto.UserDto;
import org.example.application.exceptions.NotFoundException;
import org.example.presentation.api.error.HttpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    private final SetIsActiveCommandHandler setIsActiveCommandHandler;

    @Autowired
    public UserController(SetIsActiveCommandHandler setIsActiveCommandHandler) {
        this.setIsActiveCommandHandler = setIsActiveCommandHandler;
    }

    @PostMapping("/setIsActive")
    public ResponseEntity<?> setIsActive(
            @RequestBody SetIsActiveCommand setIsActiveCommand
    ) {
        try {
            UserDto user = setIsActiveCommandHandler.execute(setIsActiveCommand);
            Map<String, Object> response = Map.of("user", user);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new HttpResponse(
                "NOT_FOUND",
            "resource not found"
                )
            );
        }
    }
}
