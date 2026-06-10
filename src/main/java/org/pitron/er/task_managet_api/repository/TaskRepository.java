package org.pitron.er.task_managet_api.repository;

import org.pitron.er.task_managet_api.model.Task;
import org.pitron.er.task_managet_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByUser(User user);

    Optional<Task> findByIdAndUser(UUID id, User user);

}