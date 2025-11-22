package org.example.application.exceptions;

public class UserIsNotReviewer extends Exception {
    public UserIsNotReviewer(String message) {
        super(message);
    }
}
