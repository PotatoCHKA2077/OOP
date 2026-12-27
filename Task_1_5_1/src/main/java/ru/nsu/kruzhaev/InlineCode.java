package ru.nsu.kruzhaev;

/**
 * Однострочный код.
 */
public class InlineCode extends Text {
    /**
     * Конструктор класса.
     * @param content содержимое текста.
     */
    public InlineCode(String content) {
        super(content);
    }

    /**
     * Преобразует текст в однострочный блок кода Markdown.
     */
    @Override
    public String toMarkdown() {
        return "`" + getContent() + "`";
    }
}

