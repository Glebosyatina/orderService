package com.hhschool.webserver.model;

//dto для запроса

public record OrderRequestDto (
    Integer user_id,
    String product,
    Double price
) {}
