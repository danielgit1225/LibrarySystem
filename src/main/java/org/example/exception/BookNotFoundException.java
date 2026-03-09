package org.example.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(int bookId) {
        super("Книга с ID " + bookId + " не найдена");
    }
}
