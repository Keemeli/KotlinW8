package com.example.todosampleanswer.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todosampleanswer.model.Todo
import com.example.todosampleanswer.ui.theme.TodoSampleAnswerTheme
import com.example.todosampleanswer.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoSampleAnswerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val todoViewModel: TodoViewModel = viewModel()
                    TodoList(
                        modifier = Modifier.padding(innerPadding),
                        todos = todoViewModel.todos
                    )
                }
            }
        }
    }
}

@Composable
fun TodoList(modifier: Modifier, todos: List<Todo>) {
    LazyColumn(
        modifier = modifier.padding(8.dp)
    ) {
        items(todos) { todo ->
            Text(
                text = todo.title,
                modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
            )
        }
    }
}
