package com.example.offlinelearn.model

data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val modules: List<Module>
)

data class Module(
    val id: Int,
    val title: String,
    val lessons: List<Lesson>
)

data class Lesson(
    val id: Int,
    val title: String,
    val text: String,
    val image: String? = null,
    val audio: String? = null,
    val quiz: Quiz? = null
)

data class Quiz(val questions: List<Question>)
data class Question(val q: String, val choices: List<String>, val answerIndex: Int)
