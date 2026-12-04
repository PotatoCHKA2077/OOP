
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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BudgetTransferCheckerTest {

    private BudgetTransferChecker checker;

    @BeforeEach
    void setUp() {
        checker = new BudgetTransferChecker();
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

    private Semester createSemester(
            int number,
            AssessmentRecord... records
    ) {
        Discipline discipline = new Discipline(
                "Математический анализ",
                number,
                List.of(records)
        );

        Semester semester = new Semester(
                number,
                List.of(discipline)
        );

        semester.setStatus(SemesterStatus.COMPLETED);

        return semester;
    }

    private Student createStudent(
            EducationForm educationForm,
            Semester... semesters
    ) {
        GradeBook gradeBook = new GradeBook();

        for (Semester semester : semesters) {
            gradeBook.addSemester(semester);
        }

        return new Student("Иванов Иван Иванович", 12345, educationForm,
                gradeBook, 1);
    }

    @Test
    void shouldReturnTrueWhenLastTwoSemestersHaveNoSatisfactoryGrades() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM,
                        Grade.GOOD
                ))
        );

        assertTrue(checker.canTransfer(student));
    }

    @Test
    void shouldReturnFalseWhenStudentStudiesOnBudget() {
        Student student = createStudent(
                EducationForm.BUDGET,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                ))
        );

        assertFalse(checker.canTransfer(student));
    }

    @Test
    void shouldReturnFalseWhenThereIsOnlyOneCompletedSemester() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                ))
        );

        assertFalse(checker.canTransfer(student));
    }

    @Test
    void shouldReturnFalseWhenLastSemesterHasSatisfactoryExam() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM,
                        Grade.SATISFACTORY
                ))
        );

        assertFalse(checker.canTransfer(student));
    }

    @Test
    void shouldReturnFalseWhenPreviousSemesterHasSatisfactoryExam() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.SATISFACTORY
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                ))
        );

        assertFalse(checker.canTransfer(student));
    }

    @Test
    void shouldIgnoreSatisfactoryGradeForGradedCredit() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(2, createRecord(
                        AssessmentType.GRADED_CREDIT,
                        Grade.SATISFACTORY
                ))
        );

        assertTrue(checker.canTransfer(student));
    }

    @Test
    void shouldReturnFalseWhenExamHasNoFinalGrade() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM
                ))
        );

        assertFalse(checker.canTransfer(student));
    }

    @Test
    void shouldIgnoreSatisfactoryGradeInOlderSemester() {
        Student student = createStudent(
                EducationForm.PAID,
                createSemester(1, createRecord(
                        AssessmentType.EXAM,
                        Grade.SATISFACTORY
                )),
                createSemester(2, createRecord(
                        AssessmentType.EXAM,
                        Grade.EXCELLENT
                )),
                createSemester(3, createRecord(
                        AssessmentType.EXAM,
                        Grade.GOOD
                ))
        );

        assertTrue(checker.canTransfer(student));
    }

    @Test
    void shouldThrowExceptionWhenStudentIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> checker.canTransfer(null)
        );
    }
}
