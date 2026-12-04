
package ru.nsu.kruzhaev.checker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.SemesterStatus;
import ru.nsu.kruzhaev.enums.EducationForm;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.GradeBook;
import ru.nsu.kruzhaev.model.Semester;
import ru.nsu.kruzhaev.model.Student;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RedDiplomaCheckerTest {

    private RedDiplomaChecker checker;

    @BeforeEach
    void setUp() {
        checker = new RedDiplomaChecker();
    }

    private AssessmentRecord createRecord(
            AssessmentType type,
            Grade... grades
    ) {
        AssessmentRecord record = new AssessmentRecord(type);

        for (Grade grade : grades) {
            record.addGrade(grade);
        }

        return record;
    }

    private Discipline createDiscipline(
            String name,
            int semesterNumber,
            Grade finalGrade,
            AssessmentRecord... records
    ) {
        Discipline discipline = new Discipline(
                name,
                semesterNumber,
                List.of(records)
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

        semester.setStatus(SemesterStatus.COMPLETED);
        gradeBook.addSemester(semester);

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.BUDGET, gradeBook, 1);

        student.setCurrentSemester(8);

        return student;
    }

    // ---------------- hasRedDiploma ----------------

    @Test
    void shouldReturnTrueWhenExactly75PercentAreExcellent() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.EXCELLENT),
                createDiscipline("История", 1, Grade.GOOD),
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.EXCELLENT)
                )
        );

        assertTrue(checker.hasRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenLessThan75PercentAreExcellent() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.GOOD),
                createDiscipline("История", 1, Grade.GOOD),
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.EXCELLENT)
                )
        );

        assertFalse(checker.hasRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenExamHasSatisfactoryGrade() {
        Student student = createStudent(
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(
                                AssessmentType.EXAM,
                                Grade.SATISFACTORY
                        )
                ),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.EXCELLENT),
                createDiscipline("История", 1, Grade.GOOD),
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.EXCELLENT)
                )
        );

        assertFalse(checker.hasRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenGradedCreditHasSatisfactoryGrade() {
        Student student = createStudent(
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(
                                AssessmentType.GRADED_CREDIT,
                                Grade.SATISFACTORY
                        )
                ),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.EXCELLENT),
                createDiscipline("История", 1, Grade.GOOD),
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.EXCELLENT)
                )
        );

        assertFalse(checker.hasRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenThesisIsNotExcellent() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.EXCELLENT),
                createDiscipline("История", 1, Grade.GOOD),
                createDiscipline(
                        "ВКР",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.GOOD)
                )
        );

        assertFalse(checker.hasRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenDisciplineHasNoFinalGrade() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.EXCELLENT),
                createDiscipline("Программирование", 1, Grade.EXCELLENT),
                createDiscipline("История", 1, null),
                createDiscipline(
                        "ВКР",
                        1,
                        Grade.EXCELLENT,
                        createRecord(AssessmentType.THESIS, Grade.EXCELLENT)
                )
        );

        assertFalse(checker.hasRedDiploma(student));
    }

    // ---------------- canGetRedDiploma ----------------

    @Test
    void shouldReturnTrueWhenRemainingDisciplinesCanRaisePercentageTo75() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.GOOD),
                createDiscipline("Программирование", 1, null),
                createDiscipline("История", 1, null),
                createDiscipline(
                        "ВКР",
                        1,
                        null,
                        createRecord(AssessmentType.THESIS)
                )
        );

        assertTrue(checker.canGetRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhen75PercentCannotBeReached() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, Grade.GOOD),
                createDiscipline("Программирование", 1, Grade.GOOD),
                createDiscipline("История", 1, null),
                createDiscipline(
                        "ВКР",
                        1,
                        null,
                        createRecord(AssessmentType.THESIS)
                )
        );

        assertFalse(checker.canGetRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenThereIsSatisfactoryExamGrade() {
        Student student = createStudent(
                createDiscipline(
                        "Математика",
                        1,
                        Grade.EXCELLENT,
                        createRecord(
                                AssessmentType.EXAM,
                                Grade.SATISFACTORY
                        )
                ),
                createDiscipline("Физика", 1, null),
                createDiscipline("Программирование", 1, null),
                createDiscipline("История", 1, null),
                createDiscipline(
                        "ВКР",
                        1,
                        null,
                        createRecord(AssessmentType.THESIS)
                )
        );

        assertFalse(checker.canGetRedDiploma(student));
    }

    @Test
    void shouldReturnFalseWhenThesisAlreadyHasGoodGrade() {
        Student student = createStudent(
                createDiscipline("Математика", 1, Grade.EXCELLENT),
                createDiscipline("Физика", 1, null),
                createDiscipline("Программирование", 1, null),
                createDiscipline("История", 1, null),
                createDiscipline(
                        "ВКР",
                        1,
                        Grade.GOOD,
                        createRecord(AssessmentType.THESIS, Grade.GOOD)
                )
        );

        assertFalse(checker.canGetRedDiploma(student));
    }

    @Test
    void shouldThrowExceptionWhenStudentIsNull() {
        assertAll(
                () -> assertThrows(
                        NullPointerException.class,
                        () -> checker.hasRedDiploma(null)
                ),
                () -> assertThrows(
                        NullPointerException.class,
                        () -> checker.canGetRedDiploma(null)
                )
        );
    }
}
