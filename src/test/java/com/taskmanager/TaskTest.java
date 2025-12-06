package com.taskmanager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для класса Task
 */
public class TaskTest {

    private Task task;

    @BeforeEach
    public void setUp() {
        task = new Task("Сделать домашку");
    }

    @Test
    public void testTaskCreation() {
        assertEquals("Сделать домашку", task.getTitle());
        assertFalse(task.isCompleted());
        assertEquals(Task.Priority.MEDIUM, task.getPriority());
        assertNotNull(task.getId());
    }

    @Test
    public void testTaskCreationWithAllParameters() {
        LocalDate dueDate = LocalDate.now().plusDays(7);
        Task fullTask = new Task(
            "Купить продукты",
            "Молоко, хлеб, яйца",
            dueDate,
            Task.Priority.HIGH
        );

        assertEquals("Купить продукты", fullTask.getTitle());
        assertEquals("Молоко, хлеб, яйца", fullTask.getDescription());
        assertEquals(dueDate, fullTask.getDueDate());
        assertEquals(Task.Priority.HIGH, fullTask.getPriority());
        assertFalse(fullTask.isCompleted());
    }

    @Test
    public void testMarkAsCompleted() {
        assertFalse(task.isCompleted());
        task.markAsCompleted();
        assertTrue(task.isCompleted());
    }

    @Test
    public void testSetTitle() {
        task.setTitle("Новое название");
        assertEquals("Новое название", task.getTitle());
    }

    @Test
    public void testSetPriority() {
        task.setPriority(Task.Priority.HIGH);
        assertEquals(Task.Priority.HIGH, task.getPriority());
    }

    @Test
    public void testSetDueDate() {
        LocalDate futureDate = LocalDate.now().plusDays(5);
        task.setDueDate(futureDate);
        assertEquals(futureDate, task.getDueDate());
    }

    @Test
    public void testSetDescription() {
        task.setDescription("Подробное описание задачи");
        assertEquals("Подробное описание задачи", task.getDescription());
    }

    @Test
    public void testIdIsUnique() {
        Task task1 = new Task("Задача 1");
        Task task2 = new Task("Задача 2");
        assertNotEquals(task1.getId(), task2.getId());
    }

    @Test
    public void testToString() {
        String result = task.toString();
        assertTrue(result.contains("Сделать домашку"));
        assertTrue(result.contains("MEDIUM"));
        assertTrue(result.contains("completed=false"));
    }
}
