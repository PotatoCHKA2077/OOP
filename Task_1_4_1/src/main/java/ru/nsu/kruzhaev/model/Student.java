package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.EducationForm;

public class Student {
    private final String fullName;
    private final int gradeBookNumber;
    private EducationForm educationForm;
    private final GradeBook gradeBook;
    private int currentSemester;

    public Student(String fullName, int gradeBookNumber, EducationForm educationForm,
                   GradeBook gradeBook, int currentSemester) {
        if (fullName == null || educationForm == null || gradeBook == null) {
            throw new NullPointerException();
        }

        this.fullName = fullName;
        this.gradeBookNumber = gradeBookNumber;
        this.educationForm = educationForm;
        this.gradeBook = gradeBook;
        this.currentSemester = currentSemester;
    }

    public String getFullName() {
        return fullName;
    }

    public int getGradeBookNumber() {
        return gradeBookNumber;
    }

    public EducationForm getEducationForm() {
        return educationForm;
    }

    public GradeBook getGradeBook() {
        return gradeBook;
    }

    public int getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
    }

    public void setEducationForm(EducationForm educationForm) {
        if (educationForm == null) {
            throw new NullPointerException();
        }
        this.educationForm = educationForm;
    }
}
