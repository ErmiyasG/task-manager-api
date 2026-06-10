package org.pitron.er.task_managet_api.service;


import lombok.RequiredArgsConstructor;
import org.pitron.er.task_managet_api.dto.TaskRequest;
import org.pitron.er.task_managet_api.exception.ResourceNotFoundException;
import org.pitron.er.task_managet_api.model.Task;
import org.pitron.er.task_managet_api.model.TaskStatus;
import org.pitron.er.task_managet_api.model.User;
import org.pitron.er.task_managet_api.repository.TaskRepository;
import org.pitron.er.task_managet_api.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    private final UserRepository userRepository;

    /**
     * Get Current Logged User
     */
    private User getCurrentUser(Authentication authentication) {

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    /**
     * Create Task
     */
    public Task create(TaskRequest request,
                       Authentication authentication) {

        User user = getCurrentUser(authentication);

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() == null
                        ? TaskStatus.PENDING
                        : request.getStatus())
                .user(user)
                .build();

        return taskRepository.save(task);

    }

    /**
     * Get All Tasks
     */
    public List<Task> findAll(Authentication authentication) {

        User user = getCurrentUser(authentication);

        return taskRepository.findByUser(user);

    }

    /**
     * Get One Task
     */
    public Task findOne(UUID id,
                        Authentication authentication) {

        User user = getCurrentUser(authentication);

        return taskRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

    }

    /**
     * Update Task
     */
    public Task update(UUID id,
                       TaskRequest request,
                       Authentication authentication) {

        User user = getCurrentUser(authentication);

        Task task = taskRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        return taskRepository.save(task);

    }

    /**
     * Delete Task
     */
    public void delete(UUID id,
                       Authentication authentication) {

        User user = getCurrentUser(authentication);

        Task task = taskRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"));

        taskRepository.delete(task);

    }

}