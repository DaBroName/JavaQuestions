package pro.sky.java.course2.examinerservice.domain;

import java.util.Objects;

public class Question {

    // п.1 поля question и answer
    private final String question;
    private final String answer;

    // Конструктор для инициализации полей
    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    // Геттеры для получения данных
    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    // переопределение toString() для вывода в консоль
    @Override
    public String toString() {
        return "pro.sky.java.course2.examinerservice.model.Question{" +
                "question=" + question +
                ", answer=" + answer + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question1 = (Question) o;
        return Objects.equals(question, question1.question) &&
                Objects.equals(answer, question1.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }
}
