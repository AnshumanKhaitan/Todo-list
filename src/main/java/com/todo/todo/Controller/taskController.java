package com.todo.todo.Controller;

import com.todo.todo.Repository.taskRepository;
import com.todo.todo.model.task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/tasks")
@CrossOrigin
@RestController
public class taskController {

    @Autowired
    private taskRepository repo;

    @GetMapping
    public List<task> getActiveTasks(){
        return repo.findByCompletedFalse();
    }
    @GetMapping("/history")
    public List<task> getHistory(){
        return repo.findByCompletedTrue();
    }
    @PostMapping
    public task addTask(@RequestBody task task){
        return repo.save(task);
    }
    @PutMapping("/{id}")
    public task updateTask(@PathVariable int id, @RequestBody task task){
        task.setTid(id);
        return repo.save(task);
    }

    @DeleteMapping("/{id}")
    public void softdeleteTask(@PathVariable int id) {
        task task = repo.findById(id).orElse(null);
        if(task!=null){
            task.setCompleted(true);
            repo.save(task);
        }
    }
}
