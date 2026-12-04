package ru.nsu.kruzhaev.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ru.nsu.kruzhaev.enums.Grade;

/**
 * Класс дисциплины.
 */
public class Discipline {
    private final String name;
    private final int semester;
    private final List<AssessmentRecord> assessmentRecords;
    private Optional<Grade> finalGrade;

    /**
     * Конструктор класса.
     *
     * @param name название.
     * @param semester номер семестра.
     * @param assessmentRecords список контрольных точек.
     */
    public Discipline(String name, int semester,
                      List<AssessmentRecord> assessmentRecords) {
        if (name == null || assessmentRecords == null) {
            throw new NullPointerException();
        }
        if (name.isBlank() || semester < 1 || semester > 8) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.semester = semester;
        this.assessmentRecords = new ArrayList<>(assessmentRecords);
        this.finalGrade = Optional.empty();
    }

    /**
     * Возвращает название.
     *
     * @return название.
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает номер семемтра.
     *
     * @return номер семемтра.
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Возвращает список контрольных точек.
     *
     * @return список контрольных точек.
     */
    public List<AssessmentRecord> getAssessmentRecords() {
        return List.copyOf(assessmentRecords);
    }

    /**
     * Добавляет контрольную точку.
     *
     * @param record контрольная точка.
     */
    public void addAssessmentRecord(AssessmentRecord record) {
        if (record == null) {
            throw new NullPointerException();
        }
        assessmentRecords.add(record);
    }

    /**
     * Возвращает итоговую оценку.
     *
     * @return итоговая оценка.
     */
    public Optional<Grade> getFinalGrade() {
        return finalGrade;
    }

    /**
     * Меняет итоговую оценку.
     *
     * @param finalGrade итоговая оценка.
     */
    public void setFinalGrade(Grade finalGrade) {
        this.finalGrade = Optional.ofNullable(finalGrade);
    }
}
