package com.ioc.taskmanager.controller;
import com.ioc.taskmanager.dto.TaskRequest; import com.ioc.taskmanager.model.*; import com.ioc.taskmanager.service.TaskService;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/tasks")
public class TaskController {
 private final TaskService service; public TaskController(TaskService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Task create(@Valid @RequestBody TaskRequest r){return service.create(r);}
 @GetMapping public List<Task> list(@RequestParam(required=false) TaskStatus status,@RequestParam(required=false) TaskPriority priority,@RequestParam(required=false) String search){return service.list(status,priority,search);}
 @GetMapping("/{id}") public Task get(@PathVariable Long id){return service.get(id);}
 @PutMapping("/{id}") public Task update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){return service.update(id,r);}
 @PatchMapping("/{id}/status") public Task status(@PathVariable Long id,@RequestBody Map<String,String> body){try{return service.changeStatus(id,TaskStatus.valueOf(body.getOrDefault("status","").toUpperCase()));}catch(RuntimeException e){throw new IllegalArgumentException("Use status TODO, IN_PROGRESS or COMPLETED");}}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
