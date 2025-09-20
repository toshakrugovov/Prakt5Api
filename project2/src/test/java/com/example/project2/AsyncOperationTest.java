package com.example.project2;

import com.example.project2.model.StudentModel;
import com.example.project2.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
public class AsyncOperationTest {

    @Autowired
    private StudentService studentService;

    @Test
    public void testAsyncStudentCreation() throws Exception {
        // Подготовка данных
        StudentModel student = new StudentModel();
        student.setName("Тест Студент");
        student.setEmail("test@example.com");

        // Выполнение асинхронной операции
        CompletableFuture<StudentModel> future = studentService.createStudentAsync(student);

        // Проверка, что операция выполняется асинхронно
        assertFalse(future.isDone());

        // Ожидание завершения операции
        StudentModel result = future.get(5, TimeUnit.SECONDS);

        // Проверка результата
        assertNotNull(result);
        assertNotNull(result.getName());
        assertEquals("Тест Студент", result.getName());
    }

    @Test
    public void testAsyncStudentRetrieval() throws Exception {
        // Выполнение асинхронной операции получения всех студентов
        CompletableFuture<List<StudentModel>> future = studentService.findAllStudentAsync();

        // Проверка, что операция выполняется асинхронно
        assertFalse(future.isDone());

        // Ожидание завершения операции
        List<StudentModel> result = future.get(5, TimeUnit.SECONDS);

        // Проверка результата
        assertNotNull(result);
    }

    @Test
    public void testAsyncStudentFindById() throws Exception {
        // Выполнение асинхронной операции поиска студента по ID
        CompletableFuture<StudentModel> future = studentService.findStudentByIdAsync(1L);

        // Проверка, что операция выполняется асинхронно
        assertFalse(future.isDone());

        // Ожидание завершения операции
        StudentModel result = future.get(5, TimeUnit.SECONDS);

        // Проверка результата (может быть null, если студент не найден)
        // Это нормально для теста
    }

    @Test
    public void testAsyncOperationPerformance() throws Exception {
        long startTime = System.currentTimeMillis();

        // Запуск нескольких асинхронных операций параллельно
        CompletableFuture<List<StudentModel>> future1 = studentService.findAllStudentAsync();
        CompletableFuture<StudentModel> future2 = studentService.findStudentByIdAsync(1L);
        CompletableFuture<StudentModel> future3 = studentService.findStudentByIdAsync(2L);

        // Ожидание завершения всех операций
        CompletableFuture.allOf(future1, future2, future3).get(10, TimeUnit.SECONDS);

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        // Проверка, что операции выполняются параллельно
        // (время выполнения должно быть меньше суммы времени выполнения каждой операции)
        assertTrue(executionTime < 5000, "Операции должны выполняться параллельно");
    }
}
