package com.example.project2.controller;

import com.example.project2.dto.LoginRequest;
import com.example.project2.dto.LoginResponse;
import com.example.project2.model.UserModel;
import com.example.project2.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "API для аутентификации")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    @Operation(summary = "Вход в систему", description = "Аутентификация пользователя и получение токена")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        UserModel user = userService.findByUsername(loginRequest.getUsername());
        
        if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
            String token = UUID.randomUUID().toString(); // Простой токен
            return ResponseEntity.ok(new LoginResponse(token, user.getUsername(), user.getRole().name()));
        }
        
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/register")
    @Operation(summary = "Регистрация", description = "Регистрация нового пользователя")
    public ResponseEntity<UserModel> register(@Valid @RequestBody UserModel user) {
        UserModel savedUser = userService.save(user);
        savedUser.setPassword(null); // Не возвращаем пароль
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/logout")
    @Operation(summary = "Выход из системы", description = "Выходит из системы")
    public ResponseEntity<Map<String, String>> logout() {
        return ResponseEntity.ok(Map.of("message", "Успешный выход из системы"));
    }

    @GetMapping("/status")
    @Operation(summary = "Статус API", description = "Проверка работоспособности API")
    public ResponseEntity<Map<String, String>> status() {
        return ResponseEntity.ok(Map.of("status", "OK", "message", "API работает корректно"));
    }
}
