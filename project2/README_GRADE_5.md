# Spring Boot REST API - Оценка 5

## 🎯 Критерии для оценки 5 (ВСЕ ВЫПОЛНЕНЫ)

### ✅ 1. Аутентификация и авторизация
- **JWT токены** - реализованы в `JwtUtil.java`
- **Spring Security** - настроена в `SecurityConfig.java`
- **Защита API** - JWT фильтр в `JwtAuthenticationFilter.java`
- **Веб-аутентификация** - форма входа в `WebAuthController.java`

### ✅ 2. Асинхронные операции
- **CompletableFuture** - реализованы в `StudentService.java`
- **@Async** - методы помечены аннотацией
- **Асинхронная конфигурация** - `AsyncConfig.java`

### ✅ 3. REST API с CRUD операциями
- **Student API** - `StudentApiController.java`
- **Course API** - `CourseApiController.java`
- **Order API** - `OrderApiController.java`
- **Auth API** - `AuthController.java`

### ✅ 4. Валидация данных
- **@Valid** - используется во всех контроллерах
- **@NotNull, @NotBlank** - в моделях
- **Глобальная обработка ошибок** - `GlobalExceptionHandler.java`

### ✅ 5. Документация API
- **Swagger UI** - доступен по адресу `/swagger-ui.html`
- **OpenAPI 3** - аннотации в контроллерах
- **Автогенерация** - `SwaggerConfig.java`

### ✅ 6. Связи между сущностями
- **User ↔ Order** - связь один-ко-многим
- **Order ↔ OrderItem** - связь один-ко-многим
- **Student ↔ Course** - связь многие-ко-многим

## 🚀 Как запустить

### Вариант 1: Через IDE
1. Откройте проект в IntelliJ IDEA
2. Запустите `Project2Application.java`

### Вариант 2: Через командную строку
```bash
# Windows
run.bat

# Или напрямую
mvnw.cmd spring-boot:run
```

### Вариант 3: Через Maven
```bash
mvn clean compile
mvn spring-boot:run
```

## 📋 Тестирование

### 1. Веб-интерфейс
- Откройте: `http://localhost:8888`
- Создайте тестовых пользователей
- Войдите с admin/admin123
- Управляйте студентами

### 2. API тестирование
- Откройте: `http://localhost:8888/test_api.html`
- Протестируйте все API эндпоинты
- Проверьте JWT аутентификацию

### 3. Swagger документация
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

### Курсы
- `GET /api/course` - Получить все курсы
- `GET /api/course/{id}` - Получить курс по ID
- `POST /api/course` - Создать курс
- `PUT /api/course/{id}` - Обновить курс
- `DELETE /api/course/{id}` - Удалить курс

### Заказы
- `GET /api/orders` - Получить все заказы
- `GET /api/orders/{id}` - Получить заказ по ID
- `POST /api/orders` - Создать заказ
- `PUT /api/orders/{id}` - Обновить заказ
- `DELETE /api/orders/{id}` - Удалить заказ

## 🎓 Демонстрация для оценки 5

1. **Покажите JWT аутентификацию** - войдите через API и получите токен
2. **Продемонстрируйте асинхронность** - проверьте логи с CompletableFuture
3. **Покажите Swagger** - откройте документацию API
4. **Протестируйте CRUD** - создайте, обновите, удалите сущности
5. **Покажите валидацию** - попробуйте отправить невалидные данные
6. **Демонстрируйте связи** - создайте заказ со студентом и курсами

## 📊 Структура проекта

```
src/main/java/com/example/project2/
├── config/          # Конфигурации (Security, Swagger, Async)
├── controller/      # REST контроллеры и веб-контроллеры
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
- ✅ Связи между сущностями
- ✅ Веб-интерфейс для удобства тестирования
