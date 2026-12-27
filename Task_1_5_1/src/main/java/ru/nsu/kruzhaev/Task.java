package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Задача.
 */
public class Task extends Element {

    private final String description;
    private final boolean completed;

    /**
     * Конструктор класса.
     *
     * @param description Описание задачи.
     * @param completed степень выполнения.
     */
    public Task(String description, boolean completed) {
        this.description = Objects.requireNonNull(description);
        this.completed = completed;
    }

    /**
     * Преобразует задачу в Markdown.
     *
     * @return Markdown задача.
     */
    @Override
    public String toMarkdown() {
        String checkbox = completed ? "[x]" : "[ ]";

        return checkbox + " " + description;
    }

    /**
     * Сравнивает описание и состояние двух задач.
     *
     * @param other элемент для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        Task task = (Task) other;

        return description.equals(task.description)
                && completed == task.completed;
    }

    /**
     * Вычисляет хеш-код описания и состояния задачи.
     *
     * @return хеш-код описания и состояния задачи.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(description, completed);
    }
}

