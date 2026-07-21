package com.example.SpringBootMongoDB.controller;


import com.example.SpringBootMongoDB.dto.BookStoreDto;
import com.example.SpringBootMongoDB.repository.BookStoreRepository;
import com.example.SpringBootMongoDB.service.BookStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/book-store")
public class BookStoreController {

    @Autowired
    private BookStoreService bookStoreService;

    @GetMapping("{bookId}")
    public ResponseEntity<BookStoreDto> getBook(@PathVariable String bookId){
        BookStoreDto bookStoreDto = bookStoreService.getBook(bookId);
        return new ResponseEntity<>(bookStoreDto,HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<BookStoreDto>> getAllBooks(){
        List<BookStoreDto> bookStoreDtoList = bookStoreService.getAllBooks();
        return new ResponseEntity<>(bookStoreDtoList,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<BookStoreDto> createBooks(@RequestBody BookStoreDto bookStoreDto){
        BookStoreDto booksDto = bookStoreService.createBooks(bookStoreDto);
        return new ResponseEntity<>(booksDto,HttpStatus.OK);
    }

    @PutMapping("/")
    public ResponseEntity<BookStoreDto> updateBookName(@RequestBody BookStoreDto bookStoreDto){
        BookStoreDto bookStoreDto1 = bookStoreService.updateBookName(bookStoreDto);
        return new ResponseEntity<>(bookStoreDto1,HttpStatus.OK);
    }


    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBookByBookId(@PathVariable String bookId){
        bookStoreService.deleteBookByBookId(bookId);
        return new ResponseEntity<>("Book Deleted Successfully",HttpStatus.OK);
    }

}
