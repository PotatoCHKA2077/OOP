package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void shouldFormatSingleElement() {
        Quote quote = new Quote(List.of(new Text("Hello")));

        assertEquals("> Hello", quote.toMarkdown());
    }

    @Test
    void shouldFormatMultipleElements() {
        Quote quote = new Quote(List.of(
                new Text("Hello"),
                new Bold("Important")
        ));

        assertEquals("> Hello\n> **Important**", quote.toMarkdown());
    }

    @Test
    void shouldFormatMultilineElement() {
        Quote quote = new Quote(List.of(
                new Text("First line\nSecond line")
        ));

        assertEquals("> First line\n> Second line", quote.toMarkdown());
    }

    @Test
    void shouldBeEqualWhenElementsAreSame() {
        Quote first = new Quote(List.of(new Text("Hello")));
        Quote second = new Quote(List.of(new Text("Hello")));

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldRejectNullElements() {
        assertThrows(
                NullPointerException.class,
                () -> new Quote(null)
        );
    }

    @Test
    void shouldRejectNullElementInsideList() {
        assertThrows(
                NullPointerException.class,
                () -> new Quote(java.util.Arrays.asList((Element) null))
        );
    }

    @Test
    void shouldReturnImmutableElements() {
        Quote quote = new Quote(List.of(new Text("Hello")));

        assertThrows(
                UnsupportedOperationException.class,
                () -> quote.getElements().add(new Text("World"))
        );
    }

    @Test
    void builderShouldCreateQuote() {
        Quote quote = new Quote.Builder()
                .addElement(new Text("Hello"))
                .addElement(new Bold("World"))
                .build();

        assertEquals("> Hello\n> **World**", quote.toMarkdown());
    }

    @Test
    void builderShouldSupportMultipleElements() {
        Quote quote = new Quote.Builder()
                .addElements(
                        new Text("First"),
                        new Text("Second"),
                        new Text("Third")
                )
                .build();

        assertEquals(
                "> First\n> Second\n> Third",
                quote.toMarkdown()
        );
    }

    @Test
    void builderShouldRejectNullElement() {
        Quote.Builder builder = new Quote.Builder();

        assertThrows(
                NullPointerException.class,
                () -> builder.addElement(null)
        );
    }

    @Test
    void builderShouldCreateIndependentObjects() {
        Quote.Builder builder = new Quote.Builder()
                .addElement(new Text("First"));

        Quote first = builder.build();

        builder.addElement(new Text("Second"));

        Quote second = builder.build();

        assertEquals("> First", first.toMarkdown());
        assertEquals("> First\n> Second", second.toMarkdown());
    }
}
