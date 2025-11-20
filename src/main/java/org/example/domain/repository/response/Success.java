package org.example.domain.repository.response;

public final class Success<T> extends Response<T> {
    public Success (T data) {
        this.data = data;
    }

    public Success() {}
}
