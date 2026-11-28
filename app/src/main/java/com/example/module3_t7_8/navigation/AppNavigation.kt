package com.example.module3_t7_8.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module3_t7_8.data.local.TodoJsonDataSource
import com.example.module3_t7_8.data.repository.TodoRepositoryImpl
import com.example.module3_t7_8.domain.usecase.GetTodosUseCase
import com.example.module3_t7_8.domain.usecase.ToggleTodoUseCase
import com.example.module3_t7_8.presentation.ui.screen.TodoDetailScreen
import com.example.module3_t7_8.presentation.ui.screen.TodoListScreen
import com.example.module3_t7_8.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val navController = rememberNavController()
    val context = LocalContext.current

    // Ручное внедрение зависимостей
    val repository = TodoRepositoryImpl(TodoJsonDataSource(context))
    val getTodosUseCase = GetTodosUseCase(repository)
    val toggleTodoUseCase = ToggleTodoUseCase(repository)

    // фабрика для ViewModel
    val viewModelFactory = object : ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return TodoViewModel(getTodosUseCase, toggleTodoUseCase) as T
        }
    }

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val viewModel: TodoViewModel = viewModel(factory = viewModelFactory)
            TodoListScreen(
                viewModel = viewModel,
                onItemClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable(
            route = "detail/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId")
            val viewModel: TodoViewModel = viewModel(factory = viewModelFactory)

            // нахожу нужную задачу по ID
            val todo = viewModel.todos.find { it.id == todoId }

            TodoDetailScreen(
                todo = todo,
                onBack = { navController.popBackStack() }
            )
        }
    }
}