package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {

    private JavaQuestionService out;

    @BeforeEach
    public void setUp() {
        out = new JavaQuestionService();
    }

    @Test
    public void shouldAddQuestionByTextAndAnswer() {
        Question result = out.add("Как Java-разработчик делает предложение девушке?",
                "public void marryMe(Girl girl) { if (girl.isHappy()) { this.status = MARRIED; } " +
                        "else { throw new BudgetExceededException(); } }");
        Question expected = new Question("Как Java-разработчик делает предложение девушке?",
                "public void marryMe(Girl girl) { if (girl.isHappy()) { this.status = MARRIED; } " +
                        "else { throw new BudgetExceededException(); } }");

        assertNotNull(result);
        assertEquals(expected, result);
        assertTrue(out.getAll().contains(expected));
    }

    @Test
    public void shouldAddQuestionByObject() {
        Question question = new Question("Почему программисты не любят природу?",
                "Там слишком много багов.");
        Question result = out.add(question);

        assertEquals(question, result);
        assertTrue(out.getAll().contains(question));
    }

    @Test
    public void shouldRemoveQuestion() {
        Question question = out.add("Из чего состоит программист на Java?",
                "Из кофе, ТЗ и желания поспать.");
        assertEquals(1, out.getAll().size());

        Question removed = out.remove(question);
        assertEquals(question, removed);
        assertTrue(out.getAll().isEmpty());
    }

    @Test
    public void shouldReturnAllQuestions() {
        Question q1 = out.add("Где программисты хранят свои вещи?",
                "В облаке, чтобы не занимать место в комнате.");
        Question q2 = out.add("Какая любимая музыка у программистов?",
                "Алгоритмы и блюз.");

        Collection<Question> result = out.getAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }

    @Test
    public void shouldReturnRandomQuestion() {
        Question q1 = out.add("Почему Java-разработчики не играют в прятки?",
                "Потому что хорошие специалисты всегда в дефиците и их сразу находят.");
        Question q2 = out.add("Что общего у плохого кода и американских горок?",
                "От обоих тошнит, но все равно приходится ехать до конца.");

        Question randomQuestion = out.getRandomQuestion();

        assertNotNull(randomQuestion);
        assertTrue(randomQuestion.equals(q1) || randomQuestion.equals(q2));
    }

    @Test
    public void shouldThrowExceptionWhenGetRandomFromEmptyList() {
        assertThrows(NoSuchElementException.class, () -> out.getRandomQuestion());
    }
}
