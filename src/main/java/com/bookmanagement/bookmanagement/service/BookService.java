package com.bookmanagement.bookmanagement.service;


import com.bookmanagement.bookmanagement.module.Book;
import com.bookmanagement.bookmanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    public BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }


    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book updateBookById(Book book, Long id) {
        Book dbBook=this.getBookById(id);

        if(!book.getAuthor().isBlank()){
            dbBook.setAuthor(book.getAuthor());
        }
        if(book.getPrice()!=0){
            dbBook.setPrice(book.getPrice());
        }

        if(!book.getTitle().isBlank()){
            dbBook.setTitle(book.getTitle());
        }

        bookRepository.save(dbBook);
        return dbBook;

    }

    public Book deleteBookById(Long id) {
        Book book=getBookById(id);
        bookRepository.deleteById(id);
        return book;

    }
}
