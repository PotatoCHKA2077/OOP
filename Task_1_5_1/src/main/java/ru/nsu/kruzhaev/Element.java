
package ru.nsu.kruzhaev;

/**
 * Абстрактный класс Markdown-элемента.
 */
public abstract class Element {

    /**
     * Преобразует элемент в Markdown представление.
     *
     * @return Markdown представление.
     */
    public abstract String toMarkdown();

    /**
     * Сравнивает содержимое двух элементов одного типа.
     *
     * @param other элемент для сравнения.
     * @return результат для сравнения.
     */
    protected abstract boolean contentEquals(Element other);

    /**
     * Возвращает хеш код содержимого элемента.
     *
     * @return хеш код.
     */
    protected abstract int contentHashCode();

    /**
     * Сравнивает два объекта.
     *
     * @param obj объект для сравнения.
     * @return результат сравнения.
     */
    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return contentEquals((Element) obj);
    }

    /**
     * Возвращает хеш код объекта.
     *
     * @return хеш код объекта.
     */
    @Override
    public final int hashCode() {
        return 31 * getClass().hashCode() + contentHashCode();
    }

    /**
     * Возвращает строковое представление объекта.
     *
     * @return строковое представление объекта.
     */
    @Override
    public final String toString() {
        return toMarkdown();
    }
}
