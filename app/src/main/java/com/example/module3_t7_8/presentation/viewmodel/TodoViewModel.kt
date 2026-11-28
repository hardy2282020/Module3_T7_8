package com.example.module3_t7_8.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module3_t7_8.domain.model.TodoItem
import com.example.module3_t7_8.domain.usecase.GetTodosUseCase
import com.example.module3_t7_8.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    var todos by mutableStateOf<List<TodoItem>>(emptyList())
        private set

    init {
        loadTodos()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            todos = getTodosUseCase()
        }
    }

    fun onToggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            loadTodos() // Обновляем список после изменения
        }
    }
}