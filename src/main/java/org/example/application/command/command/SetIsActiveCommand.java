package org.example.application.command.command;

public record SetIsActiveCommand(
    String user_id,
    boolean is_active
) {}
