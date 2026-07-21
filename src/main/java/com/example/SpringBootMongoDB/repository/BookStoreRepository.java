package com.example.SpringBootMongoDB.repository;


import com.example.SpringBootMongoDB.entity.BookStore;
import org.springframework.data.mongodb.repository.DeleteQuery;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

public interface BookStoreRepository extends MongoRepository<BookStore,String> {

    @Query("{bookId : '?0'}")
    BookStore findBookByBookId(String bookId);

    @Query(value = "{'bookId' : { $eq: ?0}}")
    @Update(pipeline = "{'$set' :  {'bookName' :  ?1}}")
    void updateBookNameByBookId(String bookId, String name);

    @DeleteQuery
    void deleteBookByBookId(String bookId);

}

