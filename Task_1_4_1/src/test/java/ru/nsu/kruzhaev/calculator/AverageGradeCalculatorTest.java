
package ru.nsu.kruzhaev.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.EducationForm;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.GradeBook;
import ru.nsu.kruzhaev.model.Semester;
import ru.nsu.kruzhaev.model.Student;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AverageGradeCalculatorTest {

    private AverageGradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AverageGradeCalculator();
    }

    private Discipline createDiscipline(
            String name,
            Grade finalGrade
    ) {
        Discipline discipline = new Discipline(
                name,
                1,
                List.of()
        );

        discipline.setFinalGrade(finalGrade);

        return discipline;
    }

    private Student createStudent(Discipline... disciplines) {
        GradeBook gradeBook = new GradeBook();

        Semester semester = new Semester(
                1,
                List.of(disciplines)
        );

        gradeBook.addSemester(semester);

        return new Student("Иванов Иван Иванович", 12345,
                EducationForm.BUDGET, gradeBook, 1);
    }

    @Test
    void shouldReturnZeroWhenThereAreNoDisciplines() {
        Student student = createStudent();

        assertEquals(0.0, calculator.calculate(student));
    }

    @Test
    void shouldReturnZeroWhenThereAreNoFinalGrades() {
        Student student = createStudent(
                createDiscipline("Математика", null),
                createDiscipline("Физика", null)
        );

        assertEquals(0.0, calculator.calculate(student));
    }

    @Test
    void shouldReturnSingleGradeWhenThereIsOneDiscipline() {
        Student student = createStudent(
                createDiscipline("Математика", Grade.EXCELLENT)
        );

        assertEquals(5.0, calculator.calculate(student));
    }

    @Test
    void shouldCalculateAverageOfSeveralGrades() {
        Student student = createStudent(
                createDiscipline("Математика", Grade.EXCELLENT),
                createDiscipline("Физика", Grade.GOOD),
                createDiscipline("История", Grade.SATISFACTORY)
        );

        assertEquals(
                4.0,
                calculator.calculate(student),
                0.0001
        );
    }

    @Test
    void shouldIgnoreDisciplinesWithoutFinalGrades() {
        Student student = createStudent(
                createDiscipline("Математика", Grade.EXCELLENT),
                createDiscipline("Физика", null),
                createDiscipline("История", Grade.GOOD)
        );

        assertEquals(
                4.5,
                calculator.calculate(student),
                0.0001
        );
    }

    @Test
    void shouldCalculateAverageUsingFinalDisciplineGradesOnly() {
        Discipline discipline = createDiscipline(
                "Математика",
                Grade.EXCELLENT
        );

        AssessmentRecord exam =
                new AssessmentRecord(AssessmentType.EXAM);

        exam.addGrade(Grade.UNSATISFACTORY);
        exam.addGrade(Grade.EXCELLENT);

        discipline.addAssessmentRecord(exam);

        Student student = createStudent(discipline);

        assertEquals(5.0, calculator.calculate(student));
    }

    @Test
    void shouldThrowExceptionWhenStudentIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> calculator.calculate(null)
        );
    }
}
