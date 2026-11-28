package com.example.module3_t7_8.domain.repository;

import com.example.module3_t7_8.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}