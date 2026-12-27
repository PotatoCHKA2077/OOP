package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void shouldFormatCompletedTask() {
        assertEquals("[x] Learn Java",
                new Task("Learn Java", true).toMarkdown());
    }

    @Test
    void shouldFormatUncompletedTask() {
        assertEquals("[ ] Learn Java",
                new Task("Learn Java", false).toMarkdown());
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        Task first = new Task("Learn Java", true);
        Task second = new Task("Learn Java", true);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenCompletionStatusIsDifferent() {
        assertNotEquals(
                new Task("Learn Java", true),
                new Task("Learn Java", false)
        );
    }

    @Test
    void shouldRejectNullDescription() {
        assertThrows(
                NullPointerException.class,
                () -> new Task(null, false)
        );
    }
}

