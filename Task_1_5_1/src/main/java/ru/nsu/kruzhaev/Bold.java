package ru.nsu.kruzhaev;

/**
 * Жирный текст.
 */
public class Bold extends Text {
    /**
     * Конструктор класса.
     *
     * @param content текст
     */
    public Bold(String content) {
        super(content);
    }

    /**
     * Преобразует текст в жирное начертание Markdown.
     *
     * @return строка Markdown.
     */
    @Override
    public String toMarkdown() {
        return "**" + getContent() + "**";
    }
}

