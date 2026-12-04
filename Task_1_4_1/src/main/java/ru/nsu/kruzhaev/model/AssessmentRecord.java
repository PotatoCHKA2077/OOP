package ru.nsu.kruzhaev.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import ru.nsu.kruzhaev.enums.AssessmentType;
import ru.nsu.kruzhaev.enums.Grade;
import ru.nsu.kruzhaev.enums.PassStatus;

/**
 * Класс точки контроля.
 */
public class AssessmentRecord {
    private final AssessmentType type;
    private final List<Grade> grades;
    private final List<PassStatus> passAttempts;

    /**
     * Конструктор класса.
     *
     * @param type тип контрольной точки.
     */
    public AssessmentRecord(AssessmentType type) {
        this.type = Objects.requireNonNull(type);
        grades = new ArrayList<>();
        passAttempts = new ArrayList<>();
    }

    /**
     * Возвращает тип.
     *
     * @return Тип контрольной точки.
     */
    public AssessmentType getType() {
        return type;
    }

    /**
     * Добавляет оценку (попытку).
     *
     * @param grade Оценка.
     */
    public void addGrade(Grade grade) {
        if (type == AssessmentType.CREDIT) {
            throw new IllegalStateException();
        }
        grades.add(Objects.requireNonNull(grade));
    }

    /**
     * Возвращает последнюю оценку.
     *
     * @return Последняя оценка.
     */
    public Optional<Grade> getFinalGrade() {
        Grade last;
        if (grades.isEmpty()) {
            last = null;
        } else {
            last = grades.getLast();
        }
        return Optional.ofNullable(last);
    }

    /**
     * Проверяет на наличие пересдач.
     *
     * @return есть ли пересдачи.
     */
    public boolean hasRetakes() {
        if (type == AssessmentType.CREDIT) {
            return passAttempts.size() > 1;
        }

        return grades.size() > 1;
    }

    /**
     * Возвращает список всех оценок (попыток).
     *
     * @return Список всех оценок.
     */
    public List<Grade> getGrades() {
        return List.copyOf(grades);
    }

    /**
     * Изменяет статус зачета, используется только для зачета.
     *
     * @param passStatus Новый статус зачета.
     */
    public void setPassStatus(PassStatus passStatus) {
        if (type != AssessmentType.CREDIT) {
            throw new IllegalStateException();
        }
        passAttempts.add(Objects.requireNonNull(passStatus));
    }

    /**
     * Возвращает статус зачета.
     *
     * @return Статус зачета.
     */
    public Optional<PassStatus> getPassStatus() {
        PassStatus last;
        if (passAttempts.isEmpty()) {
            last = null;
        } else {
            last = passAttempts.getLast();
        }
        return Optional.ofNullable(last);
    }

    /**
     * Возвращает все попытки зачета.
     *
     * @return Все попытки зачета.
     */
    public List<PassStatus> getPassAttempts() {
        return List.copyOf(passAttempts);
    }
}
