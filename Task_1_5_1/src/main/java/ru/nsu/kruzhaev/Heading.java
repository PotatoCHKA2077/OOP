package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Заголовок.
 */
public class Heading extends Element {

    private final int level;
    private final String content;

    /**
     * Конструктор класса.
     *
     * @param level уровень заголовка.
     * @param content содержимое заголовка.
     */
    public Heading(int level, String content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException(
                    "Уровень заголовка должен быть от 1 до 6"
            );
        }

        this.level = level;
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Преобразует заголовок в Markdown.
     *
     * @return заголовок в Markdown
     */
    @Override
    public String toMarkdown() {
        return "#".repeat(level) + " " + content;
    }

    /**
     * Сравнивает уровень и содержимое заголовков.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Heading heading = (Heading) other;

        return level == heading.level
                && content.equals(heading.content);
    }

    /**
     * Вычисляет хеш-код уровня и содержимого заголовка.
     *
     * @return хеш-код уровня и содержимого заголовка.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(level, content);
    }
}

