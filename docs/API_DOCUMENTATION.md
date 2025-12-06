# TaskManager REST API Документация

## Обзор

REST API для управления задачами в системе TaskManager. API позволяет создавать, получать, обновлять и удалять задачи.

**Base URL**: `http://localhost:8080/api`

**Формат данных**: JSON

**Авторизация**: API Key (в заголовке `X-API-Key`)

## Endpoints

### 1. Создание задачи

**POST** `/api/tasks`

Создает новую задачу в системе.

#### Request Headers
```
Content-Type: application/json
X-API-Key: your-api-key-here
```

#### Request Body
```json
{
  "title": "Сдать отчёт",
  "description": "Подготовить и сдать отчёт по проекту",
  "due_date": "2025-12-15",
  "priority": "high"
}
```

#### Response (201 Created)
```json
{
  "id": "TASK-1733497200000",
  "title": "Сдать отчёт",
  "description": "Подготовить и сдать отчёт по проекту",
  "due_date": "2025-12-15",
  "priority": "high",
  "completed": false
}
```

#### Пример с cURL
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "X-API-Key: demo-api-key-12345" \
  -d '{
    "title": "Сдать отчёт",
    "description": "Подготовить и сдать отчёт по проекту",
    "due_date": "2025-12-15",
    "priority": "high"
  }'
```

#### Пример с Postman
1. Создайте новый POST запрос
2. URL: `http://localhost:8080/api/tasks`
3. Headers:
   - `Content-Type`: `application/json`
   - `X-API-Key`: `demo-api-key-12345`
4. Body (raw JSON):
   ```json
   {
     "title": "Сдать отчёт",
     "due_date": "2025-12-15",
     "priority": "high"
   }
   ```

---

### 2. Получение всех задач

**GET** `/api/tasks`

Возвращает список всех задач.

#### Request Headers
```
X-API-Key: your-api-key-here
```

#### Query Parameters (опционально)
- `status` - фильтр по статусу (`completed`, `incomplete`)
- `priority` - фильтр по приоритету (`low`, `medium`, `high`)

#### Response (200 OK)
```json
{
  "tasks": [
    {
      "id": "TASK-1733497200000",
      "title": "Сдать отчёт",
      "description": "Подготовить и сдать отчёт по проекту",
      "due_date": "2025-12-15",
      "priority": "high",
      "completed": false
    },
    {
      "id": "TASK-1733497201000",
      "title": "Купить продукты",
      "description": "Молоко, хлеб, яйца",
      "due_date": "2025-12-07",
      "priority": "medium",
      "completed": false
    }
  ],
  "count": 2
}
```

#### Пример с cURL
```bash
curl -X GET http://localhost:8080/api/tasks \
  -H "X-API-Key: demo-api-key-12345"

# С фильтрацией по приоритету
curl -X GET "http://localhost:8080/api/tasks?priority=high" \
  -H "X-API-Key: demo-api-key-12345"
```

---

### 3. Получение задачи по ID

**GET** `/api/tasks/{id}`

Возвращает информацию о конкретной задаче.

#### Request Headers
```
X-API-Key: your-api-key-here
```

#### Response (200 OK)
```json
{
  "id": "TASK-1733497200000",
  "title": "Сдать отчёт",
  "description": "Подготовить и сдать отчёт по проекту",
  "due_date": "2025-12-15",
  "priority": "high",
  "completed": false
}
```

#### Response (404 Not Found)
```json
{
  "error": "Task not found",
  "message": "Задача с ID 'TASK-123' не найдена"
}
```

#### Пример с cURL
```bash
curl -X GET http://localhost:8080/api/tasks/TASK-1733497200000 \
  -H "X-API-Key: demo-api-key-12345"
```

---

### 4. Обновление задачи

**PUT** `/api/tasks/{id}`

Обновляет существующую задачу.

#### Request Headers
```
Content-Type: application/json
X-API-Key: your-api-key-here
```

#### Request Body
```json
{
  "title": "Сдать отчёт (обновлено)",
  "description": "Срочно сдать отчёт",
  "priority": "high",
  "completed": true
}
```

#### Response (200 OK)
```json
{
  "id": "TASK-1733497200000",
  "title": "Сдать отчёт (обновлено)",
  "description": "Срочно сдать отчёт",
  "due_date": "2025-12-15",
  "priority": "high",
  "completed": true
}
```

---

### 5. Удаление задачи

**DELETE** `/api/tasks/{id}`

Удаляет задачу из системы.

#### Request Headers
```
X-API-Key: your-api-key-here
```

#### Response (200 OK)
```json
{
  "success": true,
  "message": "Задача успешно удалена"
}
```

#### Response (404 Not Found)
```json
{
  "error": "Task not found",
  "message": "Задача с ID 'TASK-123' не найдена"
}
```

#### Пример с cURL
```bash
curl -X DELETE http://localhost:8080/api/tasks/TASK-1733497200000 \
  -H "X-API-Key: demo-api-key-12345"
```

---

## Коды ответов

| Код | Описание |
|-----|----------|
| 200 | OK - Запрос выполнен успешно |
| 201 | Created - Ресурс успешно создан |
| 400 | Bad Request - Неверный формат запроса |
| 401 | Unauthorized - Неверный API ключ |
| 404 | Not Found - Ресурс не найден |
| 500 | Internal Server Error - Внутренняя ошибка сервера |

## Модель данных

### Task Object

| Поле | Тип | Обязательное | Описание |
|------|-----|--------------|----------|
| id | string | Да (авто) | Уникальный идентификатор задачи |
| title | string | Да | Название задачи |
| description | string | Нет | Подробное описание |
| due_date | string (ISO 8601) | Нет | Срок выполнения (YYYY-MM-DD) |
| priority | string | Нет | Приоритет: `low`, `medium`, `high` |
| completed | boolean | Да (авто) | Статус выполнения |

## Примеры ошибок

### Неверный API ключ
```json
{
  "error": "Unauthorized",
  "message": "Invalid API key"
}
```

### Неверный формат данных
```json
{
  "error": "Bad Request",
  "message": "Field 'title' is required"
}
```

## Тестирование в Postman

### Коллекция Postman

1. Импортируйте коллекцию: `postman/TaskManager_API.json`
2. Настройте переменные окружения:
   - `base_url`: `http://localhost:8080`
   - `api_key`: `demo-api-key-12345`
3. Запустите тесты

### Примеры тестов

```javascript
// Проверка успешного создания задачи
pm.test("Status code is 201", function () {
    pm.response.to.have.status(201);
});

pm.test("Task has required fields", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData).to.have.property('id');
    pm.expect(jsonData).to.have.property('title');
    pm.expect(jsonData.completed).to.eql(false);
});
```

## Безопасность

- Используйте HTTPS в продакшене
- API ключ должен быть секретным
- Ограничьте количество запросов (rate limiting)
- Валидируйте все входящие данные

## Примечания

- Все даты в формате ISO 8601 (YYYY-MM-DD)
- API использует JSON для всех запросов и ответов
- Временная зона: UTC
- Тестовый API ключ: `demo-api-key-12345` (только для разработки)
