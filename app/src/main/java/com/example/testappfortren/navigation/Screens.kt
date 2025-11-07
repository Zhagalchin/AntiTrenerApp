package com.example.testappfortren.navigation

sealed class Screen(val route: String) {
    data object Programs : Screen("programs")
    data class Program(val id: Long) : Screen("program/{id}") {
        companion object { fun route(id: Long) = "program/$id" }
    }
    data class Week(val programId: Long, val index: Int) :
        Screen("program/{pid}/week/{index}") {
        companion object { fun route(pid: Long, index: Int) = "program/$pid/week/$index" }
    }
    data class Workout(val id: Long) : Screen("workout/{id}") {
        companion object { fun route(id: Long) = "workout/$id" }
    }
    data class Exercise(val id: Long) : Screen("exercise/{id}") {
        companion object { fun route(id: Long) = "exercise/$id" }
    }
    data object Reference : Screen("reference")
    data object Profile : Screen("profile")
}
