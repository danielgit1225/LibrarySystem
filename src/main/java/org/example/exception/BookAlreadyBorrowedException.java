package org.example.exception;

public class BookAlreadyBorrowedException extends  RuntimeException{
    public BookAlreadyBorrowedException(int bookId, String readerName) {
        super("Книга с ID " + bookId + " уже выдана");
    }
}
