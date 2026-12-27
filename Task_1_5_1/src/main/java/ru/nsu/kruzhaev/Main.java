package ru.nsu.kruzhaev;

public class Main {

    public static void main(String[] args) {

        Table table = new Table.Builder()
                .withHeaders("Название", "Описание", "Статус")
                .withAlignments(
                        Table.Alignment.LEFT,
                        Table.Alignment.CENTER,
                        Table.Alignment.RIGHT
                )
                .withRowLimit(5)

                .addRow(
                        new Bold("Java"),
                        new Text("Язык программирования"),
                        new Italic("Изучается")
                )

                .addRow(
                        new Text("Markdown"),
                        new Text("Язык разметки"),
                        new Bold("Изучен")
                )

                .addRow(
                        new Link("GitHub", "https://github.com"),
                        new Text("Хостинг репозиториев"),
                        new Text("Используется")
                )

                .build();

        System.out.println(table);

        Table first = new Table.Builder()
                .withHeaders("Name", "Age")
                .addRow("Ivan", "20")
                .build();

        Table second = new Table.Builder()
                .withHeaders("Name", "Age")
                .addRow("Ivan", "20")
                .build();

        Table third = new Table.Builder()
                .withHeaders("Name", "Age")
                .addRow("Alex", "21")
                .build();

        System.out.println(first.equals(second)); // true
        System.out.println(first.equals(third));  // false

        System.out.println(
                first.hashCode() == second.hashCode()
        ); // true // true
    }
}
