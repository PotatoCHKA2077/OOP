package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeadingTest {

    @Test
    void shouldFormatHeading() {
        assertEquals("### Hello",
                new Heading(3, "Hello").toMarkdown());
    }

    @Test
    void shouldSupportMinimumLevel() {
        assertEquals("# Title",
                new Heading(1, "Title").toMarkdown());
    }

    @Test
    void shouldSupportMaximumLevel() {
        assertEquals("###### Title",
                new Heading(6, "Title").toMarkdown());
    }

    @Test
    void shouldRejectLevelBelowMinimum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Heading(0, "Title")
        );
    }

    @Test
    void shouldRejectLevelAboveMaximum() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Heading(7, "Title")
        );
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        Heading first = new Heading(2, "Title");
        Heading second = new Heading(2, "Title");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenLevelsAreDifferent() {
        assertNotEquals(
                new Heading(1, "Title"),
                new Heading(2, "Title")
        );
    }

    @Test
    void shouldRejectNullContent() {
        assertThrows(
                NullPointerException.class,
                () -> new Heading(1, null)
        );
    }
}

