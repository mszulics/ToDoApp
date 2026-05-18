package hu.nye.szulicsmate.todo_app;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(taskRepository);
    }

    @Test
    void testGetAllTasks() {
        Task task1 = new Task("Első feladat", false);
        Task task2 = new Task("Második feladat", true);
        List<Task> mockTasks = Arrays.asList(task1, task2);

        when(taskRepository.findAll()).thenReturn(mockTasks);

        List<Task> result = taskService.getAllTasks();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void testCreateTask() {
        Task inputTask = new Task("Új feladat", false);
        Task savedTask = new Task("Új feladat", false);
        savedTask.setId(1L);

        when(taskRepository.save(inputTask)).thenReturn(savedTask);

        Task result = taskService.createTask(inputTask);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(taskRepository, times(1)).save(inputTask);
    }

    @Test
    void testDeleteTaskSuccess() {
        Long taskId = 1L;
        Task task = new Task("Törlendő", false);
        task.setId(taskId);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        doNothing().when(taskRepository).delete(task);

        assertDoesNotThrow(() -> taskService.deleteTask(taskId));

        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, times(1)).delete(task);
    }
}