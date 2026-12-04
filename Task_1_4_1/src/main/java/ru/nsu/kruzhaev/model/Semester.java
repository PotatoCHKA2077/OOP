package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.SemesterStatus;

import java.util.ArrayList;
import java.util.List;

public class Semester {
    private final int number;
    private final List<Discipline> disciplines;
    private SemesterStatus status;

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

    public int getNumber() {
        return number;
    }

    public SemesterStatus getStatus() {
        return status;
    }

    public void setStatus(SemesterStatus status) {
        if (status == null) {
            throw new NullPointerException();
        }
        this.status = status;
    }

    public List<Discipline> getDisciplines() {
        return List.copyOf(disciplines);
    }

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
