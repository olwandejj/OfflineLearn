package com.example.offlinelearn.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.offlinelearn.model.Question
import com.example.offlinelearn.ui.CourseViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun LessonScreen(courseId: Int, lessonId: Int) {
    val ctx = LocalContext.current
    var lesson by remember { mutableStateOf<com.example.offlinelearn.model.Lesson?>(null) }
    val vm: CourseViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val c = vm.getCourseById(courseId)
            val found = c?.modules?.flatMap { it.lessons }?.firstOrNull { it.id == lessonId }
            lesson = found
        }
    }

    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var showQuiz by remember { mutableStateOf(false) } // State to control quiz visibility

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(12.dp)) {
        Text(text = lesson?.title ?: "Loading...")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = lesson?.text ?: "")
        Spacer(modifier = Modifier.height(12.dp))

        if (lesson?.audio != null) {
            Button(onClick = {
                try {
                    mediaPlayer?.release()
                    mediaPlayer = MediaPlayer()
                    val afd = ctx.assets.openFd("audio/${lesson!!.audio}")
                    mediaPlayer?.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                    mediaPlayer?.prepare()
                    mediaPlayer?.start()
                } catch (e: Exception) { e.printStackTrace() }
            }) {
                Text("Play audio")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (lesson?.quiz != null) {
            Button(onClick = { showQuiz = true }) { // Set showQuiz to true to display the quiz
                Text("Start Quiz")
            }
        }

        if (showQuiz && lesson?.quiz != null) { // Call startQuizFlow as a composable
            startQuizFlow(questions = lesson!!.quiz!!.questions)
        }
    }
}


@Composable
fun startQuizFlow(questions: List<Question>) {
    // Simple dialog-driven quiz - for Compose-only quick flow we can use sequential state
    var index by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var showResult by remember { mutableStateOf(false) }

    if (index < questions.size && !showResult) {
        val q = questions[index]
        Column(modifier = Modifier.padding(12.dp)) {
            Text(q.q)
            Spacer(modifier = Modifier.height(8.dp))
            q.choices.forEachIndexed { idx, choice ->
                Button(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    onClick = {
                        if (idx == q.answerIndex) score++
                        index++
                        if (index >= questions.size) showResult = true
                    }) {
                    Text(choice)
                }
            }
        }
    } else if (showResult) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Quiz Complete! Score: $score / ${questions.size}")
        }
    }
}
