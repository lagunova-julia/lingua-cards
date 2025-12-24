package com.linguacards.app.controller.handler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class ErrorDto {
    private String message;
    private LocalDateTime dateTime;

    public ErrorDto(String message) {
        this.message = message;
        this.dateTime = LocalDateTime.now();
    }
}
