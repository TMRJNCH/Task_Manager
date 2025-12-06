package com.taskmanager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для класса TaskManager
 */
public class TaskManagerTest {

    private TaskManager manager;

    @BeforeEach
    public void setUp() {
        manager = new TaskManager();
    }

    @Test
    public void testAddTask() {
        Task task = manager.addTask("Новая задача");
        assertNotNull(task);
        assertEquals("Новая задача", task.getTitle());
        assertEquals(1, manager.getTaskCount());
    }

    @Test
    public void testAddTaskWithFullParameters() {
        LocalDate dueDate = LocalDate.now().plusDays(3);
        Task task = manager.addTask(
            "Важная задача",
            "Описание",
            dueDate,
            Task.Priority.HIGH
        );

        assertEquals("Важная задача", task.getTitle());
        assertEquals("Описание", task.getDescription());
        assertEquals(Task.Priority.HIGH, task.getPriority());
        assertEquals(1, manager.getTaskCount());
    }

    @Test
    public void testGetAllTasks() {
        manager.addTask("Задача 1");
        manager.addTask("Задача 2");
        manager.addTask("Задача 3");

        List<Task> tasks = manager.getAllTasks();
        assertEquals(3, tasks.size());
    }

    @Test
    public void testGetTaskById() {
        Task task = manager.addTask("Тестовая задача");
        String taskId = task.getId();

        Optional<Task> foundTask = manager.getTaskById(taskId);
        assertTrue(foundTask.isPresent());
        assertEquals("Тестовая задача", foundTask.get().getTitle());
    }

    @Test
    public void testGetTaskByIdNotFound() {
        Optional<Task> foundTask = manager.getTaskById("non-existent-id");
        assertFalse(foundTask.isPresent());
    }

    @Test
    public void testDeleteTask() {
        Task task = manager.addTask("Задача для удаления");
        String taskId = task.getId();

        assertEquals(1, manager.getTaskCount());
        boolean deleted = manager.deleteTask(taskId);
        assertTrue(deleted);
        assertEquals(0, manager.getTaskCount());
    }

    @Test
    public void testDeleteTaskNotFound() {
        boolean deleted = manager.deleteTask("non-existent-id");
        assertFalse(deleted);
    }

    @Test
    public void testGetIncompleteTasks() {
        Task task1 = manager.addTask("Задача 1");
        Task task2 = manager.addTask("Задача 2");
        Task task3 = manager.addTask("Задача 3");

        task1.markAsCompleted();

        List<Task> incompleteTasks = manager.getIncompleteTasks();
        assertEquals(2, incompleteTasks.size());
        assertFalse(incompleteTasks.contains(task1));
    }

    @Test
    public void testGetCompletedTasks() {
        Task task1 = manager.addTask("Задача 1");
        Task task2 = manager.addTask("Задача 2");

        task1.markAsCompleted();
        task2.markAsCompleted();

        List<Task> completedTasks = manager.getCompletedTasks();
        assertEquals(2, completedTasks.size());
    }

    @Test
    public void testGetTasksByPriority() {
        Task task1 = manager.addTask("Задача 1");
        task1.setPriority(Task.Priority.HIGH);

        Task task2 = manager.addTask("Задача 2");
        task2.setPriority(Task.Priority.LOW);

        Task task3 = manager.addTask("Задача 3");
        task3.setPriority(Task.Priority.HIGH);

        List<Task> highPriorityTasks = manager.getTasksByPriority(Task.Priority.HIGH);
        assertEquals(2, highPriorityTasks.size());

        List<Task> lowPriorityTasks = manager.getTasksByPriority(Task.Priority.LOW);
        assertEquals(1, lowPriorityTasks.size());
    }

    @Test
    public void testEmptyManager() {
        assertEquals(0, manager.getTaskCount());
        assertTrue(manager.getAllTasks().isEmpty());
        assertTrue(manager.getIncompleteTasks().isEmpty());
        assertTrue(manager.getCompletedTasks().isEmpty());
    }
}
