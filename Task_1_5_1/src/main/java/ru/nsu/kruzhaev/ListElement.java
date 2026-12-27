package ru.nsu.kruzhaev;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Markdown-список, содержащий другие элементы.
 */
public class ListElement extends Element {
    /**
     * Типы списков.
     */
    public enum ListType {
        ORDERED,
        UNORDERED
    }

    private final List<Element> elements;
    private final ListType type;
    private final int start;

    /**
     * Конструктор с начальным номером 1.
     *
     * @param elements элементы списка.
     * @param type тип списка.
     */
    public ListElement(List<? extends Element> elements, ListType type) {
        this(elements, type, 1);
    }

    /**
     * Конструктор с произвольным начальным номером.
     *
     * @param elements элементы списка.
     * @param type тип списка.
     * @param start начальный номер списка.
     */
    public ListElement(List<? extends Element> elements, ListType type, int start) {
        Objects.requireNonNull(elements);
        this.type = Objects.requireNonNull(type);

        if (start < 1) {
            throw new IllegalArgumentException(
                    "Начальный номер списка должен быть положительным"
            );
        }

        this.elements = List.copyOf(elements);
        this.start = start;
    }

    /**
     * Возвращает список элементов.
     *
     * @return список элементов.
     */
    public List<Element> getElements() {
        return elements;
    }

    /**
     * Преобразует список в Markdown представление.
     *
     * @return Markdown список.
     */
    @Override
    public String toMarkdown() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < elements.size(); i++) {
            if (i > 0) {
                result.append("\n");
            }

            Element element = elements.get(i);

            String prefix = type == ListType.ORDERED
                    ? (start + i) + ". "
                    : "- ";

            String[] lines = element.toMarkdown().split("\n", -1);

            result.append(prefix).append(lines[0]);

            for (int j = 1; j < lines.length; j++) {
                result.append("\n  ").append(lines[j]);
            }
        }

        return result.toString();
    }

    /**
     * Сравнивает содержимое списков.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        ListElement list = (ListElement) other;

        return elements.equals(list.elements)
                && type == list.type
                && start == list.start;
    }

    /**
     * Вычисляет хеш-код элементов, типа и начального номера.
     *
     * @return хеш-код элементов, типа и начального номера.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(elements, type, start);
    }

    /**
     * Составитель Markdown-списка.
     */
    public static class Builder {
        private final List<Element> elements = new ArrayList<>();
        private ListType type = ListType.UNORDERED;
        private int start = 1;

        /**
         * Устанавливает тип списка.
         *
         * @param type тип списка.
         * @return текущее состояние составителя.
         */
        public Builder withType(ListType type) {
            this.type = Objects.requireNonNull(type);
            return this;
        }

        /**
         * Устанавливает начальный номер нумерованного списка.
         *
         * @param start Начальный номер списка.
         * @return текущее состояние составителя.
         */
        public Builder withStart(int start) {
            if (start < 1) {
                throw new IllegalArgumentException(
                        "Начальный номер списка должен быть положительным"
                );
            }

            this.start = start;
            return this;
        }

        /**
         * Добавляет один элемент списка.
         *
         * @param element элемент для добавления.
         * @return текущее состояние составителя.
         */
        public Builder addElement(Element element) {
            elements.add(Objects.requireNonNull(element));
            return this;
        }

        /**
         * Добавляет несколько элементов списка.
         *
         * @param elements Элементы для добавления.
         * @return текущее состояние составителя.
         */
        public Builder addElements(Element... elements) {
            Objects.requireNonNull(elements);

            for (Element element : elements) {
                addElement(element);
            }

            return this;
        }

        /**
         * Создаёт список с заданными параметрами.
         *
         * @return Объект со списком.
         */
        public ListElement build() {
            return new ListElement(elements, type, start);
        }
    }
}

