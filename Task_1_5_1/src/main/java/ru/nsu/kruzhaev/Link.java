package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Ссылка.
 */
public class Link extends Element {

    private final String text;
    private final String url;

    /**
     * Конструктор класса.
     *
     * @param text Текст для обозначения ссылки.
     * @param url ссылка.
     */
    public Link(String text, String url) {
        this.text = Objects.requireNonNull(text);
        this.url = Objects.requireNonNull(url);
    }

    /**
     * Возвращает текст ссылки.
     *
     * @return текст ссылки.
     */
    public String getText() {
        return text;
    }

    /**
     * Преобразует ссылку в Markdown.
     *
     * @return строка Markdown.
     */
    @Override
    public String toMarkdown() {
        return "[" + text + "](" + url + ")";
    }

    /**
     * Сравнивает текст и адрес двух ссылок.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Link link = (Link) other;

        return text.equals(link.text)
                && url.equals(link.url);
    }

    /**
     * Вычисляет хеш-код текста и адреса ссылки.
     *
     * @return хеш-код текста и адреса ссылки.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(text, url);
    }
}

