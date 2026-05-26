package org.example.library;

import java.util.ArrayList;
import java.util.List;

// Класс User
class User {
    private String name;
    private String userId;
    private List<Book> checkedOutBooks;

    public User(String name, String userId) {
        this.name = name;
        this.userId = userId;
        this.checkedOutBooks = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public boolean checkOutBook(Book book) {
        if (book.isAvailable()) {
            checkedOutBooks.add(book);
            book.setAvailable(false);
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book) {
        if (checkedOutBooks.remove(book)) {
            book.setAvailable(true);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Пользователь: " + name + " (ID: " + userId + ") | Взято книг: " + checkedOutBooks.size();
    }
}
