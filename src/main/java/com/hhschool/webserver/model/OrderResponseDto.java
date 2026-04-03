package com.hhschool.webserver.model;

//dto для ответа

import java.util.UUID;

public record OrderResponseDto(
    UUID order_id,
    Integer user_id,
    String product,
    Double price
) {}
