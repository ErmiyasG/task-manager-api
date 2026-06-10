package org.pitron.er.task_managet_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.pitron.er.task_managet_api.dto.TaskRequest;
import org.pitron.er.task_managet_api.model.Task;
import org.pitron.er.task_managet_api.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks")
public class TaskController {

    private final TaskService taskService;

    @Operation(summary = "Create Task")
    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.create(request, authentication));
    }

    @Operation(summary = "Get All Tasks")
    @GetMapping
    public ResponseEntity<List<Task>> getAll(
            Authentication authentication) {

        return ResponseEntity.ok(
                taskService.findAll(authentication));
    }

    @Operation(summary = "Get Task By ID")
    @GetMapping("/{id}")
    public ResponseEntity<Task> getOne(
            @PathVariable UUID id,
            Authentication authentication) {

        return ResponseEntity.ok(
                taskService.findOne(id, authentication));
    }

    @Operation(summary = "Update Task")
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable UUID id,
            @RequestBody TaskRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                taskService.update(id, request, authentication));
    }

    @Operation(summary = "Delete Task")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id,
            Authentication authentication) {

        taskService.delete(id, authentication);

        return ResponseEntity.noContent().build();
    }

}