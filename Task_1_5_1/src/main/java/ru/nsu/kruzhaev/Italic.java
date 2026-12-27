package ru.nsu.kruzhaev;

/**
 * Курсив.
 */
public class Italic extends Text {
    /**
     * Конструктор класса.
     *
     * @param content содержимое текста.
     */
    public Italic(String content) {
        super(content);
    }

    /**
     * Преобразует текст в курсивное начертание Markdown.
     *
     * @return курсивное начертание Markdown.
     */
    @Override
    public String toMarkdown() {
        return "*" + getContent() + "*";
    }
}
