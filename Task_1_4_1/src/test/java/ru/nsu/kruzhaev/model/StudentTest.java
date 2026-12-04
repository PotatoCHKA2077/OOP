
package ru.nsu.kruzhaev.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.SemesterStatus;
import ru.nsu.kruzhaev.enums.EducationForm;
import ru.nsu.kruzhaev.calculator.AverageGradeCalculator;
import ru.nsu.kruzhaev.checker.BudgetTransferChecker;
import ru.nsu.kruzhaev.checker.RedDiplomaChecker;
import ru.nsu.kruzhaev.checker.ScholarshipChecker;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentTest {

    private AverageGradeCalculator averageGradeCalculator;
    private BudgetTransferChecker budgetTransferChecker;
    private RedDiplomaChecker redDiplomaChecker;
    private ScholarshipChecker scholarshipChecker;

    @BeforeEach
    void setUp() {
        averageGradeCalculator = new AverageGradeCalculator();
        budgetTransferChecker = new BudgetTransferChecker();
        redDiplomaChecker = new RedDiplomaChecker();
        scholarshipChecker = new ScholarshipChecker();
    }

    private AssessmentRecord createExam(Grade grade) {
        AssessmentRecord record =
                new AssessmentRecord(AssessmentType.EXAM);

        record.addGrade(grade);
        return record;
    }

    private AssessmentRecord createThesis(Grade grade) {
        AssessmentRecord record =
                new AssessmentRecord(AssessmentType.THESIS);

        record.addGrade(grade);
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

    private Semester createSemester(
            int number,
            Discipline... disciplines
    ) {
        Semester semester = new Semester(
                number,
                List.of(disciplines)
        );

        semester.setStatus(SemesterStatus.COMPLETED);
        return semester;
    }

    private Student createStudent() {
        GradeBook gradeBook = new GradeBook();

        Discipline math1 = createDiscipline(
                "Математический анализ",
                1,
                Grade.EXCELLENT,
                createExam(Grade.EXCELLENT)
        );

        Discipline programming1 = createDiscipline(
                "Основы программирования",
                1,
                Grade.EXCELLENT,
                createExam(Grade.EXCELLENT)
        );

        Discipline math2 = createDiscipline(
                "Линейная алгебра",
                2,
                Grade.EXCELLENT,
                createExam(Grade.EXCELLENT)
        );

        Discipline programming2 = createDiscipline(
                "Объектно-ориентированное программирование",
                2,
                Grade.EXCELLENT,
                createExam(Grade.EXCELLENT)
        );

        gradeBook.addSemester(createSemester(1, math1, programming1));
        gradeBook.addSemester(createSemester(2, math2, programming2));

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.PAID, gradeBook, 1);

        student.setCurrentSemester(3);

        return student;
    }

    @Test
    void shouldCorrectlyEvaluateStudentAcrossAllServices() {
        Student student = createStudent();

        // Средний балл
        assertEquals(
                5.0,
                averageGradeCalculator.calculate(student)
        );

        // Перевод на бюджет
        assertTrue(budgetTransferChecker.canTransfer(student));

        // Повышенная стипендия
        assertTrue(scholarshipChecker.canGetScholarship(student));
    }

    @Test
    void shouldRejectBudgetTransferAndRedDiplomaWhenStudentHasSatisfactoryExam() {
        GradeBook gradeBook = new GradeBook();

        Discipline first = createDiscipline(
                "Математика", 1, Grade.EXCELLENT,
                createExam(Grade.EXCELLENT)
        );

        Discipline second = createDiscipline(
                "Физика", 2, Grade.EXCELLENT,
                createExam(Grade.SATISFACTORY)
        );

        gradeBook.addSemester(createSemester(1, first));
        gradeBook.addSemester(createSemester(2, second));

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.PAID, gradeBook, 1);

        student.setCurrentSemester(3);

        assertFalse(budgetTransferChecker.canTransfer(student));
        assertFalse(redDiplomaChecker.hasRedDiploma(student));
        assertFalse(redDiplomaChecker.canGetRedDiploma(student));
    }

    @Test
    void shouldRejectScholarshipWhenStudentHasRetake() {
        GradeBook gradeBook = new GradeBook();

        AssessmentRecord exam = new AssessmentRecord(AssessmentType.EXAM);
        exam.addGrade(Grade.UNSATISFACTORY);
        exam.addGrade(Grade.EXCELLENT);

        Discipline discipline = createDiscipline(
                "Математика",
                1,
                Grade.EXCELLENT,
                exam
        );

        Semester semester = createSemester(1, discipline);
        gradeBook.addSemester(semester);

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.BUDGET, gradeBook, 1);

        student.setCurrentSemester(2);

        assertFalse(scholarshipChecker.canGetScholarship(student));
    }

    @Test
    void shouldIgnoreUnfinishedDisciplineInAverageButConsiderItInDiplomaPrediction() {
        GradeBook gradeBook = new GradeBook();

        Discipline completed1 = createDiscipline(
                "Математика",
                1,
                Grade.EXCELLENT
        );

        Discipline completed2 = createDiscipline(
                "Физика",
                1,
                Grade.EXCELLENT
        );

        Discipline unfinished1 = createDiscipline(
                "Программирование",
                2,
                null
        );

        Discipline unfinished2 = createDiscipline(
                "История",
                2,
                null
        );

        gradeBook.addSemester(createSemester(1, completed1, completed2));

        AssessmentRecord thesis = new AssessmentRecord(AssessmentType.THESIS);

        Discipline thesisDiscipline = new Discipline(
                "Выпускная квалификационная работа",
                2,
                List.of(thesis)
        );

        Semester secondSemester = new Semester(
                2,
                List.of(unfinished1, unfinished2, thesisDiscipline)
        );

        secondSemester.setStatus(SemesterStatus.IN_PROGRESS);
        gradeBook.addSemester(secondSemester);

        Student student = new Student("Иванов Иван Иванович", 12345,
                EducationForm.BUDGET, gradeBook, 1);

        student.setCurrentSemester(2);

        assertEquals(5.0, averageGradeCalculator.calculate(student));

        assertTrue(redDiplomaChecker.canGetRedDiploma(student));
    }
}
