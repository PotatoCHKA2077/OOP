package ru.nsu.kruzhaev.calculator;

import java.util.Optional;
import ru.nsu.kruzhaev.model.Discipline;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.model.GradeBook;
import ru.nsu.kruzhaev.model.Student;

/**
 * Класс считающий среднюю оценку студента.
 */
public class AverageGradeCalculator {
    /**
     * Вычисляет среднюю оценку студента.
     *
     * @param student студент.
     * @return средняя оценка.
     */
    public double calculate(Student student) {
        if (student == null) {
            throw new NullPointerException();
        }
        GradeBook book = student.getGradeBook();
        double gradesSum = 0;
        int numberOfGradees = 0;
        for (Discipline discipline : book.getAllDisciplines()) {
            Optional<Grade> grade = discipline.getFinalGrade();
            if (grade.isPresent()) {
                gradesSum += grade.get().getValue();
                numberOfGradees++;
            }
        }
        if (numberOfGradees > 0) {
            return gradesSum / numberOfGradees;
        }
        return 0;
    }
}
