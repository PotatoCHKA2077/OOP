package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StrikethroughTest {

    @Test
    void shouldFormatTextAsStrikethrough() {
        assertEquals("~~Hello~~",
                new Strikethrough("Hello").toMarkdown());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Strikethrough first = new Strikethrough("Hello");
        Strikethrough second = new Strikethrough("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(
                new Strikethrough("Hello"),
                new Strikethrough("World")
        );
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(
                NullPointerException.class,
                () -> new Strikethrough(null)
        );
    }
}
