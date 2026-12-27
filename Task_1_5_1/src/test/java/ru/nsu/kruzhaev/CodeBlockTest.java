package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void shouldFormatCodeBlock() {
        CodeBlock block = new CodeBlock(
                "System.out.println(\"Hello\");",
                "java"
        );

        assertEquals(
                "```java\nSystem.out.println(\"Hello\");\n```",
                block.toMarkdown()
        );
    }

    @Test
    void shouldSupportEmptyLanguage() {
        CodeBlock block = new CodeBlock("some code", "");

        assertEquals(
                "```\nsome code\n```",
                block.toMarkdown()
        );
    }

    @Test
    void shouldPreserveTrailingNewline() {
        CodeBlock block = new CodeBlock("first\nsecond\n", "text");

        assertEquals(
                "```text\nfirst\nsecond\n```",
                block.toMarkdown()
        );
    }

    @Test
    void shouldUseLongerFenceWhenCodeContainsBackticks() {
        CodeBlock block = new CodeBlock("value = ```code```;", "text");

        assertEquals(
                "````text\n" +
                        "value = ```code```;\n" +
                        "````",
                block.toMarkdown()
        );
    }

    @Test
    void shouldRejectNullCode() {
        assertThrows(
                NullPointerException.class,
                () -> new CodeBlock(null, "java")
        );
    }

    @Test
    void shouldRejectNullLanguage() {
        assertThrows(
                NullPointerException.class,
                () -> new CodeBlock("code", null)
        );
    }

    @Test
    void shouldRejectLanguageWithNewline() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock("code", "java\npython")
        );
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        CodeBlock first = new CodeBlock("code", "java");
        CodeBlock second = new CodeBlock("code", "java");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenCodeIsDifferent() {
        assertNotEquals(
                new CodeBlock("first", "java"),
                new CodeBlock("second", "java")
        );
    }

    @Test
    void shouldNotBeEqualWhenLanguageIsDifferent() {
        assertNotEquals(
                new CodeBlock("code", "java"),
                new CodeBlock("code", "python")
        );
    }

    @Test
    void builderShouldCreateCodeBlock() {
        CodeBlock block = new CodeBlock.Builder()
                .withLanguage("java")
                .withCode("System.out.println(\"Hello\");")
                .build();

        assertEquals(
                "```java\nSystem.out.println(\"Hello\");\n```",
                block.toMarkdown()
        );
    }

    @Test
    void builderShouldAllowEmptyLanguage() {
        CodeBlock block = new CodeBlock.Builder()
                .withCode("code")
                .build();

        assertEquals(
                "```\ncode\n```",
                block.toMarkdown()
        );
    }

    @Test
    void builderShouldRequireCode() {
        CodeBlock.Builder builder = new CodeBlock.Builder();

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void builderShouldRejectNullCode() {
        CodeBlock.Builder builder = new CodeBlock.Builder();

        assertThrows(
                NullPointerException.class,
                () -> builder.withCode(null)
        );
    }
}
