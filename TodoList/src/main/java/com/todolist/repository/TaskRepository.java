package com.todolist.repository;

import com.todolist.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    Task findByIdAndUserId(Long id, Long userId);
    Page<Task> findByUserId(Long userId, Pageable pageable);
}
