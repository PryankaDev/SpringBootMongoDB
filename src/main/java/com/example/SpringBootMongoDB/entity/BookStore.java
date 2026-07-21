package com.example.SpringBootMongoDB.entity;

public record BookStore(
        String bookId,
        String bookName,
        String author,
        String price,
        String description
) {
}
