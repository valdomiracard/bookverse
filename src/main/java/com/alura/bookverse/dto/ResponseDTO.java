package com.alura.bookverse.dto;


import java.time.Instant;

public record ResponseDTO<T>(boolean success, String message, T data, Instant timestamp) {
    public static <T> ResponseDTO<T> ok(T data) {
        return new ResponseDTO<>(true, null, data, Instant.now());
    }
    public static <T> ResponseDTO<T> fail(String message) {
        return new ResponseDTO<>(false, message, null, Instant.now());
    }
}

