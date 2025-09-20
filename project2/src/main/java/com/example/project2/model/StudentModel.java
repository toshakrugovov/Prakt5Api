package com.example.project2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "students")
public class StudentModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Имя студента обязательно")
    @Size(min = 2, max = 100, message = "Имя студента должно содержать от 2 до 100 символов")
    @Column(nullable = false)
    private String name;
    
    @Email(message = "Некорректный email")
    @NotBlank(message = "Email обязателен")
    @Column(nullable = false, unique = true)
    private String email;
    
    // Конструкторы
    public StudentModel() {}
    
    public StudentModel(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}