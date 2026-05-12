package com.gyl.CrudGyl.dto.response;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        int status,
        String mensaje,
        LocalDateTime timestamp
) {}