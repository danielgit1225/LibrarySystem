package org.example.service;

import org.example.exception.BookAlreadyBorrowedException;
import org.example.exception.BookNotFoundException;
import org.example.exception.ReaderNotFoundException;
import org.example.model.Book;
import org.example.model.BorrowRecord;
import org.example.model.Reader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LibraryService  {
   private List<Book> books = new ArrayList<>();
   private List<Reader> readers = new ArrayList<>();
   private List<BorrowRecord> borrowRecords = new ArrayList<>();
   private Integer nextBookId = 1;
   private Integer nextReaderId = 1;

    public Book addBook(String title, String author, String genre, int year){
        Book book = new Book( nextBookId ++, title, author, genre, year);
        books.add(book);
        return book;
    }
    public void removeBook(Integer bookId) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(bookId)) {
                books.remove(i);
            }
        }
    }
    public Optional<Book> findBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }
    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books);
    }
    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b ->
                        b.getTitle().toLowerCase().contains(q) ||
                                b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }
    public Reader addReader(String name, String phone) {
        Reader reader = new Reader(nextReaderId++, name, phone, new ArrayList<>());
        readers.add(reader);
        return reader;
    }
    public Optional<Reader> findReaderById(int id) {
        return readers.stream()
                .filter(r -> r.getId() == id)
                .findFirst();
    }
    public List<Reader> getAllReaders() {
        return Collections.unmodifiableList(readers);
    }
    public void borrowBook(int bookId, int readerId) {
        Book book = null;
        for (Book b : books) {
            if (b.getId().equals(bookId)) {
                book = b;
                break;
            }
        }
        if (book == null) throw new BookNotFoundException(bookId);
        Reader reader = null;
        for (Reader r : readers) {
            if (r.getId() == readerId) {
                reader = r;
                break;
            }
        }
        if (reader == null) throw new ReaderNotFoundException(readerId);
        if (book.isBorrowed()) {
            throw new BookAlreadyBorrowedException(bookId, reader.getName());
        }
        book.setBorrowed(true);
        reader.getBorrowedBookIds().add(bookId);
        book.setBorrowed(true);
        reader.getBorrowedBookIds().add(bookId);
        borrowRecords.add(new BorrowRecord(bookId, readerId, null));
    }
    @Override
    public String toString() {
        return "LibraryService{" +
                "books=" + books +
                ", readers=" + readers +
                ", borrowRecords=" + borrowRecords +
                ", nextBookId=" + nextBookId +
                ", nextReaderId=" + nextReaderId +
                '}';
    }
}