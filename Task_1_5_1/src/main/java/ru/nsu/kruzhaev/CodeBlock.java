package ru.nsu.kruzhaev;

import java.util.Objects;

/**
 * Многострочный блок исходного кода.
 */
public class CodeBlock extends Element {
    private final String code;
    private final String language;

    /**
     * Конструктор класса.
     *
     * @param code Содержимое блока.
     * @param language Язык программирования.
     */
    public CodeBlock(String code, String language) {
        this.code = Objects.requireNonNull(code);
        this.language = Objects.requireNonNull(language);

        if (language.contains("\n") || language.contains("\r")) {
            throw new IllegalArgumentException(
                    "Название языка не должно содержать переносы строк"
            );
        }
    }

    /**
     * Преобразует блок кода Markdown.
     *
     * @return Markdown с кодом.
     */
    @Override
    public String toMarkdown() {
        int maxBackticks = 0;
        int currentBackticks = 0;

        for (char c : code.toCharArray()) {
            if (c == '`') {
                currentBackticks++;
                maxBackticks = Math.max(maxBackticks, currentBackticks);
            } else {
                currentBackticks = 0;
            }
        }

        String fence = "`".repeat(Math.max(3, maxBackticks + 1));

        return fence + language + "\n"
                + code
                + (code.endsWith("\n") ? "" : "\n")
                + fence;
    }

    /**
     * Сравнивает содержимое.
     *
     * @param other Другой элемент, для сравнения.
     * @return результат сравнения.
     */
    @Override
    protected boolean contentEquals(Element other) {
        CodeBlock block = (CodeBlock) other;

        return code.equals(block.code)
                && language.equals(block.language);
    }

    /**
     * Вычисляет хеш объекта.
     *
     * @return хеш объекта.
     */
    @Override
    protected int contentHashCode() {
        return Objects.hash(code, language);
    }

    /**
     * Составитель блока кода.
     */
    public static class Builder {
        private String code;
        private String language = "";

        /**
         * Устанавливает содержимое блока кода.
         *
         * @param code содержимое для блока кода.
         * @return содержимое блока кода.
         */
        public Builder withCode(String code) {
            this.code = Objects.requireNonNull(code);
            return this;
        }

        /**
         * Устанавливает язык программирования.
         *
         * @param language Устанавливаемый язык.
         * @return установленный язык.
         */
        public Builder withLanguage(String language) {
            this.language = Objects.requireNonNull(language);
            return this;
        }

        /**
         * Создаёт блок кода.
         *
         * @return Объект блока с кодом.
         */
        public CodeBlock build() {
            if (code == null) {
                throw new IllegalStateException(
                        "Необходимо указать содержимое блока кода"
                );
            }

            return new CodeBlock(code, language);
        }
    }
}

