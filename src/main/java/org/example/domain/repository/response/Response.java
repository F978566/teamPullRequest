package org.example.domain.repository.response;

public sealed class Response<T> permits Error, Success {
    public T data = null;
}