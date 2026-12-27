package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void shouldFormatLink() {
        Link link = new Link("GitHub", "https://github.com");

        assertEquals(
                "[GitHub](https://github.com)",
                link.toMarkdown()
        );
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        Link first = new Link("GitHub", "https://github.com");
        Link second = new Link("GitHub", "https://github.com");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenTextIsDifferent() {
        assertNotEquals(
                new Link("GitHub", "https://github.com"),
                new Link("GitLab", "https://github.com")
        );
    }

    @Test
    void shouldNotBeEqualWhenUrlIsDifferent() {
        assertNotEquals(
                new Link("GitHub", "https://github.com"),
                new Link("GitHub", "https://gitlab.com")
        );
    }

    @Test
    void shouldRejectNullText() {
        assertThrows(
                NullPointerException.class,
                () -> new Link(null, "https://github.com")
        );
    }

    @Test
    void shouldRejectNullUrl() {
        assertThrows(
                NullPointerException.class,
                () -> new Link("GitHub", null)
        );
    }
}