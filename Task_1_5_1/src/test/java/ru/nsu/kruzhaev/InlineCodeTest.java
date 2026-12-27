package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class InlineCodeTest {

    @Test
    void shouldFormatTextAsInlineCode() {
        assertEquals("`System.out.println()`",
                new InlineCode("System.out.println()").toMarkdown());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        InlineCode first = new InlineCode("code");
        InlineCode second = new InlineCode("code");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(new InlineCode("one"), new InlineCode("two"));
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(NullPointerException.class, () -> new InlineCode(null));
    }
}

