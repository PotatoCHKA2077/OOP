package ru.nsu.kruzhaev.checker;

import java.util.List;
import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.PassStatus;
import ru.nsu.kruzhaev.enums.SemesterStatus;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.Semester;
import ru.nsu.kruzhaev.model.Student;

/**
 * Класс проверяющий возможность получения повышенной стипендии.
 */
public class ScholarshipChecker {

    /**
     * Проверяет возможность получения повышенной стипендии.
     *
     * @param student студент.
     * @return возможность получения повышенной стипендии.
     */
    public boolean canGetScholarship(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }

        if (student.getCurrentSemester() < 2) {
            return false;
        }

        List<Semester> completedSemesters = student.getGradeBook()
                .getSemesters()
                .stream()
                .filter(s -> s.getStatus() == SemesterStatus.COMPLETED)
                .toList();

        return !hasSatisfactoryGrades(completedSemesters)
                && !hasAcademicDebt(completedSemesters)
                && !hasRetakes(completedSemesters);
    }


    /**
     * Проверяет наличие троек в семестрах.
     *
     * @param semesters студент.
     * @return есть ли тройки.
     */
    private boolean hasSatisfactoryGrades(List<Semester> semesters) {
        for (Semester semester : semesters) {
            for (Discipline discipline : semester.getDisciplines()) {
                for (AssessmentRecord record : discipline.getAssessmentRecords()) {
                    if (record.getFinalGrade().orElse(null)
                            == Grade.SATISFACTORY) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Проверяет наличие задолженностей.
     *
     * @param semesters студент.
     * @return есть ли задолженности.
     */
    private boolean hasAcademicDebt(List<Semester> semesters) {
        for (Semester semester : semesters) {
            for (Discipline discipline : semester.getDisciplines()) {
                for (AssessmentRecord record : discipline.getAssessmentRecords()) {

                    if (record.getType() == AssessmentType.CREDIT) {
                        if (record.getPassStatus().orElse(null) != PassStatus.PASSED) {
                            return true;
                        }
                    } else if (record.getFinalGrade().isEmpty()
                            || record.getFinalGrade().get() == Grade.UNSATISFACTORY) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Проверяет наличие нескольких попыток сдачи.
     *
     * @param semesters студент.
     * @return есть попытки.
     */
    private boolean hasRetakes(List<Semester> semesters) {
        for (Semester semester : semesters) {
            for (Discipline discipline : semester.getDisciplines()) {
                for (AssessmentRecord record : discipline.getAssessmentRecords()) {
                    if (record.hasRetakes()) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
