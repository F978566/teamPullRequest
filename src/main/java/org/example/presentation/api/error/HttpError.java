package org.example.presentation.api.error;

public record HttpError(
    HttpResponse error
) {}
