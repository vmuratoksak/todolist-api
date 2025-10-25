package com.todo.todolist.repository;

import com.todo.todolist.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Sort;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Tamamlanma durumuna göre filtreleme
    List<Task> findByCompleted(boolean completed);
    List<Task> findByCompleted(boolean completed, Sort sort);

    // Açıklamada anahtar kelimeyle arama
    List<Task> findByDescriptionContainingIgnoreCase(String keyword);

    // ✅ Tamamlanan görevleri önce getiren özel sıralama
    @Query("SELECT t FROM Task t ORDER BY t.completed DESC, t.createdDate DESC")
    List<Task> findAllByCompletedFirst();
}
