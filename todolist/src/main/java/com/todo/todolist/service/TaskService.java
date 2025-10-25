package com.todo.todolist.service;

import com.todo.todolist.model.Task;
import com.todo.todolist.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task addTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updatedTask) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            task.setDueDate(updatedTask.getDueDate());
            task.setPriority(updatedTask.getPriority());
            return taskRepository.save(task);
        }).orElse(null);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getFilteredTasks(boolean completed, String sortBy) {
        Sort sort = Sort.by(Sort.Direction.ASC, sortBy);
        return taskRepository.findAll(sort)
                .stream()
                .filter(task -> task.isCompleted() == completed)
                .toList();
    }

    public Page<Task> getPaginatedTasks(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return taskRepository.findAll(pageable);
    }

    public List<Task> searchTasks(String keyword) {
        return taskRepository.findAll().stream()
                .filter(task -> task.getTitle().toLowerCase().contains(keyword.toLowerCase())
                        || task.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    // ✅ Yeni metot: Tamamlanan görevleri üste getir
    public List<Task> getTasksCompletedFirst() {
        return taskRepository.findAllByCompletedFirst();
    }
    public List<Task> getTasksSortedByPriority() {
        List<Task> tasks = taskRepository.findAll();

        Comparator<Task> priorityComparator = Comparator.comparingInt(task -> {
            return switch (task.getPriority()) {
                case "Yüksek" -> 0;
                case "Orta" -> 1;
                case "Düşük" -> 2;
                default -> 3;
            };
        });

        tasks.sort(priorityComparator);
        return tasks;
    }

}
