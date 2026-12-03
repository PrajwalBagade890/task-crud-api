package com.example.task.service;
import com.example.task.entity.Task;
import com.example.task.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class TaskService {
 private final TaskRepository repository;
 public TaskService(TaskRepository repository){this.repository=repository;}
 public List<Task> findAll(){return repository.findAll();}
 public Task findById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found: "+id));}
 public Task create(Task task){task.setId(null);return repository.save(task);}
 @Transactional public Task update(Long id,Task input){Task task=findById(id);task.setTitle(input.getTitle());task.setDescription(input.getDescription());task.setCompleted(input.isCompleted());return repository.save(task);}
 @Transactional public void delete(Long id){repository.delete(findById(id));}
}
