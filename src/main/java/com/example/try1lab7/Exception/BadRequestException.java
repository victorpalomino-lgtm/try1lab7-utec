package com.example.try1lab7.Exception;

public class BadRequestException extends RuntimeException{
    public BadRequestException (String message){
        super(message);
    }
}
