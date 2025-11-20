package org.example.presentation.api.error;

public record HttpResponse(
   String code,
   String message
) {}
