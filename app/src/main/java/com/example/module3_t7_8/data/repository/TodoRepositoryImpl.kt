package com.example.module3_t7_8.data.repository

import com.example.module3_t7_8.data.local.TodoJsonDataSource
import com.example.module3_t7_8.domain.model.TodoItem
import com.example.module3_t7_8.domain.repository.TodoRepository

class TodoRepositoryImpl(private val dataSource: TodoJsonDataSource) : TodoRepository {

    // Загружаем данные 1 раз и храним в памяти для сессии
    private var cachedTodos: List<TodoItem> = dataSource.getTodos().map {
        TodoItem(it.id, it.title, it.description, it.isCompleted)
    }

    override suspend fun getTodos(): List<TodoItem> {
        return cachedTodos
    }

    override suspend fun toggleTodo(id: Int) {
        // Обновляем статус в закешированном списке
        cachedTodos = cachedTodos.map {
            if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
        }
    }
}