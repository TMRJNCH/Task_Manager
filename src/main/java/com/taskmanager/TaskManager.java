package com.taskmanager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Основной класс для управления задачами
 */
public class TaskManager {
    private List<Task> tasks;

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Добавить новую задачу
     */
    public Task addTask(String title) {
        Task task = new Task(title);
        tasks.add(task);
        return task;
    }

    /**
     * Добавить новую задачу с полными параметрами
     */
    public Task addTask(String title, String description, LocalDate dueDate, Task.Priority priority) {
        Task task = new Task(title, description, dueDate, priority);
        tasks.add(task);
        return task;
    }

    /**
     * Получить все задачи
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    /**
     * Найти задачу по ID
     */
    public Optional<Task> getTaskById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    /**
     * Удалить задачу по ID
     */
    public boolean deleteTask(String id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }

    /**
     * Получить незавершенные задачи
     */
    public List<Task> getIncompleteTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }

    /**
     * Получить завершенные задачи
     */
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }

    /**
     * Получить задачи по приоритету
     */
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    /**
     * Получить количество задач
     */
    public int getTaskCount() {
        return tasks.size();
    }

    public static void main(String[] args) {
        System.out.println("TaskManager v1.0.0 запущен!");

        TaskManager manager = new TaskManager();

        // Примеры использования
        Task task1 = manager.addTask("Сделать домашку");
        task1.setPriority(Task.Priority.HIGH);

        Task task2 = manager.addTask(
            "Купить продукты",
            "Молоко, хлеб, яйца",
            LocalDate.now().plusDays(1),
            Task.Priority.MEDIUM
        );

        System.out.println("Всего задач: " + manager.getTaskCount());
        System.out.println("Незавершенные задачи: " + manager.getIncompleteTasks().size());

        task1.markAsCompleted();
        System.out.println("После завершения первой задачи:");
        System.out.println("Завершенные: " + manager.getCompletedTasks().size());
        System.out.println("Незавершенные: " + manager.getIncompleteTasks().size());
    }
}
