package com.example.SpringBootMongoDB.service.impl;

import com.example.SpringBootMongoDB.dto.BookStoreDto;
import com.example.SpringBootMongoDB.entity.BookStore;
import com.example.SpringBootMongoDB.mapper.BookStoreMapper;
import com.example.SpringBootMongoDB.repository.BookStoreRepository;
import com.example.SpringBootMongoDB.service.BookStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookStoreServiceImpl implements BookStoreService {

    @Autowired
    private BookStoreRepository bookStoreRepository;

    @Override
    public BookStoreDto getBook(String bookId) {
        BookStore bookStore = bookStoreRepository.findBookByBookId(bookId);
        return BookStoreMapper.toBookStoreDto(bookStore);
    }

    @Override
    public List<BookStoreDto> getAllBooks() {
        List<BookStore> books = bookStoreRepository.findAll();
        List<BookStoreDto> bookStoreDtos = new ArrayList<>();
        for(BookStore book : books){
            bookStoreDtos.add(BookStoreMapper.toBookStoreDto(book));
        }
        return bookStoreDtos;
    }

    @Override
    public BookStoreDto createBooks(BookStoreDto bookStoreDto) {
        BookStore bookStore = bookStoreRepository.insert
                (BookStoreMapper.toBookStore(bookStoreDto));
        return BookStoreMapper.toBookStoreDto(bookStore);
    }

    @Override
    public BookStoreDto updateBookName(BookStoreDto bookStoreDto) {
        bookStoreRepository.updateBookNameByBookId(bookStoreDto.bookId(),bookStoreDto.bookName());
        BookStore bookStore = bookStoreRepository.findBookByBookId(bookStoreDto.bookId());
        return BookStoreMapper.toBookStoreDto(bookStore);
    }

    @Override
    public void deleteBookByBookId(String bookId) {
        bookStoreRepository.deleteBookByBookId(bookId);
    }
}
