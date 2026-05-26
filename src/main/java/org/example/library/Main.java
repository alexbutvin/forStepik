package org.example.library;

import java.util.List;

// Главный класс с методом main
public class Main {
    public static void main(String[] args) {
        // Создание библиотеки
        Library library = getLibrary();

        // 1. Все книги
        library.displayAllBooks();

        // 2. Все пользователи
        library.displayAllUsers();

        // 3. Проверка доступности книги
        System.out.println("\n=== Проверка доступности ===");
        System.out.println("Книга 'Война и мир' доступна: " + library.isBookAvailable("0001"));

        // 4. Выдача книги пользователю
        System.out.println("\n=== Выдача книг ===");
        boolean lent1 = library.checkOutBook("0001", "0001"); // Война и мир
        boolean lent2 = library.checkOutBook("0002", "0002"); // Алгоритмы
        System.out.println("'Война и мир' -> Иван Иванов " + (lent1 ? "успешно" : "ошибка"));
        System.out.println("'Основы теории вероятностей' -> Петр Петров " + (lent2 ? "успешно" : "ошибка"));

        // 5. Проверка доступности после выдачи
        System.out.println("\n=== После выдачи ===");
        System.out.println("Книга 'Война и мир' доступна: " + (library.isBookAvailable("0001") ? "Да" : "Нет"));

        // 6. Поиск книг по названию
        System.out.println("\n=== Поиск по названию 'Война и мир' ===");
        List<Book> foundByTitle = library.findBooksByTitle("Война и мир");
        for (Book b : foundByTitle) {
            System.out.println(b);
        }

        // 7. Поиск книг по автору
        System.out.println("\n=== Поиск по автору 'Пушкин' ===");
        List<Book> foundByAuthor = library.findBooksByAuthor("Пушкин");
        for (Book b : foundByAuthor) {
            System.out.println(b);
        }

        // 8. Возврат книги
        System.out.println("\n=== Возврат книги ===");
        boolean returned = library.returnBook("0001", "0001");
        System.out.println("'Война и мир': <- Иван Иванов " + (returned ? "успешно" : "ошибка"));

        // 9. Статистика
        library.displayStatistics();

        // 10. Проверка состояния после возврата
        System.out.println("\n=== Состояние после возврата ===");
        library.displayAllBooks();
    }

    private static Library getLibrary() {
        Library library = new Library();

        // Создание книг
        Book book1 = new FictionBook("0001", "Война и мир", "Л.Н. Толстой");
        Book book2 = new Textbook("0002", "Основы теории вероятностей", "В.Е.Гмурман");
        Book book3 = new ReferenceBook("0003", "Справочник грибов Дальнего Востока", "И.И. Иванов");
        Book book4 = new FictionBook("0004", "Мартин Иден", "Дж. Лондон");
        Book book5 = new Textbook("0005", "Дифференциальные уравнени", "Е.Б. Суляндзига");

        // Добавление книг в библиотеку
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);

        // Создание пользователей
        User user1 = new User("Иван Иванов", "0001");
        User user2 = new User("Петр Петров", "0002");
        User user3 = new User("Марина Маринина", "0003");

        // Добавление пользователей в библиотеку
        library.addUser(user1);
        library.addUser(user2);
        library.addUser(user3);
        return library;
    }
}
