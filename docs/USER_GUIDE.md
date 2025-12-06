# Руководство пользователя TaskManager

## Введение

### Назначение приложения

TaskManager - это система управления задачами, которая помогает организовать вашу работу, отслеживать прогресс выполнения задач и не забывать о важных делах.

### Для кого предназначено

Приложение разработано для:
- Студентов, которым нужно управлять учебными заданиями
- Профессионалов, планирующих рабочие задачи
- Всех, кто хочет повысить свою продуктивность

### Основные возможности

- ✅ Создание и управление задачами
- 📅 Установка сроков выполнения
- ⭐ Приоритизация задач (низкий, средний, высокий)
- ✔️ Отметка выполненных задач
- 🔍 Поиск и фильтрация задач
- 📊 Просмотр статистики

---

## Начало работы

### Установка приложения

#### Системные требования
- Java 11 или выше
- 50 МБ свободного места на диске

#### Шаги установки

1. **Скачайте приложение**
   ```bash
   git clone https://github.com/TMRJNCH/Task-Manager.git
   cd Task-Manager
   ```

2. **Соберите проект**
   ```bash
   ./gradlew build
   ```

3. **Запустите приложение**
   ```bash
   ./gradlew run
   ```

### Первый запуск

При первом запуске вы увидите приветственное сообщение:
```
TaskManager v1.0.0 запущен!
Всего задач: 0
```

---

## Основной функционал

### 1. Создание новой задачи

#### User Story
**Как пользователь, я хочу создать новую задачу, чтобы не забыть о важном деле.**

#### Инструкция

**Простое создание задачи:**

```java
// Создайте менеджер задач
TaskManager manager = new TaskManager();

// Добавьте простую задачу
Task task = manager.addTask("Купить продукты");
```

**Создание задачи с полными параметрами:**

```java
Task task = manager.addTask(
    "Сдать отчёт по проекту",           // Название
    "Подготовить презентацию и отчёт",  // Описание
    LocalDate.of(2025, 12, 15),         // Срок
    Task.Priority.HIGH                   // Приоритет
);
```

#### Результат
Задача создана и добавлена в список. Вы получите уникальный ID задачи для дальнейшей работы с ней.

---

### 2. Установка приоритета

#### User Story
**Как пользователь, я хочу установить приоритет задачи, чтобы понимать, что нужно сделать в первую очередь.**

#### Уровни приоритета

| Приоритет | Описание | Пример |
|-----------|----------|--------|
| **HIGH** (Высокий) | Срочные и важные задачи | Сдать экзамен завтра |
| **MEDIUM** (Средний) | Обычные задачи | Прочитать главу книги |
| **LOW** (Низкий) | Несрочные задачи | Разобрать старые фотографии |

#### Инструкция

```java
// Установить высокий приоритет
task.setPriority(Task.Priority.HIGH);

// Проверить текущий приоритет
Task.Priority currentPriority = task.getPriority();
System.out.println("Приоритет: " + currentPriority);
```

---

### 3. Установка сроков выполнения

#### User Story
**Как пользователь, я хочу установить срок выполнения задачи, чтобы успеть сделать её вовремя.**

#### Инструкция

```java
import java.time.LocalDate;

// Установить срок на следующую неделю
LocalDate nextWeek = LocalDate.now().plusDays(7);
task.setDueDate(nextWeek);

// Установить конкретную дату
task.setDueDate(LocalDate.of(2025, 12, 31));

// Проверить срок
LocalDate dueDate = task.getDueDate();
System.out.println("Срок выполнения: " + dueDate);
```

#### Пример
```
Задача: Подготовить презентацию
Срок: 2025-12-15
Сегодня: 2025-12-06
Осталось дней: 9
```

---

### 4. Отметка задачи как выполненной

#### User Story
**Как пользователь, я хочу отметить задачу как выполненную, чтобы видеть свой прогресс.**

#### Инструкция

```java
// Отметить задачу как выполненную
task.markAsCompleted();

// Проверить статус
if (task.isCompleted()) {
    System.out.println("✓ Задача выполнена!");
} else {
    System.out.println("○ Задача ещё не выполнена");
}
```

---

### 5. Просмотр всех задач

#### User Story
**Как пользователь, я хочу видеть все свои задачи, чтобы планировать свой день.**

#### Инструкция

