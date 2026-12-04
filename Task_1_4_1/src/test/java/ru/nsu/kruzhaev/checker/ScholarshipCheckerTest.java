
package ru.nsu.kruzhaev.checker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.PassStatus;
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

class ScholarshipCheckerTest {

    private ScholarshipChecker checker;

    @BeforeEach
    void setUp() {
        checker = new ScholarshipChecker();
    }

    private AssessmentRecord createExam(Grade... grades) {
        AssessmentRecord record =
                new AssessmentRecord(AssessmentType.EXAM);

        for (Grade grade : grades) {
            record.addGrade(grade);
        }

        return record;
    }

    private AssessmentRecord createCredit(PassStatus... attempts) {
        AssessmentRecord record =
                new AssessmentRecord(AssessmentType.CREDIT);

        for (PassStatus status : attempts) {
            record.setPassStatus(status);
        }

        return record;
    }

    private Student createStudent(AssessmentRecord... records) {
        Discipline discipline = new Discipline(
                "Математический анализ",
                1,
                List.of(records)
        );

        Semester semester = new Semester(1, List.of(discipline));
        semester.setStatus(SemesterStatus.COMPLETED);

        GradeBook gradeBook = new GradeBook();
        gradeBook.addSemester(semester);

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.BUDGET, gradeBook, 1);

        student.setCurrentSemester(2);

        return student;
    }

    @Test
    void shouldReturnTrueWhenAllConditionsAreSatisfied() {
        Student student = createStudent(
                createExam(Grade.EXCELLENT),
                createCredit(PassStatus.PASSED)
        );

        assertTrue(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenStudentIsInFirstSemester() {
        Student student = createStudent(
                createExam(Grade.EXCELLENT)
        );

        student.setCurrentSemester(1);

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenStudentHasSatisfactoryGrade() {
        Student student = createStudent(
                createExam(Grade.SATISFACTORY)
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenStudentHasUnsatisfactoryGrade() {
        Student student = createStudent(
                createExam(Grade.UNSATISFACTORY)
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenStudentHasAcademicDebt() {
        Student student = createStudent(
                createExam()
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenCreditIsNotPassed() {
        Student student = createStudent(
                createCredit(PassStatus.FAILED)
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenStudentHasRetakes() {
        Student student = createStudent(
                createExam(
                        Grade.UNSATISFACTORY,
                        Grade.EXCELLENT
                )
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldReturnFalseWhenCreditHasRetakes() {
        Student student = createStudent(
                createCredit(
                        PassStatus.FAILED,
                        PassStatus.PASSED
                )
        );

        assertFalse(checker.canGetScholarship(student));
    }

    @Test
    void shouldThrowExceptionWhenStudentIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> checker.canGetScholarship(null)
        );
    }
}
