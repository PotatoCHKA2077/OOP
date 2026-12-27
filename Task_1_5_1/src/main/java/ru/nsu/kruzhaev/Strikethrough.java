package ru.nsu.kruzhaev;

/**
 * Перечеркнутый текст.
 */
public class Strikethrough extends Text {
    /**
     * Конструктор класса.
     *
     * @param content содержимое текста.
     */
    public Strikethrough(String content) {
        super(content);
    }

    /**
     * Преобразует текст в зачёркнутое начертание Markdown.
     *
     * @return зачёркнутое начертание Markdown.
     */
    @Override
    public String toMarkdown() {
        return "~~" + getContent() + "~~";
    }
}

