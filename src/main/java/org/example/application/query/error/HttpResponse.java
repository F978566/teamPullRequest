package org.example.application.query.error;

public record HttpResponse(
   String code,
   String message
) {}
