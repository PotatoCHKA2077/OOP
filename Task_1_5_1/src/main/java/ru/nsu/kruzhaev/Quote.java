package ru.nsu.kruzhaev;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Цитата, состоящая из одного или нескольких Markdown-элементов.
 */
public class Quote extends Element {
    private final List<Element> elements;

    /**
     * Конструктор класса.
     *
     * @param elements Markdown-элементы.
     */
    public Quote(List<? extends Element> elements) {
        Objects.requireNonNull(elements, "Список элементов не может быть null");
        this.elements = List.copyOf(elements);
    }

    /**
     * Возвращает Markdown-элементы.
     *
     * @return Markdown-элементы.
     */
    public List<Element> getElements() {
        return elements;
    }

    /**
     * Преобразует цитату в Markdown представление.
     *
     * @return Markdown представление цитаты.
     */
    @Override
    public String toMarkdown() {
        return elements.stream()
                .map(Element::toMarkdown)
                .map(this::formatQuote)
                .collect(java.util.stream.Collectors.joining("\n"));
    }

    /**
     * Добавляет префикс цитаты к каждой строке элемента.
     *
     * @param content строка цитаты.
     * @return строка цитаты с префиксом.
     */
    private String formatQuote(String content) {
        return content.lines()
                .map(line -> "> " + line)
                .collect(java.util.stream.Collectors.joining("\n"));
    }

    /**
     * Сравнивает содержимое двух элементов одного типа.
     *
     * @param other элемент для сравнения.
     * @return результат для сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        return elements.equals(((Quote) other).elements);
    }

    /**
     * Возвращает хеш код элементов.
     *
     * @return хеш код.
     */
    @Override
    protected int contentHashCode() {
        return elements.hashCode();
    }

    /**
     * Составитель цитаты.
     */
    public static class Builder {
        private final List<Element> elements = new ArrayList<>();

        /**
         * Добавляет один элемент в цитату.
         *
         * @param element элемент для добавления.
         * @return текущее состояние составителя.
         */
        public Builder addElement(Element element) {
            elements.add(Objects.requireNonNull(element));
            return this;
        }

        /**
         * Добавляет несколько элементов в цитату.
         *
         * @param elements элементы для добавления.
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
         * Создаёт цитату из добавленных элементов.
         *
         * @return цитата.
         */
        public Quote build() {
            return new Quote(elements);
        }
    }
}

