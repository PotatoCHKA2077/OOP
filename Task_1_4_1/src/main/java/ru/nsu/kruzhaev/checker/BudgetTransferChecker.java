package ru.nsu.kruzhaev.checker;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.EducationForm;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.SemesterStatus;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.Semester;
import ru.nsu.kruzhaev.model.Student;

/**
 * Класс проверяющий возможность перевода на бюджет.
 */
public class BudgetTransferChecker {
    /**
     * Проверяет возможность перевода на бюджет.
     *
     * @param student студент.
     * @return возможность перевода на бюджет.
     */
    public boolean canTransfer(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }

        if (student.getEducationForm() != EducationForm.PAID) {
            return false;
        }

        List<Semester> semesters = student.getGradeBook().getSemesters();
        Stream<Semester> completedSemesters = semesters.stream()
                .filter(s -> s.getStatus() == SemesterStatus.COMPLETED);

        List<Semester> lastTwoSemesters = completedSemesters
                .sorted(Comparator.comparingInt(Semester::getNumber).reversed())
                .limit(2).toList();

        if (lastTwoSemesters.size() < 2) {
            return false;
        }

        return goodSemester(lastTwoSemesters.get(0))
                && goodSemester(lastTwoSemesters.get(1));
    }

    /**
     * Проверяет отсутствие троек в семестре.
     *
     * @param semester студент.
     * @return отсутствие троек в семестре.
     */
    private boolean goodSemester(Semester semester) {
        for (Discipline discipline : semester.getDisciplines()) {
            for (AssessmentRecord record : discipline.getAssessmentRecords()) {
                if (record.getType() == AssessmentType.EXAM) {
                    Optional<Grade> finalGrade = record.getFinalGrade();

                    if (finalGrade.isEmpty()
                            || finalGrade.get() == Grade.SATISFACTORY
                            || finalGrade.get() == Grade.UNSATISFACTORY) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
