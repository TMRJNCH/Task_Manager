package com.taskmanager.notification;

import com.taskmanager.Task;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * Интеграция с Telegram для отправки уведомлений о задачах
 */
public class TelegramNotifier {

    private final String botToken;
    private final String chatId;
    private static final String TELEGRAM_API_URL = "https://api.telegram.org/bot";

    /**
     * Конструктор
     * @param botToken Токен Telegram бота (получить у @BotFather)
     * @param chatId ID чата для отправки сообщений
     */
    public TelegramNotifier(String botToken, String chatId) {
        this.botToken = botToken;
        this.chatId = chatId;
    }

    /**
     * Отправить уведомление о новой задаче
     * @param task Задача для уведомления
     * @return true если отправка успешна
     */
    public boolean notifyNewTask(Task task) {
        String message = formatNewTaskMessage(task);
        return sendMessage(message);
    }

    /**
     * Отправить уведомление о завершении задачи
     * @param task Завершенная задача
     * @return true если отправка успешна
     */
    public boolean notifyTaskCompleted(Task task) {
        String message = String.format(
            "✅ Задача выполнена!\n\n" +
            "📌 %s\n" +
            "Приоритет: %s",
            task.getTitle(),
            getPriorityEmoji(task.getPriority())
        );
        return sendMessage(message);
    }

    /**
     * Отправить напоминание о задаче с близким дедлайном
     * @param task Задача с приближающимся сроком
     * @return true если отправка успешна
     */
    public boolean notifyDeadlineApproaching(Task task) {
        String message = String.format(
            "⏰ НАПОМИНАНИЕ!\n\n" +
            "Задача: %s\n" +
            "Срок: %s\n" +
            "Приоритет: %s\n\n" +
            "⚠️ Не забудьте выполнить!",
            task.getTitle(),
            task.getDueDate() != null ? task.getDueDate().toString() : "Не установлен",
            getPriorityEmoji(task.getPriority())
        );
        return sendMessage(message);
    }

    /**
     * Форматировать сообщение о новой задаче
     */
    private String formatNewTaskMessage(Task task) {
        StringBuilder message = new StringBuilder();
        message.append("📝 Новая задача создана!\n\n");
        message.append("📌 ").append(task.getTitle()).append("\n");

        if (task.getDescription() != null && !task.getDescription().isEmpty()) {
            message.append("📄 ").append(task.getDescription()).append("\n");
        }

        if (task.getDueDate() != null) {
            message.append("📅 Срок: ").append(task.getDueDate()).append("\n");
        }

        message.append("⭐ Приоритет: ").append(getPriorityEmoji(task.getPriority()));

        return message.toString();
    }

    /**
     * Получить эмодзи для приоритета
     */
    private String getPriorityEmoji(Task.Priority priority) {
        switch (priority) {
            case HIGH:
                return "🔴 Высокий";
            case MEDIUM:
                return "🟡 Средний";
            case LOW:
                return "🟢 Низкий";
            default:
                return "⚪ Не установлен";
        }
    }

    /**
     * Отправить сообщение в Telegram
     * @param text Текст сообщения
     * @return true если отправка успешна
     */
    private boolean sendMessage(String text) {
        try {
            String urlString = TELEGRAM_API_URL + botToken + "/sendMessage";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            String jsonPayload = String.format(
                "{\"chat_id\":\"%s\",\"text\":\"%s\",\"parse_mode\":\"HTML\"}",
                chatId,
                escapeJson(text)
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            return responseCode == 200;

        } catch (IOException e) {
            System.err.println("Ошибка отправки в Telegram: " + e.getMessage());
            return false;
        }
    }

    /**
     * Экранировать спецсимволы для JSON
     */
    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }

    /**
     * Проверить подключение к Telegram боту
     * @return true если бот доступен
     */
    public boolean testConnection() {
        try {
            String urlString = TELEGRAM_API_URL + botToken + "/getMe";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            int responseCode = conn.getResponseCode();
            return responseCode == 200;
        } catch (IOException e) {
            System.err.println("Ошибка проверки подключения: " + e.getMessage());
            return false;
        }
    }
}
