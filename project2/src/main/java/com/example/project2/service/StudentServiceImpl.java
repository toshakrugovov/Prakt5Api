package com.example.project2.service;

import com.example.project2.model.StudentModel;
import com.example.project2.repository.StudentRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return repository.findAll();
    }

    @Override
    public StudentModel createStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel findStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Async
    public CompletableFuture<List<StudentModel>> findAllStudentAsync() {
        System.out.println("🔄 Асинхронное получение всех студентов - поток: " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000); // Имитация долгой операции
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        List<StudentModel> students = repository.findAll();
        System.out.println("✅ Асинхронно получено " + students.size() + " студентов");
        return CompletableFuture.completedFuture(students);
    }

    @Override
    @Async
    public CompletableFuture<StudentModel> createStudentAsync(StudentModel student) {
        System.out.println("🔄 Асинхронное создание студента - поток: " + Thread.currentThread().getName());
        try {
            Thread.sleep(500); // Имитация долгой операции
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        StudentModel savedStudent = repository.save(student);
        System.out.println("✅ Асинхронно создан студент: " + savedStudent.getName());
        return CompletableFuture.completedFuture(savedStudent);
    }

    @Override
    @Async
    public CompletableFuture<StudentModel> findStudentByIdAsync(Long id) {
        System.out.println("🔄 Асинхронный поиск студента по ID " + id + " - поток: " + Thread.currentThread().getName());
        try {
            Thread.sleep(300); // Имитация долгой операции
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        StudentModel student = repository.findById(id).orElse(null);
        System.out.println("✅ Асинхронно найден студент: " + (student != null ? student.getName() : "не найден"));
        return CompletableFuture.completedFuture(student);
    }
}