package ru.nsu.kruzhaev;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TableTest {

    @Test
    void shouldFormatSimpleTable() {
        Table table = new Table.Builder()
                .withHeaders("Name", "Age")
                .addRow("Ivan", "20")
                .addRow("Alex", "21")
                .build();

        assertEquals(
                "| Name | Age |\n"
                        + "| :--- | :--- |\n"
                        + "| Ivan | 20 |\n"
                        + "| Alex | 21 |",
                table.toMarkdown()
        );
    }

    @Test
    void shouldFormatTableWithDifferentAlignments() {
        Table table = new Table.Builder()
                .withHeaders("Left", "Center", "Right")
                .withAlignments(
                        Table.Alignment.LEFT,
                        Table.Alignment.CENTER,
                        Table.Alignment.RIGHT
                )
                .addRow("A", "B", "C")
                .build();

        assertEquals(
                "| Left | Center | Right |\n"
                        + "| :--- | :---: | ---: |\n"
                        + "| A | B | C |",
                table.toMarkdown()
        );
    }

    @Test
    void shouldSupportFormattedElementsInsideCells() {
        Table table = new Table.Builder()
                .withHeaders("Name", "Description")
                .addRow(
                        new Bold("Java"),
                        new Italic("Programming language")
                )
                .build();

        assertEquals(
                "| Name | Description |\n"
                        + "| :--- | :--- |\n"
                        + "| **Java** | *Programming language* |",
                table.toMarkdown()
        );
    }

    @Test
    void shouldEscapeVerticalBarsInsideCells() {
        Table table = new Table.Builder()
                .withHeaders("Expression")
                .addRow("a|b")
                .build();

        assertTrue(table.toMarkdown().contains("a\\|b"));
    }

    @Test
    void shouldReplaceNewlinesInsideCells() {
        Table table = new Table.Builder()
                .withHeaders("Text")
                .addRow("First\nSecond")
                .build();

        assertTrue(table.toMarkdown().contains("First<br>Second"));
    }

    @Test
    void shouldEscapeBackslashesInsideCells() {
        Table table = new Table.Builder()
                .withHeaders("Path")
                .addRow("C:\\folder")
                .build();

        assertTrue(table.toMarkdown().contains("C:\\\\folder"));
    }

    @Test
    void shouldRejectEmptyHeaders() {
        assertThrows(
                IllegalStateException.class,
                () -> new Table.Builder().build()
        );
    }

    @Test
    void shouldRejectRowWithIncorrectNumberOfCells() {
        Table.Builder builder = new Table.Builder()
                .withHeaders("Name", "Age")
                .addRow("Ivan");

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void shouldRejectIncorrectNumberOfAlignments() {
        Table.Builder builder = new Table.Builder()
                .withHeaders("Name", "Age")
                .withAlignments(Table.Alignment.CENTER);

        assertThrows(
                IllegalStateException.class,
                builder::build
        );
    }

    @Test
    void shouldRejectNegativeRowLimit() {
        Table.Builder builder = new Table.Builder();

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.withRowLimit(-1)
        );
    }

    @Test
    void shouldRespectRowLimit() {
        Table table = new Table.Builder()
                .withHeaders("Name")
                .withRowLimit(2)
                .addRow("First")
                .addRow("Second")
                .addRow("Third")
                .build();

        assertEquals(2, table.getRows().size());
        assertFalse(table.toMarkdown().contains("Third"));
    }

    @Test
    void shouldSupportZeroRowLimit() {
        Table table = new Table.Builder()
                .withHeaders("Name")
                .withRowLimit(0)
                .addRow("First")
                .build();

        assertTrue(table.getRows().isEmpty());
    }

    @Test
    void shouldBeEqualWhenParametersAreSame() {
        Table first = new Table.Builder()
                .withHeaders("Name")
                .addRow("Ivan")
                .build();

        Table second = new Table.Builder()
                .withHeaders("Name")
                .addRow("Ivan")
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenHeadersAreDifferent() {
        Table first = new Table.Builder()
                .withHeaders("Name")
                .addRow("Ivan")
                .build();

        Table second = new Table.Builder()
                .withHeaders("Person")
                .addRow("Ivan")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void shouldReturnImmutableHeaders() {
        Table table = new Table.Builder()
                .withHeaders("Name")
                .build();

        assertThrows(
                UnsupportedOperationException.class,
                () -> table.getHeaders().add("Age")
        );
    }

    @Test
    void shouldReturnImmutableRows() {
        Table table = new Table.Builder()
                .withHeaders("Name")
                .addRow("Ivan")
                .build();

        assertThrows(
                UnsupportedOperationException.class,
                () -> table.getRows().add(List.of(new Text("Alex")))
        );
    }

    @Test
    void builderShouldCreateIndependentTables() {
        Table.Builder builder = new Table.Builder()
                .withHeaders("Name")
                .addRow("Ivan");

        Table first = builder.build();

        builder.addRow("Alex");

        Table second = builder.build();

        assertEquals(1, first.getRows().size());
        assertEquals(2, second.getRows().size());
    }
}

