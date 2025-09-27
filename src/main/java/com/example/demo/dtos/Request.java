package com.example.demo.dtos;

public record Request(
        String email,
        String paciente,
        String data,
        String hora
) {
}