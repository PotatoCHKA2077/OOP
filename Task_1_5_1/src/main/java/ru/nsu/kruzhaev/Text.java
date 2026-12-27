package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Текст.
 */
public class Text extends Element {

    private final String content;

    /**
     * Конструктор класса.
     *
     * @param content содержимое текста.
     */
    public Text(String content) {
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Возвращает содержимое текста.
     *
     * @return содержимое текста.
     */
    public String getContent() {
        return content;
    }

    /**
     * Преобразует текст в Markdown.
     *
     * @return строка Markdown.
     */
    @Override
    public String toMarkdown() {
        return content;
    }

    /**
     * Сравнивает содержимое двух элементов одного типа.
     *
     * @param other элемент для сравнения.
     * @return результат для сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Text text = (Text) other;
        return content.equals(text.content);
    }

    /**
     * Возвращает хеш код содержимого элемента.
     *
     * @return хеш код.
     */
    @Override
    protected int contentHashCode() {
        return content.hashCode();
    }
}
