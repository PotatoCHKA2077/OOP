package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BoldTest {

    @Test
    void shouldFormatTextAsBold() {
        assertEquals("**Hello**", new Bold("Hello").toMarkdown());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Bold first = new Bold("Hello");
        Bold second = new Bold("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(new Bold("Hello"), new Bold("World"));
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(NullPointerException.class, () -> new Bold(null));
    }
}
