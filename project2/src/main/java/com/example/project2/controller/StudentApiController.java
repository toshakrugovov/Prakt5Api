package com.example.project2.controller;

import com.example.project2.model.StudentModel;
import com.example.project2.service.StudentService;
import com.example.project2.service.StudentServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/student")
@Tag(name = "Student Management", description = "API для управления студентами")
public class StudentApiController {

    private final StudentService studentService;

    public StudentApiController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(summary = "Получить всех студентов", description = "Возвращает список всех студентов")
    public List<StudentModel> getAllStudents() {
        return studentService.findAllStudent();
    }

    @GetMapping("/async")
    @Operation(summary = "Получить всех студентов асинхронно", description = "Возвращает список всех студентов асинхронно")
    public CompletableFuture<List<StudentModel>> getAllStudentsAsync() {
        return studentService.findAllStudentAsync();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить студента по ID", description = "Возвращает студента по указанному ID")
    public ResponseEntity<StudentModel> getStudentById(@PathVariable Long id) {
        StudentModel student = studentService.findStudentById(id);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/async")
    @Operation(summary = "Получить студента по ID асинхронно", description = "Возвращает студента по указанному ID асинхронно")
    public CompletableFuture<ResponseEntity<StudentModel>> getStudentByIdAsync(@PathVariable Long id) {
        return studentService.findStudentByIdAsync(id)
                .thenApply(student -> student != null ? ResponseEntity.ok(student) : ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Создать нового студента", description = "Создает нового студента")
    public StudentModel createStudent(@Valid @RequestBody StudentModel student) {
        return studentService.createStudent(student);
    }

    @PostMapping("/async")
    @Operation(summary = "Создать нового студента асинхронно", description = "Создает нового студента асинхронно")
    public CompletableFuture<StudentModel> createStudentAsync(@Valid @RequestBody StudentModel student) {
        return studentService.createStudentAsync(student);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить студента", description = "Обновляет существующего студента")
    public ResponseEntity<StudentModel> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentModel student) {
        student.setId(id);
        StudentModel updatedStudent = studentService.updateStudent(student);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить студента", description = "Удаляет студента по указанному ID")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
