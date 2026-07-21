package com.example.SpringBootMongoDB.service;

import com.example.SpringBootMongoDB.dto.BookStoreDto;

import java.util.List;


public interface BookStoreService {

    public BookStoreDto getBook(String bookId);

    public List<BookStoreDto> getAllBooks();

    public BookStoreDto createBooks(BookStoreDto bookStoreDto);

    public BookStoreDto updateBookName(BookStoreDto bookStoreDto);

    public void deleteBookByBookId(String bookId);
}
