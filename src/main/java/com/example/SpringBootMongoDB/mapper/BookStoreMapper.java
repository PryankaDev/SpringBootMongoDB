package com.example.SpringBootMongoDB.mapper;

import com.example.SpringBootMongoDB.dto.BookStoreDto;
import com.example.SpringBootMongoDB.entity.BookStore;

public class BookStoreMapper {

    public static BookStoreDto toBookStoreDto(BookStore bookStore){
        return new BookStoreDto(
                bookStore.bookId(),
                bookStore.bookName(),
                bookStore.author(),
                bookStore.price(),
                bookStore.description()
        );
    }

    public static BookStore toBookStore(BookStoreDto bookStoreDto){
        return new BookStore(
                bookStoreDto.bookId(),
                bookStoreDto.bookName(),
                bookStoreDto.author(),
                bookStoreDto.price(),
                bookStoreDto.description()
                );
    }
}
