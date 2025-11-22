package org.example.presentation.api;

import org.example.application.command.command.SetIsActiveCommand;
import org.example.application.command.handler.SetIsActiveCommandHandler;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.dto.UserDto;
import org.example.application.exceptions.NotFoundException;
import org.example.application.query.handler.GetUsersReviewListQueryHandler;
import org.example.application.query.query.GetUsersReviewListQuery;
import org.example.presentation.api.error.HttpError;
import org.example.presentation.api.error.HttpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    private final SetIsActiveCommandHandler setIsActiveCommandHandler;
    private final GetUsersReviewListQueryHandler getUsersReviewListQueryHandler;

    @Autowired
    public UserController(
            SetIsActiveCommandHandler setIsActiveCommandHandler,
          GetUsersReviewListQueryHandler getUsersReviewListQueryHandler
    ) {
        this.setIsActiveCommandHandler = setIsActiveCommandHandler;
        this.getUsersReviewListQueryHandler = getUsersReviewListQueryHandler;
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
                new HttpError(new HttpResponse(
                "NOT_FOUND",
            "resource not found"
                ))
            );
        }
    }

    @GetMapping("/getReview")
    public ResponseEntity<?> getReview(
            @RequestParam(name = "user_id") String userId
    )  {
        try {
            List<PullRequestResponseDto> prList = getUsersReviewListQueryHandler.execute(new GetUsersReviewListQuery(userId));
            Map<String, Object> response = Map.of("user_id", userId, "pull_requests", prList);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new HttpError(new HttpResponse(
                "NOT_FOUND",
                "resource not found"
                ))
            );
        }
    }
}
