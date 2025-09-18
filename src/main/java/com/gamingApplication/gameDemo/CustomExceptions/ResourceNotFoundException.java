package com.gamingApplication.gameDemo.CustomExceptions;

public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;  // 🔹 add this line

    public ResourceNotFoundException(String message) {
        super(message);
    }
}

