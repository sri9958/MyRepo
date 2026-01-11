package com.example.yt.Exception;

public class EmailsAlreadyExistsException extends RuntimeException {

    public EmailsAlreadyExistsException(String message) {
        super(message);
    }
}
