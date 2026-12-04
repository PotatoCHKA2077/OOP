package ru.nsu.kruzhaev.enums;

public enum Grade {
    EXCELLENT(5),
    GOOD(4),
    SATISFACTORY(3),
    UNSATISFACTORY(2);

    private final int value;

    Grade(int grade) {
        value = grade;
    }

    public int getValue() {
        return value;
    }
}
