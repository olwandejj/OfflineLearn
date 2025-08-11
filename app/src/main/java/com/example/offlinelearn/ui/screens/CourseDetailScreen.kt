package com.example.offlinelearn.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.offlinelearn.ui.CourseViewModel
import kotlinx.coroutines.launch

@Composable
fun CourseDetailScreen(courseId: Int, viewModel: CourseViewModel, onLessonClick: (Int, Int) -> Unit) {
    var course by remember { mutableStateOf<com.example.offlinelearn.model.Course?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(courseId) {
        scope.launch {
            course = viewModel.getCourseById(courseId)
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text(text = course?.title ?: "Loading...")
        Spacer(modifier = Modifier.height(8.dp))
        course?.modules?.let { modules ->
            LazyColumn {
                modules.forEach { m ->
                    item {
                        Text(text = m.title, modifier = Modifier.padding(vertical = 8.dp))
                    }
                    items(m.lessons.size) { idx ->
                        val lesson = m.lessons[idx]
                        Text(
                            text = "• ${lesson.title}",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                                .clickable { onLessonClick(courseId, lesson.id) }
                        )
                    }
                }
            }
        }
    }
}
