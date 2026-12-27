package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ListElementTest {

    @Test
    void shouldFormatUnorderedList() {
        ListElement list = new ListElement(
                List.of(new Text("First"), new Text("Second")),
                ListElement.ListType.UNORDERED
        );

        assertEquals("- First\n- Second", list.toMarkdown());
    }

    @Test
    void shouldFormatOrderedList() {
        ListElement list = new ListElement(
                List.of(new Text("First"), new Text("Second")),
                ListElement.ListType.ORDERED
        );

        assertEquals("1. First\n2. Second", list.toMarkdown());
    }

    @Test
    void shouldSupportCustomStartNumber() {
        ListElement list = new ListElement(
                List.of(new Text("First"), new Text("Second")),
                ListElement.ListType.ORDERED,
                5
        );

        assertEquals("5. First\n6. Second", list.toMarkdown());
    }

    @Test
    void shouldFormatTasks() {
        ListElement list = new ListElement(
                List.of(
                        new Task("Learn Java", true),
                        new Task("Learn Prolog", false)
                ),
                ListElement.ListType.UNORDERED
        );

        assertEquals(
                "- [x] Learn Java\n- [ ] Learn Prolog",
                list.toMarkdown()
        );
    }

    @Test
    void shouldIndentMultilineElements() {
        ListElement list = new ListElement(
                List.of(new Text("First\nSecond")),
                ListElement.ListType.UNORDERED
        );

        assertEquals("- First\n  Second", list.toMarkdown());
    }

    @Test
    void shouldRejectNullElements() {
        assertThrows(
                NullPointerException.class,
                () -> new ListElement(
                        null,
                        ListElement.ListType.ORDERED
                )
        );
    }

    @Test
    void shouldRejectNullType() {
        assertThrows(
                NullPointerException.class,
                () -> new ListElement(List.of(), null)
        );
    }

    @Test
    void shouldRejectInvalidStartNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ListElement(
                        List.of(),
                        ListElement.ListType.ORDERED,
                        0
                )
        );
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        ListElement first = new ListElement(
                List.of(new Text("Hello")),
                ListElement.ListType.ORDERED,
                1
        );

        ListElement second = new ListElement(
                List.of(new Text("Hello")),
                ListElement.ListType.ORDERED,
                1
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenTypesAreDifferent() {
        List<Element> elements = List.of(new Text("Hello"));

        assertNotEquals(
                new ListElement(elements, ListElement.ListType.ORDERED),
                new ListElement(elements, ListElement.ListType.UNORDERED)
        );
    }

    @Test
    void shouldReturnImmutableElements() {
        ListElement list = new ListElement(
                List.of(new Text("Hello")),
                ListElement.ListType.UNORDERED
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> list.getElements().add(new Text("World"))
        );
    }

    @Test
    void builderShouldCreateUnorderedListByDefault() {
        ListElement list = new ListElement.Builder()
                .addElement(new Text("First"))
                .addElement(new Text("Second"))
                .build();

        assertEquals("- First\n- Second", list.toMarkdown());
    }

    @Test
    void builderShouldCreateOrderedList() {
        ListElement list = new ListElement.Builder()
                .withType(ListElement.ListType.ORDERED)
                .withStart(3)
                .addElement(new Text("First"))
                .addElement(new Text("Second"))
                .build();

        assertEquals("3. First\n4. Second", list.toMarkdown());
    }

    @Test
    void builderShouldSupportMultipleElements() {
        ListElement list = new ListElement.Builder()
                .addElements(new Text("First"), new Text("Second"))
                .build();

        assertEquals("- First\n- Second", list.toMarkdown());
    }

    @Test
    void builderShouldRejectInvalidStartNumber() {
        ListElement.Builder builder = new ListElement.Builder();

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.withStart(0)
        );
    }

    @Test
    void builderShouldRejectNullType() {
        ListElement.Builder builder = new ListElement.Builder();

        assertThrows(
                NullPointerException.class,
                () -> builder.withType(null)
        );
    }
}