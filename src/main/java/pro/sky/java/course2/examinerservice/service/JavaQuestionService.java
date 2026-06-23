package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    // Хранилище уникальных вопросов в оперативной памяти
    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        questions.remove(question);
        return question;
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new NoSuchElementException("Список вопросов пуст.");
        }

        // Преобразуем Set в List для доступа по случайному индексу
        List<Question> questionList = new ArrayList<>(questions);

        // random.nextInt(число) возвращает случайное число от 0 (включительно)
        // до текущего числа сохраненных вопросов (не включая его)
        int randomIndex = random.nextInt(questionList.size());

        return questionList.get(randomIndex);
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(questions);
    }

}
