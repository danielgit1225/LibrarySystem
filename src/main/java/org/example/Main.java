package org.example;

import org.example.model.Book;
import org.example.service.LibraryService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        LibraryService libraryService = new LibraryService();
        System.out.println(libraryService.addBook("sdf", "esrd", "sfd", 1222));
//        libraryService.removeBook(1);

        System.out.println(libraryService.findBookById(1));
    }
}
