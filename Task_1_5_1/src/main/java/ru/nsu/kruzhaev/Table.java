package ru.nsu.kruzhaev;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Таблица.
 */
public class Table extends Element {
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    private final List<String> headers;
    private final List<List<Element>> rows;
    private final List<Alignment> alignments;

    /**
     * Конструктор класса.
     *
     * @param headers заголовки.
     * @param rows строки.
     * @param alignments выравнивания.
     */
    private Table(List<String> headers, List<List<Element>> rows, List<Alignment> alignments) {
        this.headers = List.copyOf(headers);

        this.rows = rows.stream()
                .map(List::copyOf)
                .toList();

        this.alignments = List.copyOf(alignments);
    }

    /**
     * Возвращает заголовки.
     *
     * @return список с заголовками.
     */
    public List<String> getHeaders() {
        return headers;
    }

    /**
     * Возвращает строки.
     *
     * @return список со строками.
     */
    public List<List<Element>> getRows() {
        return rows;
    }

    /**
     * Возвращает выравнивания.
     *
     * @return список с выравниваниями.
     */
    public List<Alignment> getAlignments() {
        return alignments;
    }


    /**
     * Преобразует таблицу в Markdown.
     *
     * @return Markdown таблица.
     */
    @Override
    public String toMarkdown() {
        StringBuilder result = new StringBuilder();

        // Формируем строку заголовков
        result.append(formatRow(
                headers.stream()
                        .map(Text::new)
                        .map(Element.class::cast)
                        .toList()
        ));

        result.append("\n");

        // Формируем строку выравнивания
        List<String> separators = alignments.stream()
                .map(this::formatAlignment)
                .toList();

        result.append(formatStringRow(separators));

        // Формируем строки таблицы
        for (List<Element> row : rows) {
            result.append("\n");
            result.append(formatRow(row));
        }

        return result.toString();
    }

    /**
     * Формирует строку разделителей с учётом выравнивания.
     *
     * @param alignment вид выравнивания.
     * @return выровненная строка.
     */
    private String formatAlignment(Alignment alignment) {
        return switch (alignment) {
            case LEFT -> ":---";
            case CENTER -> ":---:";
            case RIGHT -> "---:";
        };
    }

    /**
     * Формирует строку таблицы из Markdown-элементов.
     *
     * @param row список строк.
     * @return строка таблицы.
     */
    private String formatRow(List<? extends Element> row) {
        List<String> cells = row.stream()
                .map(Element::toMarkdown)
                .map(this::escapeCell)
                .toList();

        return formatStringRow(cells);
    }

    /**
     * Формирует строку таблицы из строковых значений.
     *
     * @param cells список ячеек.
     * @return сорока.
     */
    private String formatStringRow(List<String> cells) {
        return "| " + String.join(" | ", cells) + " |";
    }

    /**
     * Экранирует символы, которые могут нарушить структуру таблицы.
     *
     * @param content содержимое таблицы.
     * @return изменённая таблица.
     */
    private String escapeCell(String content) {
        return content
                .replace("\\", "\\\\")
                .replace("|", "\\|")
                .replace("\n", "<br>");
    }

    /**
     * Сравнивает заголовки, строки и выравнивание таблиц.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Table table = (Table) other;

        return headers.equals(table.headers)
                && rows.equals(table.rows)
                && alignments.equals(table.alignments);
    }

    /**
     * Вычисляет хеш-код содержимого таблицы.
     *
     * @return хеш-код содержимого таблицы.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(headers, rows, alignments);
    }


    /**
     * Построитель таблицы.
     */
    public static class Builder {

        private List<String> headers = new ArrayList<>();
        private List<List<Element>> rows = new ArrayList<>();
        private List<Alignment> alignments = new ArrayList<>();

        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Устанавливает заголовки столбцов.
         *
         * @param headers заголовки.
         * @return текущее состояние составителя.
         */
        public Builder withHeaders(String... headers) {
            Objects.requireNonNull(headers);

            this.headers = List.of(headers);
            return this;
        }

        /**
         * Устанавливает выравнивание столбцов.
         *
         * @param alignments выравнивания.
         * @return текущее состояние составителя.
         */
        public Builder withAlignments(Alignment... alignments) {
            Objects.requireNonNull(alignments);

            this.alignments = List.of(alignments);
            return this;
        }

        /**
         * Устанавливает максимальное количество строк.
         *
         * @param rowLimit максимальное количество строк
         * @return текущее состояние составителя.
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 0) {
                throw new IllegalArgumentException(
                        "Ограничение строк не может быть отрицательным"
                );
            }

            this.rowLimit = rowLimit;
            return this;
        }

        /**
         * Добавляет строку из Markdown-элементов.
         *
         * @param elements Markdown-элементы.
         * @return текущее состояние составителя.
         */
        public Builder addRow(Element... elements) {
            Objects.requireNonNull(elements);

            if (rows.size() < rowLimit) {
                rows.add(List.of(elements));
            }

            return this;
        }

        /**
         * Добавляет строку из обычных текстовых значений.
         *
         * @param values текстовые значения.
         * @return текущее состояние составителя.
         */
        public Builder addRow(String... values) {
            Objects.requireNonNull(values);

            Element[] elements = new Element[values.length];

            for (int i = 0; i < values.length; i++) {
                elements[i] = new Text(values[i]);
            }

            return addRow(elements);
        }

        /**
         * Проверяет данные и создаёт готовую таблицу.
         *
         * @return Markdown таблица.
         */
        public Table build() {
            if (headers.isEmpty()) {
                throw new IllegalStateException(
                        "У таблицы должны быть заголовки"
                );
            }

            // Проверяем количество столбцов
            for (List<Element> row : rows) {
                if (row.size() != headers.size()) {
                    throw new IllegalStateException(
                            "Количество ячеек не совпадает " +
                                    "с количеством столбцов"
                    );
                }
            }

            // Если выравнивание не задано, используем LEFT
            if (alignments.isEmpty()) {
                alignments = new ArrayList<>(
                        java.util.Collections.nCopies(
                                headers.size(),
                                Alignment.LEFT
                        )
                );
            }

            if (alignments.size() != headers.size()) {
                throw new IllegalStateException(
                        "Количество выравниваний не совпадает " +
                                "с количеством столбцов"
                );
            }

            return new Table(headers, rows, alignments);
        }
    }
}

