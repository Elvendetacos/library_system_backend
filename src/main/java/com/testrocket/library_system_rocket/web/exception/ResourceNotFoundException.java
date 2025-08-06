package com.testrocket.library_system_rocket.web.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException book(Long bookId) {
        return new ResourceNotFoundException("Libro no encontrado con ID: " + bookId);
    }

    public static ResourceNotFoundException category(Long categoryId) {
        return new ResourceNotFoundException("Categoría no encontrada con ID: " + categoryId);
    }

    public static ResourceNotFoundException user(Long userId) {
        return new ResourceNotFoundException("Usuario no encontrado con ID: " + userId);
    }
}
