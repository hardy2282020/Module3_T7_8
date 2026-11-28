package com.example.module3_t7_8.presentation.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.module3_t7_8.domain.model.TodoItem
import com.example.module3_t7_8.presentation.viewmodel.TodoViewModel

@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onItemClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(viewModel.todos) { todo ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onItemClick(todo.id) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.isCompleted,
                        onCheckedChange = { viewModel.onToggleTodo(todo.id) },
                        modifier = Modifier.testTag("checkbox_${todo.id}")
                    )
                    Column(modifier = Modifier.padding(start = 8.dp)) {
                        Text(text = todo.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = todo.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}