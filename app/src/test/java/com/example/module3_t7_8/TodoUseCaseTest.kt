package com.example.module3_t7_8

import com.example.module3_t7_8.domain.model.TodoItem
import com.example.module3_t7_8.domain.repository.TodoRepository
import com.example.module3_t7_8.domain.usecase.GetTodosUseCase
import com.example.module3_t7_8.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

// фейковый репозиторий для тестов
class FakeTodoRepository : TodoRepository {
    private var todos = mutableListOf(
        TodoItem(1, "A", "Desc", false),
        TodoItem(2, "B", "Desc", true),
        TodoItem(3, "C", "Desc", false)
    )

    override suspend fun getTodos(): List<TodoItem> = todos

    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
        }
    }
}

class TodoUseCaseTest {
    private lateinit var fakeRepository: FakeTodoRepository
    private lateinit var getTodosUseCase: GetTodosUseCase
    private lateinit var toggleTodoUseCase: ToggleTodoUseCase

    @Before
    fun setup() {
        fakeRepository = FakeTodoRepository()
        getTodosUseCase = GetTodosUseCase(fakeRepository)
        toggleTodoUseCase = ToggleTodoUseCase(fakeRepository)
    }

    // Тест 1. GetTodosUseCase возвращает 3 задачи
    @Test
    fun getTodos_returnsThreeTasks() = runTest {
        val tasks = getTodosUseCase()
        assertEquals(3, tasks.size)
    }

    // Тест 2. toggleTodo меняет isCompleted
    @Test
    fun toggleTodo_changesStatus() = runTest {
        val initialTasks = getTodosUseCase()
        val firstTask = initialTasks[0] // Изначально false
        assertTrue(!firstTask.isCompleted)

        toggleTodoUseCase(firstTask.id) // Меняю статус

        val updatedTasks = getTodosUseCase()
        assertTrue(updatedTasks[0].isCompleted) // Теперь должно быть true
    }
}