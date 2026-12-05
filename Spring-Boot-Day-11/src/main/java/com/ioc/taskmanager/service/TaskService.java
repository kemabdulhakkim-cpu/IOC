package com.ioc.taskmanager.service;
import com.ioc.taskmanager.dto.TaskRequest; import com.ioc.taskmanager.model.*; import com.ioc.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service; import java.util.List;
@Service public class TaskService {
 private final TaskRepository repo; public TaskService(TaskRepository repo){this.repo=repo;}
 public Task create(TaskRequest r){return repo.save(new Task(r.title(),r.description(),r.priority(),r.dueDate()));}
 public List<Task> list(TaskStatus s,TaskPriority p,String q){
  if(q!=null&&!q.isBlank())return repo.findByTitleContainingIgnoreCase(q.trim());
  if(s!=null&&p!=null)return repo.findByStatusAndPriority(s,p);
  if(s!=null)return repo.findByStatus(s); if(p!=null)return repo.findByPriority(p); return repo.findAll();
 }
 public Task get(Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Task not found: "+id));}
 public Task update(Long id,TaskRequest r){Task t=get(id);t.update(r.title(),r.description(),r.status(),r.priority(),r.dueDate());return repo.save(t);}
 public Task changeStatus(Long id,TaskStatus s){Task t=get(id);t.update(t.getTitle(),t.getDescription(),s,t.getPriority(),t.getDueDate());return repo.save(t);}
 public void delete(Long id){repo.delete(get(id));}
}
