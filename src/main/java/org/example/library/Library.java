package org.example.library;

import java.util.ArrayList;
import java.util.List;

// Класс Library - центральное звено системы
class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    // Управление пользователями
    public void addUser(User user) {
        users.add(user);
    }

    public boolean checkOutBook(String userId, String bookId) {
        User user = findUserById(userId);
        Book book = findBookById(bookId);

        if (user != null && book != null && book.isAvailable()) {
            return user.checkOutBook(book);
        }
        return false;
    }

    public boolean returnBook(String userId, String bookId) {
        User user = findUserById(userId);
        Book book = findBookById(bookId);

        if (user != null && book != null && !book.isAvailable()) {
            return user.returnBook(book);
        }
        return false;
    }

    public boolean isBookAvailable(String bookId) {
        Book book = findBookById(bookId);
        return book != null && book.isAvailable();
    }

    public List<Book> findBooksByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> findBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    private Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    // Поиск пользователя по ID
    private User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // Статистика
    public int getTotalBooks() {
        return books.size();
    }

    public int getAvailableBooks() {
        return (int) books.stream().filter(Book::isAvailable).count();
    }

    public int getCheckedOutBooks() {
        return getTotalBooks() - getAvailableBooks();
    }

    public int getTotalUsers() {
        return users.size();
    }

    // Вывод всех книг
    public void displayAllBooks() {
        System.out.println("\n=== Все книги ===");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Вывод всех пользователей
    public void displayAllUsers() {
        System.out.println("\n=== Все читатели ===");
        for (User user : users) {
            System.out.println(user);
        }
    }

    // Вывод статистики
    public void displayStatistics() {
        System.out.println("\n=== Статистика библиотеки ===");
        System.out.println("Всего книг: " + getTotalBooks());
        System.out.println("Доступно: " + getAvailableBooks());
        System.out.println("Арендовано: " + getCheckedOutBooks());
        System.out.println("Всего читателей: " + getTotalUsers());
    }
}
