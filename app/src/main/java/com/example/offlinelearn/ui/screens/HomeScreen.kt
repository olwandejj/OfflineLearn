package com.example.offlinelearn.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.offlinelearn.model.Course
import com.example.offlinelearn.ui.CourseViewModel

@Composable
fun HomeScreen(vm: CourseViewModel, onCourseClick: (Int) -> Unit) {
    val courses by vm.coursesFlow.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text(text = "Offline Learn", modifier = Modifier.padding(8.dp))
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(courses.size) { idx ->
                CourseItem(courses[idx], onCourseClick)
            }
        }
    }
}

@Composable
fun CourseItem(course: Course, onClick: (Int) -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .clickable { onClick(course.id) }) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(course.title)
            Spacer(modifier = Modifier.height(4.dp))
            Text(course.description)
        }
    }
}
