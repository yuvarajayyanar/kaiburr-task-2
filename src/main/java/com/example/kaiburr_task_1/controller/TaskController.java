package com.example.kaiburr_task_1.controller;

import com.example.kaiburr_task_1.model.Task;
import com.example.kaiburr_task_1.model.TaskExecution;
import com.example.kaiburr_task_1.repository.TaskRepository;
import com.example.kaiburr_task_1.service.ValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ValidationService validationService;

    @GetMapping
    public ResponseEntity<?> getTasks(@RequestParam(required = false) String id) {
        if (id != null) {
            Optional<Task> task = taskRepository.findById(id);
            if (task.isPresent()) {
                return ResponseEntity.ok(task.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id: " + id);
            }
        } else {
            List<Task> tasks = taskRepository.findAll();
            return ResponseEntity.ok(tasks);
        }
    }

    @PutMapping
    public ResponseEntity<Task> createOrUpdateTask(@RequestBody Task task) {
        if (!validationService.isCommandSafe(task.getCommand())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Command contains unsafe/malicious code.");
        }
        if (task.getTaskExecutions() == null) {
            task.setTaskExecutions(new ArrayList<>());
        }
        Task savedTask = taskRepository.save(task);
        return new ResponseEntity<>(savedTask, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        if (!taskRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        taskRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Task>> findTasksByName(@RequestParam String name) {
        List<Task> tasks = taskRepository.findByNameContainingIgnoreCase(name);
        if (tasks.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}/execute")
    public ResponseEntity<Task> executeTask(@PathVariable String id) {
        Optional<Task> taskOptional = taskRepository.findById(id);
        if (taskOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
        Task task = taskOptional.get();
        
        // --- MOCK EXECUTION FOR TASK 1 ---
        Date startTime = new Date();
        String output;
        try {
            Thread.sleep(1000); // Simulate 1 second of work
            output = "(Mock) Executed: " + task.getCommand();
        } catch (InterruptedException e) {
            output = "Mock execution failed.";
        }
        Date endTime = new Date();
        // --- END OF MOCK BLOCK ---

        TaskExecution execution = new TaskExecution(startTime, endTime, output);
        
        if (task.getTaskExecutions() == null) {
            task.setTaskExecutions(new ArrayList<>());
        }
        task.getTaskExecutions().add(execution);
        Task updatedTask = taskRepository.save(task);

        return ResponseEntity.ok(updatedTask);
    }
}