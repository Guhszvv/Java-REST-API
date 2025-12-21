package dev.guhs.challenge.dto;

public record LoginRequest(
        String email,
        String password
) {}