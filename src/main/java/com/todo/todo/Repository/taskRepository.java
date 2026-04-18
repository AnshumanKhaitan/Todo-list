package com.todo.todo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.todo.todo.model.task;
import java.util.List;
@Repository
public interface taskRepository extends JpaRepository<task,Integer> {

    List<task> findByCompletedFalse();
    List<task> findByCompletedTrue();
}
