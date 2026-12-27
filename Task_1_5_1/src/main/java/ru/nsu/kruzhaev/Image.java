package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Изображение.
 */
public class Image extends Element {

    private final String altText;
    private final String url;

    /**
     * Конструктор класса.
     *
     * @param altText альтернативный текст.
     * @param url ссылка на изображение.
     */
    public Image(String altText, String url) {
        this.altText = Objects.requireNonNull(altText);
        this.url = Objects.requireNonNull(url);
    }

    /**
     * Преобразует изображение в Markdown.
     *
     * @return Markdown ссылка на изображение.
     */
    @Override
    public String toMarkdown() {
        return "![" + altText + "](" + url + ")";
    }

    /**
     * Сравнивает альтернативный текст и адрес изображений.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Image image = (Image) other;

        return altText.equals(image.altText)
                && url.equals(image.url);
    }

    /**
     * Вычисляет хеш-код альтернативного текста и адреса.
     *
     * @return хеш-код альтернативного текста и адреса.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(altText, url);
    }
}

