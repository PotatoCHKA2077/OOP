package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void shouldFormatImage() {
        Image image = new Image("Logo", "logo.png");

        assertEquals("![Logo](logo.png)", image.toMarkdown());
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        Image first = new Image("Logo", "logo.png");
        Image second = new Image("Logo", "logo.png");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenAltTextIsDifferent() {
        assertNotEquals(
                new Image("Logo", "logo.png"),
                new Image("Icon", "logo.png")
        );
    }

    @Test
    void shouldNotBeEqualWhenUrlIsDifferent() {
        assertNotEquals(
                new Image("Logo", "logo.png"),
                new Image("Logo", "icon.png")
        );
    }

    @Test
    void shouldRejectNullAltText() {
        assertThrows(
                NullPointerException.class,
                () -> new Image(null, "logo.png")
        );
    }

    @Test
    void shouldRejectNullUrl() {
        assertThrows(
                NullPointerException.class,
                () -> new Image("Logo", null)
        );
    }
}

