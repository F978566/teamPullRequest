package org.example.presentation.api;

import org.example.application.command.command.CreatePullRequestCommand;
import org.example.application.command.command.MergePullRequestCommand;
import org.example.application.command.command.ReassignReviewersCommand;
import org.example.application.command.handler.CreatePullRequestCommandHandler;
import org.example.application.command.handler.MergePullRequestCommandHandler;
import org.example.application.command.handler.ReassignReviewersCommandHandler;
import org.example.application.dto.MergedPullRequestResponseDto;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.dto.ReassignReviewerResponseDto;
import org.example.application.exceptions.*;
import org.example.presentation.api.error.HttpError;
import org.example.presentation.api.error.HttpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/pullRequest")
public class PullRequestController {
    private final CreatePullRequestCommandHandler createPullRequestCommandHandler;
    private final ReassignReviewersCommandHandler reassignReviewersCommandHandler;
    private final MergePullRequestCommandHandler mergePullRequestCommandHandler;

    @Autowired
    public PullRequestController(
        CreatePullRequestCommandHandler createPullRequestCommandHandler,
        ReassignReviewersCommandHandler reassignReviewersCommandHandler,
        MergePullRequestCommandHandler mergePullRequestCommandHandler
    ) {
        this.createPullRequestCommandHandler = createPullRequestCommandHandler;
        this.reassignReviewersCommandHandler = reassignReviewersCommandHandler;
        this.mergePullRequestCommandHandler = mergePullRequestCommandHandler;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPullRequest(
        @RequestBody CreatePullRequestCommand createPullRequestCommand
    ) {
        try {
            PullRequestResponseDto prDto = createPullRequestCommandHandler.execute(createPullRequestCommand);
            Map<String, Object> response = Map.of("pr", prDto);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new HttpError(new HttpResponse(
                        "NOT_FOUN",
                        "resource not found"
                    ))
            );
        } catch (AlreadyExistException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new HttpError(new HttpResponse(
                        "PR_EXISTS",
                        "PR id already exists"
                    ))
            );
        }
    }

    @PostMapping("/reassign")
    public ResponseEntity<?> reassign(
        @RequestBody ReassignReviewersCommand reassignReviewersCommand
    ) {
        try {
            ReassignReviewerResponseDto response = reassignReviewersCommandHandler.execute(reassignReviewersCommand);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new HttpError(
                    new HttpResponse(
                    "NOT_FOUND",
                    "resource not found"
                    )
                )
            );
        } catch (UserIsNotReviewer e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new HttpError(
                    new HttpResponse(
                    "NOT_ASSIGNED",
                    "reviewer is not assigned to this PR"
                    )
                )
            );
        } catch (MergedPullRequest e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new HttpError(
                    new HttpResponse(
                    "PR_MERGED",
                    "cannot reassign on merged PR"
                    )
                )
            );
        } catch (NoAccessibleReviewer e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new HttpError(
                    new HttpResponse(
                    "NO_CANDIDATE",
                    "no active replacement candidate in team"
                    )
                )
            );
        }
    }

    @PostMapping("/merge")
    public ResponseEntity<?> mergePullRequest(
        @RequestBody MergePullRequestCommand mergePullRequestCommand
    ) {
        try {
            MergedPullRequestResponseDto prDto = mergePullRequestCommandHandler.execute(mergePullRequestCommand);
            Map<String, Object> response = Map.of("pr", prDto);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new HttpError(
                    new HttpResponse(
                    "NOT_FOUND",
                    "resource not found"
                    )
                )
            );
        }
    }
}
