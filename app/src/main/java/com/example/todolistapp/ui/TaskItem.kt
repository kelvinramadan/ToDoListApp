package com.example.todolistapp.ui

import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.Task

@Composable
fun TaskItem(
    task: Task,
    onCheckedChange: (Task) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                Text(task.description)
            }

            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onCheckedChange(task) }
            )
        }
    }
}
