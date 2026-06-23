package pro.sky.java.course2.examinerservice.service;

import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;

public interface ExaminerService {
    // Метод получения случайных вопросов
    Collection<Question> getQuestions(int amount);
}
