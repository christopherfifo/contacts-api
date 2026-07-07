package br.ifsp.contacts.service;

import br.ifsp.contacts.dto.TaskDTO;
import br.ifsp.contacts.exception.ResourceNotFoundException;
import br.ifsp.contacts.model.Task;
import br.ifsp.contacts.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createTask_returnsTaskDTO() {
        TaskDTO dto = new TaskDTO();
        dto.setTitulo("Test Task");
        dto.setCategoria("Work");
        dto.setDataLimite(LocalDate.now().plusDays(1));

        Task savedTask = new Task();
        savedTask.setId(1L);
        savedTask.setTitulo("Test Task");
        savedTask.setCategoria("Work");
        savedTask.setDataLimite(LocalDate.now().plusDays(1));

        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        TaskDTO created = taskService.createTask(dto);
        assertNotNull(created);
        assertEquals(1L, created.getId());
        assertEquals("Test Task", created.getTitulo());
    }

    @Test
    void updateTask_throwsResourceNotFoundException() {
        TaskDTO dto = new TaskDTO();
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> taskService.updateTask(1L, dto));
    }
}
