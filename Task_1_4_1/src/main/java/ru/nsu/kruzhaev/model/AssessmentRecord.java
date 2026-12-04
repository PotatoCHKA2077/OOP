package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.PassStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AssessmentRecord {
    private final AssessmentType type;
    private final List<Grade> grades;
    private final List<PassStatus> passAttempts;

    public AssessmentRecord(AssessmentType type) {
        this.type = Objects.requireNonNull(type);
        grades = new ArrayList<>();
        passAttempts = new ArrayList<>();
    }

    public AssessmentType getType() {
        return type;
    }

    public void addGrade(Grade grade) {
        if (type == AssessmentType.CREDIT) {
            throw new IllegalStateException();
        }
        grades.add(Objects.requireNonNull(grade));
    }

    public Optional<Grade> getFinalGrade() {
        Grade last;
        if (grades.isEmpty()) {
            last = null;
        } else {
            last = grades.getLast();
        }
        return Optional.ofNullable(last);
    }

    public boolean hasRetakes() {
        if (type == AssessmentType.CREDIT) {
            return passAttempts.size() > 1;
        }

        return grades.size() > 1;
    }

    public List<Grade> getGrades() {
        return List.copyOf(grades);
    }

    public void setPassStatus(PassStatus passStatus) {
        if (type != AssessmentType.CREDIT) {
            throw new IllegalStateException();
        }
        passAttempts.add(Objects.requireNonNull(passStatus));
    }

    public Optional<PassStatus> getPassStatus() {
        PassStatus last;
        if (passAttempts.isEmpty()) {
            last = null;
        } else {
            last = passAttempts.getLast();
        }
        return Optional.ofNullable(last);
    }

    public List<PassStatus> getPassAttempts() {
        return List.copyOf(passAttempts);
    }
}
