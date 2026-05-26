package org.example.genFakeData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Класс Person для хранения данных о человеке
 */
class Person {
    private final String name;
    private final String id;
    private final int age;

    public Person(String name, String id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Age: " + age;
    }
}

public class FakeDataProcessor {
    public static void main(String[] args) {
        // Путь к файлу. Убедитесь, что файл находится в корне проекта или укажите полный путь.
        String fileName = "fake_data.txt";

        // Шаг 1: Чтение данных из файла
        // Используем try-with-resources для автоматического управления ресурсами (хотя Files.readAllLines сам закрывает файл)
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));

            // Шаги 2, 3, 5: Парсинг, Валидация и Создание объектов
            // Регулярное выражение для валидации ID: \d{3}-\d{2}-\d{4}
            // Это соответствует формату XXX-XX-XXXX
            String idRegex = "\\d{3}-\\d{2}-\\d{4}";

            List<Person> validPeople = lines.stream()
                    // Пропускаем пустые строки
                    .filter(line -> !line.trim().isEmpty())
                    // Парсинг: разбиваем строку по запятой
                    .map(line -> line.split(","))
                    // Проверка: массив должен содержать ровно 3 элемента (Имя, ID, Возраст)
                    .filter(parts -> parts.length == 3)
                    .map(parts -> new String[]{
                            parts[0].trim(), // Name
                            parts[1].trim(), // ID
                            parts[2].trim()  // Age
                    })
                    // Валидация ID: проверка по регулярному выражению
                    .filter(parts -> parts[1].matches(idRegex))
                    // Валидация Возраста: проверка, что это число и не равно 0
                    .filter(parts -> {
                        try {
                            int age = Integer.parseInt(parts[2]);
                            return age > 0;
                        } catch (NumberFormatException e) {
                            return false;
                        }
                    })
                    // Создание объекта Person (только для валидных данных)
                    .map(parts -> new Person(parts[0], parts[1], Integer.parseInt(parts[2])))
                    .collect(Collectors.toList());

            // Шаг 6: Вывод результатов с использованием Stream API

            // a. Все люди
            System.out.println("--- a. Список всех валидных людей ---");
            validPeople.forEach(System.out::println);
            System.out.println("Всего валидных записей: " + validPeople.size());
            System.out.println();

            // b. Люди старше 30 лет
            System.out.println("--- b. Люди старше 30 лет ---");
            List<Person> olderThan30 = validPeople.stream()
                    .filter(person -> person.getAge() > 30)
                    .collect(Collectors.toList());

            olderThan30.forEach(System.out::println);
            System.out.println("Всего найдено: " + olderThan30.size());
            System.out.println();

            // c. Люди с длинными именами (3 и более слов)
            System.out.println("--- c. Люди с длинными именами (3+ слова) ---");
            List<Person> longNames = validPeople.stream()
                    .filter(person -> {
                        // Разбиваем имя по пробелам и считаем количество частей
                        String[] nameParts = person.getName().split("\\s+");
                        return nameParts.length >= 3;
                    })
                    .collect(Collectors.toList());

            longNames.forEach(System.out::println);
            System.out.println("Всего найдено: " + longNames.size());

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Произошла непредвиденная ошибка: " + e.getMessage());
        }
    }
}
