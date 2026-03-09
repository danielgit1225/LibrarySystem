package org.example.exception;

public class ReaderNotFoundException extends RuntimeException {
    public ReaderNotFoundException (int readerId){
        super("Читатель с ID " + readerId + " не найден");
    }
}
