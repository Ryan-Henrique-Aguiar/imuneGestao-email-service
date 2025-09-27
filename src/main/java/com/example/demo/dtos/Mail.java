package com.example.demo.dtos;

import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public record Mail(
        String mailTo,
        String subject,
        String text
) {

    public static String text(String patient, String date, String time) {
        try {
            ClassPathResource resource = new ClassPathResource("templates/demo.html");
            String template = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            return template
                    .replace("{patient}", patient)
                    .replace("{date}", date)
                    .replace("{time}", time);
        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    public Mail(String mailTo, String patient, String date, String time) {
        this(
                mailTo,
                "Agendamento de Vacina",
                text(patient, date, time)
        );
    }

}