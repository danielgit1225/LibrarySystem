package org.example.model;

import java.util.List;
import java.util.Objects;

public class Reader {
    private Integer id;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return id == reader.id && Objects.equals(name, reader.name) && Objects.equals(phone, reader.phone) && Objects.equals(borrowedBookIds, reader.borrowedBookIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, phone, borrowedBookIds);
    }
}
