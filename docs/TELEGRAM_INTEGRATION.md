# Интеграция TaskManager с Telegram

## Описание

TaskManager интегрирован с Telegram для отправки уведомлений о задачах. При создании новой задачи, изменении приоритета или приближении дедлайна пользователь получает уведомление в Telegram.

## Настройка

### Шаг 1: Создание Telegram бота

1. Откройте Telegram и найдите [@BotFather](https://t.me/BotFather)
2. Отправьте команду `/newbot`
3. Следуйте инструкциям:
   - Введите имя бота (например, "TaskManager Bot")
   - Введите username бота (должен заканчиваться на "bot", например, "my_taskmanager_bot")
4. BotFather выдаст вам **токен** в формате: `1234567890:ABCdefGHIjklMNOpqrsTUVwxyz`
5. **Сохраните этот токен!**

### Шаг 2: Получение Chat ID

1. Найдите вашего бота в Telegram (по username)
2. Отправьте боту любое сообщение (например, "привет")
3. Откройте в браузере:
   ```
   https://api.telegram.org/bot<ВАШ_ТОКЕН>/getUpdates
   ```
   Замените `<ВАШ_ТОКЕН>` на токен из Шага 1
4. Найдите в ответе значение `"chat":{"id":12345678}`
5. **Сохраните этот Chat ID!**

### Шаг 3: Настройка в коде

Создайте файл конфигурации `telegram.properties`:

```properties
# Telegram Bot Configuration
telegram.bot.token=1234567890:ABCdefGHIjklMNOpqrsTUVwxyz
telegram.chat.id=12345678
```

**⚠️ ВАЖНО**: Добавьте этот файл в `.gitignore`, чтобы не раскрывать токен!

```bash
echo "telegram.properties" >> .gitignore
```

## Использование

### Базовый пример

```java
import com.taskmanager.notification.TelegramNotifier;
import com.taskmanager.Task;
import java.time.LocalDate;

public class Example {
    public static void main(String[] args) {
        // Инициализация
        String botToken = "1234567890:ABCdefGHIjklMNOpqrsTUVwxyz";
        String chatId = "12345678";
        TelegramNotifier notifier = new TelegramNotifier(botToken, chatId);

        // Проверка подключения
        if (notifier.testConnection()) {
            System.out.println("✓ Telegram бот подключен!");
        } else {
            System.out.println("✗ Ошибка подключения к Telegram");
            return;
        }

        // Создание задачи
        Task task = new Task(
            "Сдать отчёт по проекту",
            "Подготовить презентацию и документацию",
            LocalDate.now().plusDays(3),
            Task.Priority.HIGH
        );

        // Отправка уведомления
        boolean sent = notifier.notifyNewTask(task);
        if (sent) {
            System.out.println("✓ Уведомление отправлено в Telegram");
        }
    }
}
```

### Интеграция с TaskManager

```java
import com.taskmanager.TaskManager;
import com.taskmanager.notification.TelegramNotifier;
import com.taskmanager.Task;

public class TaskManagerWithNotifications {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        TelegramNotifier notifier = new TelegramNotifier(
            System.getenv("TELEGRAM_BOT_TOKEN"),
            System.getenv("TELEGRAM_CHAT_ID")
        );

        // Добавление задачи с уведомлением
        Task task = manager.addTask("Купить продукты");
        task.setPriority(Task.Priority.HIGH);

        // Отправить уведомление
        notifier.notifyNewTask(task);

        // Отметить как выполненную и уведомить
        task.markAsCompleted();
        notifier.notifyTaskCompleted(task);
    }
}
```

### Напоминания о дедлайнах

```java
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DeadlineChecker {
    public static void checkDeadlines(TaskManager manager, TelegramNotifier notifier) {
        LocalDate today = LocalDate.now();

        for (Task task : manager.getIncompleteTasks()) {
            if (task.getDueDate() != null) {
                long daysUntilDeadline = ChronoUnit.DAYS.between(today, task.getDueDate());

                // Напомнить за 1 день до дедлайна
                if (daysUntilDeadline == 1) {
                    notifier.notifyDeadlineApproaching(task);
                }
            }
        }
    }
}
```

## Типы уведомлений

### 1. Новая задача

```java
notifier.notifyNewTask(task);
```

**Пример сообщения:**
```
📝 Новая задача создана!

📌 Сдать отчёт по проекту
📄 Подготовить презентацию и документацию
📅 Срок: 2025-12-09
⭐ Приоритет: 🔴 Высокий
```

### 2. Задача выполнена

```java
notifier.notifyTaskCompleted(task);
```

**Пример сообщения:**
```
✅ Задача выполнена!

📌 Купить продукты
Приоритет: 🟡 Средний
```

### 3. Приближение дедлайна

```java
notifier.notifyDeadlineApproaching(task);
```

**Пример сообщения:**
```
⏰ НАПОМИНАНИЕ!

Задача: Сдать отчёт
Срок: 2025-12-07
Приоритет: 🔴 Высокий

⚠️ Не забудьте выполнить!
```

## Тестирование

### Проверка подключения

```java
TelegramNotifier notifier = new TelegramNotifier(botToken, chatId);

if (notifier.testConnection()) {
    System.out.println("✓ Подключение успешно!");
} else {
    System.out.println("✗ Ошибка подключения");
}
```

### Тестовое уведомление

```java
Task testTask = new Task("Тестовая задача");
testTask.setPriority(Task.Priority.MEDIUM);
boolean sent = notifier.notifyNewTask(testTask);
System.out.println("Уведомление отправлено: " + sent);
```

## Обработка ошибок

```java
try {
    TelegramNotifier notifier = new TelegramNotifier(botToken, chatId);

    if (!notifier.testConnection()) {
        System.err.println("Не удалось подключиться к Telegram боту");
        System.err.println("Проверьте токен и chat ID");
        return;
    }

    boolean sent = notifier.notifyNewTask(task);
    if (!sent) {
        System.err.println("Не удалось отправить уведомление");
    }

} catch (Exception e) {
    System.err.println("Ошибка: " + e.getMessage());
    e.printStackTrace();
}
```

## Безопасность

### Хранение токенов

**❌ Плохо:**
```java
String token = "1234567890:ABCdefGHIjklMNOpqrsTUVwxyz"; // Не делайте так!
```

**✅ Хорошо:**
```java
// Используйте переменные окружения
String token = System.getenv("TELEGRAM_BOT_TOKEN");
String chatId = System.getenv("TELEGRAM_CHAT_ID");
```

### Установка переменных окружения

**Linux/Mac:**
```bash
export TELEGRAM_BOT_TOKEN="1234567890:ABCdefGHIjklMNOpqrsTUVwxyz"
export TELEGRAM_CHAT_ID="12345678"
```

**Windows:**
```cmd
set TELEGRAM_BOT_TOKEN=1234567890:ABCdefGHIjklMNOpqrsTUVwxyz
set TELEGRAM_CHAT_ID=12345678
```

## Ограничения

- Telegram API позволяет отправлять до 30 сообщений в секунду
- Максимальная длина сообщения: 4096 символов
- Требуется подключение к интернету

## Troubleshooting

### Проблема: "Unauthorized"
**Решение:** Проверьте правильность токена бота

### Проблема: "Bad Request: chat not found"
**Решение:** Убедитесь, что вы отправили боту хотя бы одно сообщение

### Проблема: Сообщения не приходят
**Решение:**
1. Проверьте Chat ID
2. Убедитесь, что бот не заблокирован
3. Проверьте подключение к интернету

### Проблема: "Connection refused"
**Решение:** Проверьте доступ к api.telegram.org (возможно блокируется файрволом)

## Примеры использования

### Автоматические напоминания

```java
import java.util.Timer;
import java.util.TimerTask;

public class AutoReminder {
    public static void startDailyReminders(TaskManager manager, TelegramNotifier notifier) {
        Timer timer = new Timer();

        // Проверять каждый день в 9:00
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                DeadlineChecker.checkDeadlines(manager, notifier);
            }
        }, 0, 24 * 60 * 60 * 1000); // 24 часа
    }
}
```

### Еженедельный отчет

```java
public void sendWeeklyReport(TaskManager manager, TelegramNotifier notifier) {
    int total = manager.getTaskCount();
    int completed = manager.getCompletedTasks().size();
    int incomplete = manager.getIncompleteTasks().size();

    String report = String.format(
        "📊 Еженедельный отчет\n\n" +
        "Всего задач: %d\n" +
        "✅ Выполнено: %d\n" +
        "⏳ Осталось: %d\n" +
        "📈 Прогресс: %.1f%%",
        total, completed, incomplete,
        (completed * 100.0 / total)
    );

    notifier.sendMessage(report);
}
```

## Дополнительные ресурсы

- [Telegram Bot API Documentation](https://core.telegram.org/bots/api)
- [BotFather - создание ботов](https://t.me/BotFather)
- [Примеры кода](../src/main/java/com/taskmanager/notification/)

---

**Версия документа:** 1.0.0
**Дата:** 2025-12-06
