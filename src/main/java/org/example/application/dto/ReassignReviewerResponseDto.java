package org.example.application.dto;

public record ReassignReviewerResponseDto(
    PullRequestResponseDto pr,
    String replaced_by
) {
}
