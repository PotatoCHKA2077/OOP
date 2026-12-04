package ru.nsu.kruzhaev.checker;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.model.AssessmentRecord;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.model.Student;

import java.util.List;
import java.util.Optional;

public class RedDiplomaChecker {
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
