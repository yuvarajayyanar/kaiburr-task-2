package com.example.kaiburr_task_1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.kaiburr_task_1.model.Task;

public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByNameContainingIgnoreCase(String name);
}