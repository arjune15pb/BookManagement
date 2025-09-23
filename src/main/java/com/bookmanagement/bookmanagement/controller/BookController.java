package com.bookmanagement.bookmanagement.controller;

import com.bookmanagement.bookmanagement.exception.BookNotFoundException;
import com.bookmanagement.bookmanagement.module.Book;
import com.bookmanagement.bookmanagement.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }

    @PostMapping()
    public ResponseEntity<Book> addBook(@RequestBody Book book){
       Book createdBook= bookService.addBook(book);

       return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    @GetMapping()
    public List<Book> getAllBooks(){
        return bookService.getAllBook();
    }

     @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id){

            Book book = bookService.getBookById(id).orElseThrow(() -> new BookNotFoundException("Book not found"));
            return new ResponseEntity<>(book, HttpStatus.OK);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBookById(@RequestBody Book book, @PathVariable Long id){
        Book editedBook= bookService.updateBookById(book,id);
        return new ResponseEntity<>(editedBook,HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    public Book deleteBookById(@PathVariable Long id){
        return bookService.deleteBookById(id);
    }






}
