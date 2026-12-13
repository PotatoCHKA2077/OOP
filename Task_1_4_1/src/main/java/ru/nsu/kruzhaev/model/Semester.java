package ru.nsu.kruzhaev.model;

import java.util.ArrayList;
import java.util.List;
import ru.nsu.kruzhaev.enums.SemesterStatus;

/**
 * Класс семестра.
 */
public class Semester {
    private final int number;
    private final List<Discipline> disciplines;
    private SemesterStatus status;

    /**
     * Конструктор.
     *
     * @param number номер семестра.
     * @param disciplines список дисциплин.
     */
    public Semester(int number, List<Discipline> disciplines) {
        if (disciplines == null) {
            throw new NullPointerException();
        }
        if (number < 1 || number > 8) {
            throw new IllegalArgumentException();
        }

        this.number = number;
        this.disciplines = new ArrayList<>(disciplines);
        status = SemesterStatus.NOT_STARTED;
    }

    /**
     * Возвращает номер семестра.
     *
     * @return номер семестра.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Возвращает статус семестра.
     *
     * @return статус семестра.
     */
    public SemesterStatus getStatus() {
        return status;
    }

    /**
     * Меняет статус семестра.
     *
     * @param status статус семестра.
     */
    public void setStatus(SemesterStatus status) {
        if (status == null) {
            throw new NullPointerException();
        }
        this.status = status;
    }

    /**
     * Возвращает список дисциплин.
     *
     * @return список дисциплин.
     */
    public List<Discipline> getDisciplines() {
        return List.copyOf(disciplines);
    }

    /**
     * Добавляет дисциплину.
     *
     * @param discipline дисциплина.
     */
    public void addDiscipline(Discipline discipline) {
        if (discipline == null) {
            throw new NullPointerException();
        }
        if (discipline.getSemester() != number) {
            throw new IllegalArgumentException();
        }
        disciplines.add(discipline);
    }
}
