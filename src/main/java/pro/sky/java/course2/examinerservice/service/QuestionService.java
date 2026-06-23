package pro.sky.java.course2.examinerservice.service;

import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;

public interface QuestionService {
    // Добавить вопрос, передав отдельно текст вопроса и ответа
    Question add(String question, String answer);

    // Добавить вопрос, передав готовый объект
    Question add(Question question);

    // Удалить конкретный вопрос из хранилища
    Question remove(Question question);

    // Получить все существующие вопросы
    Collection<Question> getAll();

    // Возвратить один случайный вопрос из хранилища
    Question getRandomQuestion();
}
