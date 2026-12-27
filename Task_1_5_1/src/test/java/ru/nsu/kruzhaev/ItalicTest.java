package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ItalicTest {

    @Test
    void shouldFormatTextAsItalic() {
        assertEquals("*Hello*", new Italic("Hello").toMarkdown());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Italic first = new Italic("Hello");
        Italic second = new Italic("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(new Italic("Hello"), new Italic("World"));
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(NullPointerException.class, () -> new Italic(null));
    }
}
