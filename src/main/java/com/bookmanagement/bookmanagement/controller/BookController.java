package com.bookmanagement.bookmanagement.controller;

import com.bookmanagement.bookmanagement.module.Book;
import com.bookmanagement.bookmanagement.service.BookService;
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
    public Book addBook(@RequestBody Book book){
       return bookService.addBook(book);
    }

    @GetMapping()
    public List<Book> getAllBooks(){
        return bookService.getAllBook();
    }

     @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBookById(@RequestBody Book book, @PathVariable Long id){
        return bookService.updateBookById(book,id);
    }

    @DeleteMapping("/{id}")
    public Book deleteBookById(@PathVariable Long id){
        return bookService.deleteBookById(id);
    }




}
