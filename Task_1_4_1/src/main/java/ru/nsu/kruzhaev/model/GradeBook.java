package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.Grade;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GradeBook {
    private final List<Semester> semesters;

    public GradeBook() {
        semesters = new ArrayList<>();
    }

    public List<Semester> getSemesters() {
        return List.copyOf(semesters);
    }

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

    public Semester getSemester(int number) {
        for (Semester s : semesters) {
            if (s.getNumber() == number) {
                return s;
            }
        }
        return null;
    }

    public List<Discipline> getAllDisciplines() {
        List<Discipline> allDisciplines = new ArrayList<>();

        for (Semester s : semesters) {
            allDisciplines.addAll(s.getDisciplines());
        }

        return allDisciplines;
    }

    public List<AssessmentRecord> getAllAssessmentRecords() {
        List<AssessmentRecord> allAssessmentRecords = new ArrayList<>();

        for (Semester s : semesters) {
            for (Discipline d : s.getDisciplines()) {
                allAssessmentRecords.addAll(d.getAssessmentRecords());
            }
        }

        return allAssessmentRecords;
    }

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

    public Semester findSemester(int number) {
        for (Semester sem : semesters) {
            if (sem.getNumber() == number) {
                return sem;
            }
        }
        return null;
    }
}
