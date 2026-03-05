package com.github.cidarosa.ms.produto.exception;

public class ResourceNotFoundException extends  RuntimeException{


    public ResourceNotFoundException(String message) {
        super (message);
    }
}
