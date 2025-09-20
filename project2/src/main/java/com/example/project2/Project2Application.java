package com.example.project2;

import com.example.project2.model.UserModel;
import com.example.project2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Project2Application implements CommandLineRunner {

    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(Project2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Создаем тестового пользователя admin
        if (userService.findByUsername("admin") == null) {
            UserModel admin = new UserModel();
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword("admin123");
            admin.setRole(UserModel.Role.ADMIN);
            userService.save(admin);
            System.out.println("✅ Создан тестовый пользователь: admin/admin123");
        }
        
        // Создаем тестового пользователя user
        if (userService.findByUsername("user") == null) {
            UserModel user = new UserModel();
            user.setUsername("user");
            user.setEmail("user@example.com");
            user.setPassword("user123");
            user.setRole(UserModel.Role.USER);
            userService.save(user);
            System.out.println("✅ Создан тестовый пользователь: user/user123");
        }
        
        System.out.println("🚀 Приложение запущено!");
        System.out.println("📖 Swagger UI: http://localhost:8888/swagger-ui.html");
        System.out.println("🧪 Тест API: http://localhost:8888/test.html");
    }
}
