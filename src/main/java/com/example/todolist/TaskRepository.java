package com.example.todolist;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // Пока пусто — базовые методы CRUD (сохранить, найти, удалить) уже есть
}
