package org.Neo;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        IO.println("Задание 1: Реализовать собственный аналог HashSet с двумя методами (вставить и удалить) и" +
                " аналог ArrayList/LinkedList" +
                " (листы на выбор, но должны быть основные методы add, get, remove, addAll)");

        IO.println("Задание 1 выполнено!");

        IO.println("Задание 2:");

        List<Student> students = Arrays.asList(
                new Student("Артур", Arrays.asList(
                        new Book("Книга 1", 1995, 444),
                        new Book("Книга 2", 1997, 555),
                        new Book("Книга 3", 2008, 222),
                        new Book("Книга 4", 2020, 333),
                        new Book("Книга 5", 1991, 111)
                )),
                new Student("Иван", Arrays.asList(
                        new Book("Книга 6", 1997, 500),
                        new Book("Книга 7", 1998, 600),
                        new Book("Книга 8", 1999, 300),
                        new Book("Книга 9", 2000, 200),
                        new Book("Книга 10", 2001, 100)
                ))
        );
        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted((x1, x2) -> Integer.compare(x1.getSheets(), x2.getSheets()))
                .filter(book -> book.getYear() > 2000)
                .distinct()
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска книги:" + year),
                        () -> System.out.println("Книга не найдена")
                );
        }
    }
