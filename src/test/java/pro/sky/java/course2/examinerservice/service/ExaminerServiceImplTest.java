package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.examinerservice.domain.Question;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionServiceMock;

    @InjectMocks
    private ExaminerServiceImpl out;

    private final Question q1 = new Question("Что общего у Java и урагана?",
            "Оба могут мгновенно уничтожить твою архитектуру, если ты не готов.");
    private final Question q2 = new Question("Какое любимое блюдо у разработчиков?",
            "Спагетти-код под соусом из костылей.");
    private final Question q3 = new Question("ПочемуSenior-разработчики так спокойно спят?",
            "Они знают, что все баги уже написаны Junior-ами.");

    @Test
    public void shouldReturnRequestedAmountOfUniqueQuestions() {
        // Настраиваем мок
        when(questionServiceMock.getAll()).thenReturn(List.of(q1, q2, q3));

        // Моделируем выдачу случайных вопросов
        when(questionServiceMock.getRandomQuestion()).thenReturn(q1, q2, q1, q3);

        // Запрашиваем 3 вопроса
        Collection<Question> result = out.getQuestions(3);

        assertEquals(3, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
        assertTrue(result.contains(q3));

        // Проверяем, что метод getRandomQuestion был вызван ровно 4 раза
        // так как в третий раз выпал дубликат q1, и цикл пошел на 4-й круг
        verify(questionServiceMock, times(4)).getRandomQuestion();
    }

    @Test
    public void shouldThrowExceptionWhenAmountIsGreaterThanTotalQuestions() {
        when(questionServiceMock.getAll()).thenReturn(List.of(q1, q2));

        assertThrows(ResponseStatusException.class, () -> out.getQuestions(3));
    }

    @Test
    public void shouldThrowExceptionWhenAmountIsNegativeOrZero() {
        when(questionServiceMock.getAll()).thenReturn(List.of(q1, q2));

        assertThrows(ResponseStatusException.class, () -> out.getQuestions(0));
        assertThrows(ResponseStatusException.class, () -> out.getQuestions(-1));
    }
}
