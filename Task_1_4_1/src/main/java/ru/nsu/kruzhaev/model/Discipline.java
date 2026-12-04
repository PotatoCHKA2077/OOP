package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.Grade;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Discipline {
    private final String name;
    private final int semester;
    private final List<AssessmentRecord> assessmentRecords;
    private Optional<Grade> finalGrade;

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

    public String getName() {
        return name;
    }

    public int getSemester() {
        return semester;
    }

    public List<AssessmentRecord> getAssessmentRecords() {
        return List.copyOf(assessmentRecords);
    }

    public void addAssessmentRecord(AssessmentRecord record) {
        if (record == null) {
            throw new NullPointerException();
        }
        assessmentRecords.add(record);
    }

    public Optional<Grade> getFinalGrade() {
        return finalGrade;
    }

    public void setFinalGrade(Grade finalGrade) {
        this.finalGrade = Optional.ofNullable(finalGrade);
    }
}
