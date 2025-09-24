package com.pedroveber.todo_list.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pedroveber.todo_list.entities.Task;

@Repository 
public interface TaskRepository extends JpaRepository<Task, String> {}
