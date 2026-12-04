package ru.nsu.kruzhaev.model;

import ru.nsu.kruzhaev.enums.EducationForm;

/**
 * Класс студента.
 */
public class Student {
    private final String fullName;
    private final int gradeBookNumber;
    private EducationForm educationForm;
    private final GradeBook gradeBook;
    private int currentSemester;

    /**
     * Конструктор.
     *
     * @param fullName ФИО.
     * @param gradeBookNumber номер зачетки.
     * @param educationForm форма обучения.
     * @param gradeBook объект зачетки.
     * @param currentSemester текущий семестр.
     */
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

    /**
     * Возвращает ФИО.
     *
     * @return ФИО.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Возвращает номер зачетки.
     *
     * @return номер зачетки.
     */
    public int getGradeBookNumber() {
        return gradeBookNumber;
    }

    /**
     * Возвращает форму обучения.
     *
     * @return форма обучения.
     */
    public EducationForm getEducationForm() {
        return educationForm;
    }

    /**
     * Возвращает зачетку.
     *
     * @return зачетка.
     */
    public GradeBook getGradeBook() {
        return gradeBook;
    }

    /**
     * Возвращает номер текущего семестра.
     *
     * @return номер текущего семестра.
     */
    public int getCurrentSemester() {
        return currentSemester;
    }

    /**
     * Меняет номер текущего семестра.
     *
     * @param currentSemester номер текущего семестра.
     */
    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
    }

    /**
     * Меняет форму обучения.
     *
     * @param educationForm форма обучения.
     */
    public void setEducationForm(EducationForm educationForm) {
        if (educationForm == null) {
            throw new NullPointerException();
        }
        this.educationForm = educationForm;
    }
}
