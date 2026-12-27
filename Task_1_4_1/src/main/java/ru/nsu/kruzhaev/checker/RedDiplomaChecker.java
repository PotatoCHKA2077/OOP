package ru.nsu.kruzhaev.checker;

import java.util.List;
import java.util.Optional;
import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.Student;

/**
 * Класс проверяющий возможность получить красный диплом.
 */
public class RedDiplomaChecker {
    /**
     * Проверяет, получит ли студент красный диплом.
     *
     * @param student студент.
     * @return получит ли студент красный диплом.
     */
    public boolean hasRedDiploma(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }

        List<Discipline> disciplines = student.getGradeBook().getAllDisciplines();

        if (disciplines.isEmpty()) {
            return false;
        }

        int excellentCount = 0;
        int totalCount = 0;

        for (Discipline discipline : disciplines) {
            Optional<Grade> finalGrade = discipline.getFinalGrade();

            if (finalGrade.isEmpty()) {
                return false;
            }

            totalCount++;

            if (finalGrade.get() == Grade.EXCELLENT) {
                excellentCount++;
            }
        }

        if (excellentCount * 100 < totalCount * 75) {
            return false;
        }

        if (hasSatisfactoryExamOrCredit(student)) {
            return false;
        }

        return hasExcellentThesis(student);
    }

    /**
     * Проверяет наличие троек за экзамены.
     *
     * @param student студент.
     * @return наличие троек за экзамены.
     */
    private boolean hasSatisfactoryExamOrCredit(Student student) {
        for (AssessmentRecord record :
                student.getGradeBook().getAllAssessmentRecords()) {

            if (record.getType() != AssessmentType.EXAM
                    && record.getType() != AssessmentType.GRADED_CREDIT) {
                continue;
            }

            Optional<Grade> grade = record.getFinalGrade();

            if (grade.isPresent() && grade.get() == Grade.SATISFACTORY) {
                return true;
            }
        }

        return false;
    }

    /**
     * Проверяет ВКР на 5.
     *
     * @param student студент.
     * @return ВКР на 5.
     */
    private boolean hasExcellentThesis(Student student) {
        for (AssessmentRecord record :
                student.getGradeBook().getAllAssessmentRecords()) {

            if (record.getType() == AssessmentType.THESIS) {
                return record.getFinalGrade()
                        .filter(grade -> grade == Grade.EXCELLENT)
                        .isPresent();
            }
        }

        return false;
    }

    /**
     * Проверяет возможность получить красный диплом.
     *
     * @param student студент.
     * @return возможность получить красный диплом.
     */
    public boolean canGetRedDiploma(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }

        List<Discipline> disciplines = student.getGradeBook().getAllDisciplines();

        if (disciplines.isEmpty()) {
            return false;
        }

        if (hasSatisfactoryExamOrCredit(student)) {
            return false;
        }

        int totalCount = disciplines.size();
        int excellentCount = 0;

        for (Discipline discipline : disciplines) {
            Optional<Grade> finalGrade = discipline.getFinalGrade();

            if (finalGrade.isEmpty()) {
                excellentCount++;
            } else if (finalGrade.get() == Grade.EXCELLENT) {
                excellentCount++;
            }
        }

        if (excellentCount * 100 < totalCount * 75) {
            return false;
        }
        return canGetExcellentThesis(student);
    }

    /**
     * Проверяет возможность ВКР на 5.
     *
     * @param student студент.
     * @return возможность ВКР на 5.
     */
    private boolean canGetExcellentThesis(Student student) {
        for (AssessmentRecord record :
                student.getGradeBook().getAllAssessmentRecords()) {

            if (record.getType() == AssessmentType.THESIS) {
                Optional<Grade> grade = record.getFinalGrade();

                return grade.isEmpty() || grade.get() == Grade.EXCELLENT;
            }
        }

        return false;
    }
}
