package com.fezor.todo.dto;

public record UserDTO(
        Long id,
        String username,
        String email
) {
}
