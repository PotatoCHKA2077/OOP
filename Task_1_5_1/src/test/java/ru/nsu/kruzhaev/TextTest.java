package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void shouldReturnOriginalContent() {
        Text text = new Text("Hello, Markdown!");

        assertEquals("Hello, Markdown!", text.toMarkdown());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Text first = new Text("Hello");
        Text second = new Text("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(new Text("Hello"), new Text("World"));
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(new Text("Hello"), null);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Text("Hello"), new Bold("Hello"));
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(NullPointerException.class, () -> new Text(null));
    }

    @Test
    void toStringShouldReturnMarkdown() {
        Text text = new Text("Hello");

        assertEquals(text.toMarkdown(), text.toString());
    }
}
