package org.example.model;

import java.util.List;

public class Reader {
    private int id;
    private String name;
    private String phone;
    private List<Integer> borrowedBookIds;

    public Reader(int id, String name, String phone, List<Integer> borrowedBookIds) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.borrowedBookIds = borrowedBookIds;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Integer> getBorrowedBookIds() {
        return borrowedBookIds;
    }

    public void setBorrowedBookIds(List<Integer> borrowedBookIds) {
        this.borrowedBookIds = borrowedBookIds;
    }
    //    ,  (имя),  (номер телефона), (список id выданных книг). Реализуйте конструктор, геттеры, сеттеры.
}
