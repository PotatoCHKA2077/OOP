package ru.nsu.kruzhaev.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ru.nsu.kruzhaev.enums.Grade;

/**
 * Класс зачетной книжки.
 */
public class GradeBook {
    private final List<Semester> semesters;

    /**
     * Конструктор.
     */
    public GradeBook() {
        semesters = new ArrayList<>();
    }

    /**
     * Возвращает список семестров.
     *
     * @return список семестров.
     */
    public List<Semester> getSemesters() {
        return List.copyOf(semesters);
    }

    /**
     * Добавляет семестр.
     *
     * @param semester семестр.
     */
    public void addSemester(Semester semester) {
        if (semester == null) {
            throw new NullPointerException();
        }
        for (Semester s : semesters) {
            if (s.getNumber() == semester.getNumber()) {
                throw new IllegalArgumentException();
            }
        }
        semesters.add(semester);
    }

    /**
     * Возвращает объект семестра по его номеру.
     *
     * @param number номер семестра.
     * @return объект семестра.
     */
    public Semester getSemester(int number) {
        for (Semester s : semesters) {
            if (s.getNumber() == number) {
                return s;
            }
        }
        return null;
    }

    /**
     * Возвращает список дисциплин.
     *
     * @return список дисциплин.
     */
    public List<Discipline> getAllDisciplines() {
        List<Discipline> allDisciplines = new ArrayList<>();

        for (Semester s : semesters) {
            allDisciplines.addAll(s.getDisciplines());
        }

        return allDisciplines;
    }


    /**
     * Возвращает список всех контрольных точек.
     *
     * @return список всех контрольных точек.
     */
    public List<AssessmentRecord> getAllAssessmentRecords() {
        List<AssessmentRecord> allAssessmentRecords = new ArrayList<>();

        for (Semester s : semesters) {
            for (Discipline d : s.getDisciplines()) {
                allAssessmentRecords.addAll(d.getAssessmentRecords());
            }
        }

        return allAssessmentRecords;
    }

    /**
     * Возвращает список итоговых оценок.
     *
     * @return список итоговых оценок.
     */
    public List<Grade> getAllFinalGrades() {
        List<Grade> allFinalGrades = new ArrayList<>();

        for (Semester s : semesters) {
            for (Discipline d : s.getDisciplines()) {
                Optional<Grade> g = d.getFinalGrade();
                g.ifPresent(allFinalGrades::add);
            }
        }

        return allFinalGrades;
    }
}
