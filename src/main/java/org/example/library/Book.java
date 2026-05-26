package org.example.library;

abstract class Book {
    private String id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Геттеры (инкапсуляция)
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    protected void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Абстрактный метод для полиморфизма
    public abstract String getBookType();

    @Override
    public String toString() {
        return String.format("[%s] %s | Автор: %s | ID: %s | Доступна: %s",
                getBookType(), title, author, id, isAvailable ? "Да" : "Нет");
    }
}

// Конкретные типы книг с наследованием и полиморфизмом
class FictionBook extends Book {
    public FictionBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getBookType() {
        return "Художественная литература";
    }
}

class Textbook extends Book {
    public Textbook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getBookType() {
        return "Учебник";
    }
}

class ReferenceBook extends Book {
    public ReferenceBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getBookType() {
        return "Справочник";
    }
}
