package com.example.SpringBootMongoDB.dto;

public record BookStoreDto(
        String bookId,
        String bookName,
        String author,
        String price,
        String description
) {
}
