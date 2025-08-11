package com.example.offlinelearn.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.offlinelearn.ui.CourseViewModel

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            val vm: CourseViewModel = viewModel()
            HomeScreen(vm, onCourseClick = { courseId ->
                navController.navigate("course/$courseId")
            })
        }
        composable(
            route = "course/{courseId}",
            arguments = listOf(navArgument("courseId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("courseId") ?: -1
            val vm: CourseViewModel = viewModel()
            CourseDetailScreen(courseId = id, viewModel = vm, onLessonClick = { courseId, lessonId ->
                navController.navigate("lesson/$courseId/$lessonId")
            })
        }
        composable(
            route = "lesson/{courseId}/{lessonId}",
            arguments = listOf(navArgument("courseId"){type = NavType.IntType}, navArgument("lessonId"){type = NavType.IntType})
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getInt("courseId") ?: -1
            val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: -1
            LessonScreen(courseId = courseId, lessonId = lessonId)
        }
    }
}