```java
// Получить все задачи
List<Task> allTasks = manager.getAllTasks();

// Вывести список
System.out.println("Всего задач: " + allTasks.size());
for (Task t : allTasks) {
    System.out.println(t);
}
```

#### Пример вывода
```
Всего задач: 3
Task{id='TASK-001', title='Купить продукты', priority=MEDIUM, completed=false}
Task{id='TASK-002', title='Сдать отчёт', priority=HIGH, completed=false}
Task{id='TASK-003', title='Позвонить другу', priority=LOW, completed=true}
```

---

### 6. Фильтрация задач

#### По статусу выполнения

```java
// Только незавершенные задачи
List<Task> todo = manager.getIncompleteTasks();
System.out.println("Нужно выполнить: " + todo.size());

// Только завершенные задачи
List<Task> done = manager.getCompletedTasks();
System.out.println("Уже выполнено: " + done.size());
```

#### По приоритету

```java
// Только важные задачи
List<Task> urgent = manager.getTasksByPriority(Task.Priority.HIGH);
System.out.println("Срочных задач: " + urgent.size());

for (Task t : urgent) {
    System.out.println("⚠️ " + t.getTitle());
}
```

---

### 7. Поиск задачи по ID

#### Инструкция

```java
// Найти задачу по ID
String taskId = "TASK-1733497200000";
Optional<Task> foundTask = manager.getTaskById(taskId);

if (foundTask.isPresent()) {
    Task task = foundTask.get();
    System.out.println("Найдена: " + task.getTitle());
} else {
    System.out.println("Задача не найдена");
}
```

---

### 8. Удаление задачи

#### User Story
**Как пользователь, я хочу удалить задачу, которая мне больше не нужна.**

#### Инструкция

```java
// Удалить по ID
boolean deleted = manager.deleteTask("TASK-001");

if (deleted) {
    System.out.println("✓ Задача удалена");
} else {
    System.out.println("✗ Не удалось удалить задачу");
}
```

---

## Дополнительно

### Управление профилем

*В разработке* - функция будет добавлена в версии 2.0

### Настройки приложения

*В разработке* - планируется добавить:
- Темы оформления
- Язык интерфейса
- Напоминания

---

## Частые вопросы (FAQ)

### Как изменить название задачи?

```java
task.setTitle("Новое название");
```

### Как добавить описание к задаче?

```java
task.setDescription("Подробное описание того, что нужно сделать");
```

### Как узнать, сколько у меня задач?

```java
int count = manager.getTaskCount();
System.out.println("Всего задач: " + count);
```

### Можно ли изменить приоритет существующей задачи?

Да! Используйте метод `setPriority()`:
```java
task.setPriority(Task.Priority.HIGH);
```

### Как посмотреть только важные задачи?

```java
List<Task> important = manager.getTasksByPriority(Task.Priority.HIGH);
```

### Что делать, если забыл ID задачи?

Просмотрите все задачи:
```java
for (Task t : manager.getAllTasks()) {
    System.out.println(t.getId() + ": " + t.getTitle());
}
```

---

## Советы по эффективному использованию

### 🎯 Планирование дня

1. Утром просмотрите все незавершенные задачи
2. Отсортируйте их по приоритету
3. Начните с задач высокого приоритета
4. Отмечайте выполненные задачи

### 📊 Контроль прогресса

```java
int total = manager.getTaskCount();
int done = manager.getCompletedTasks().size();
double progress = (done * 100.0) / total;
System.out.println("Прогресс: " + progress + "%");
```

### ⏰ Управление дедлайнами

Проверяйте задачи с близкими сроками:
```java
LocalDate tomorrow = LocalDate.now().plusDays(1);
for (Task t : manager.getIncompleteTasks()) {
    if (t.getDueDate() != null && t.getDueDate().isBefore(tomorrow)) {
        System.out.println("⚠️ СРОЧНО: " + t.getTitle());
    }
}
```

---

## Получение помощи

### Техническая поддержка

- GitHub Issues: https://github.com/TMRJNCH/Task-Manager/issues
- Email: support@taskmanager.example.com

### Сообщество

- Форум пользователей: *в разработке*
- FAQ: см. раздел выше

### Обновления

Следите за обновлениями в файле `CHANGELOG.md`

---

## Версия документа

- Версия: 1.0.0
- Дата: 2025-12-06
- Для приложения: TaskManager 1.0.0
