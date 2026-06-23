package pro.sky.java.course2.examinerservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;
    private final Random random = new Random();

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        int totalQuestions = questionService.getAll().size();

        // Нельзя выдать больше вопросов, чем есть в базе, или отрицательное число
        if (amount > totalQuestions || amount <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Запрошено некорректное количество вопросов. Всего доступно: " + totalQuestions);
        }

        Set<Question> examQuestions = new HashSet<>();

        // Цикл сбора уникальных вопросов
        while (examQuestions.size() < amount) {
            examQuestions.add(questionService.getRandomQuestion());
        }
        return examQuestions;
    }
}
