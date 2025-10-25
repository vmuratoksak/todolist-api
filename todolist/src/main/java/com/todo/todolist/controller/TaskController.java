package com.todo.todolist.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.todo.todolist.model.Task;
import com.todo.todolist.service.TaskService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;
    private final ObjectMapper objectMapper;

    @Autowired
    public TaskController(TaskService taskService, ObjectMapper objectMapper) {
        this.taskService = taskService;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id).orElse(null);
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @GetMapping("/filter")
    public List<Task> filterByCompletionAndSort(
            @RequestParam boolean completed,
            @RequestParam(defaultValue = "priority") String sortBy) {
        return taskService.getFilteredTasks(completed, sortBy);
    }

    @GetMapping("/page")
    public Page<Task> getTasksPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdDate") String sortBy) {
        return taskService.getPaginatedTasks(page, size, sortBy);
    }

    @GetMapping("/search")
    public List<Task> searchTasks(@RequestParam String keyword) {
        return taskService.searchTasks(keyword);
    }

    @GetMapping("/export/json")
    public void exportAsJson(HttpServletResponse response) throws IOException {
        List<Task> tasks = taskService.getAllTasks();

        response.setContentType("application/json");
        response.setHeader("Content-Disposition", "attachment; filename=tasks.json");

        String json = objectMapper.writeValueAsString(tasks);

        PrintWriter writer = response.getWriter();
        writer.write(json);
        writer.flush();
        writer.close();
    }

    @GetMapping("/export/csv")
    public void exportAsCsv(HttpServletResponse response) throws IOException {
        List<Task> tasks = taskService.getAllTasks();

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=tasks.csv");

        PrintWriter writer = response.getWriter();

        writer.println("ID,Title,Description,Completed,CreatedDate,DueDate,Priority");

        for (Task task : tasks) {
            writer.printf("%d,%s,%s,%s,%s,%s,%s\n",
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.isCompleted(),
                    task.getCreatedDate(),
                    task.getDueDate(),
                    task.getPriority());
        }

        writer.flush();
        writer.close();
    }
    @GetMapping("/sorted/completed")
    public List<Task> getTasksCompletedFirst() {
        return taskService.getTasksCompletedFirst();
    }
    @GetMapping("/sorted/priority")
    public List<Task> getTasksSortedByPriority() {
        return taskService.getTasksSortedByPriority();
    }
}
