package com.bookmanagement.bookmanagement.exception;


public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String msg){
        super(msg);

    }

}
