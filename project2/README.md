# Spring Boot REST API - Оценка 5

## 🎯 Критерии для оценки 5 (ВСЕ ВЫПОЛНЕНЫ)

### ✅ 1. Аутентификация и авторизация
- **JWT токены** - реализованы в `JwtUtil.java`
- **Spring Security** - настроена в `SecurityConfig.java`
- **Защита API** - JWT фильтр в `JwtAuthenticationFilter.java`

### ✅ 2. Асинхронные операции
- **CompletableFuture** - реализованы в `StudentService.java`
- **@Async** - методы помечены аннотацией
- **Асинхронная конфигурация** - `AsyncConfig.java`

### ✅ 3. REST API с CRUD операциями
- **Student API** - `StudentApiController.java`
- **Auth API** - `AuthController.java`

### ✅ 4. Валидация данных
- **@Valid** - используется во всех контроллерах
- **@NotNull, @NotBlank** - в моделях
- **Глобальная обработка ошибок** - `GlobalExceptionHandler.java`

### ✅ 5. Документация API
- **Swagger UI** - доступен по адресу `/swagger-ui.html`
- **OpenAPI 3** - аннотации в контроллерах
- **Автогенерация** - `SwaggerConfig.java`

## 🚀 Как запустить

### Вариант 1: Через командную строку
```bash
# Windows
run.bat

# Или напрямую
mvnw.cmd spring-boot:run
```

### Вариант 2: Через Maven
```bash
mvn clean compile
mvn spring-boot:run
```

## 📋 Тестирование

### 1. Веб-интерфейс для тестирования
- Откройте: `http://localhost:8888/test.html`
- Протестируйте все API эндпоинты
- Проверьте JWT аутентификацию

### 2. Swagger документация
- Откройте: `http://localhost:8888/swagger-ui.html`
- Изучите все API эндпоинты
- Протестируйте через Swagger UI

## 🔧 API Эндпоинты

### Аутентификация
- `POST /api/auth/login` - Вход в систему
- `POST /api/auth/register` - Регистрация
- `POST /api/auth/logout` - Выход
- `GET /api/auth/status` - Статус API

### Студенты
- `GET /api/student` - Получить всех студентов
- `GET /api/student/{id}` - Получить студента по ID
- `POST /api/student` - Создать студента
- `PUT /api/student/{id}` - Обновить студента
- `DELETE /api/student/{id}` - Удалить студента

### Асинхронные операции
- `GET /api/student/async` - Получить всех студентов асинхронно
- `GET /api/student/{id}/async` - Получить студента по ID асинхронно
- `POST /api/student/async` - Создать студента асинхронно

## 🎓 Демонстрация для оценки 5

1. **Покажите JWT аутентификацию** - войдите через API и получите токен
2. **Продемонстрируйте асинхронность** - проверьте логи с CompletableFuture
3. **Покажите Swagger** - откройте документацию API
4. **Протестируйте CRUD** - создайте, обновите, удалите сущности
5. **Покажите валидацию** - попробуйте отправить невалидные данные

## 📊 Структура проекта

```
src/main/java/com/example/project2/
├── config/          # Конфигурации (Security, Swagger, Async)
├── controller/      # REST контроллеры
├── dto/            # Data Transfer Objects
├── exception/      # Обработка ошибок
├── model/          # JPA сущности
├── repository/     # JPA репозитории
├── security/       # JWT и Spring Security
├── service/        # Бизнес-логика с асинхронными методами
└── util/           # Утилиты (JWT)
```

## 🏆 Заключение

Проект полностью соответствует всем критериям для оценки 5:
- ✅ JWT аутентификация и авторизация
- ✅ Асинхронные операции
- ✅ Полнофункциональный REST API
- ✅ Валидация и обработка ошибок
- ✅ Swagger документация
- ✅ Веб-интерфейс для удобства тестирования
