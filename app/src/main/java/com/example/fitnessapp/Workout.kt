package com.example.fitnessapp

/**
 * Task 1: Workout Data Model
 * This class serves as a blueprint for workout sessions in the Fitness App.
 */
class Workout(
    val name: String,
    val durationMinutes: Int,
    var isCompleted: Boolean,
    val exercises: List<String>
) {
    // 1. Init block for validation
    init {
        require(durationMinutes >= 0) { "Duration cannot be negative!" }
        println("New Workout initialized: $name")
    }

    // 2. Member function: Calculate estimated calories (simple formula)
    fun calculateBurnedCalories(): Int {
        val caloriesPerMinute = 8
        return durationMinutes * caloriesPerMinute
    }

    // 3. Member function: Format a summary string
    fun getSummary(): String {
        val status = if (isCompleted) "Done" else "Pending"
        return "Workout: $name | Duration: $durationMinutes mins | Status: $status"
    }
}

// Demonstration of Object Instances
fun main() {
    // Creating Instance 1
    val morningRun = Workout(
        name = "Morning Run",
        durationMinutes = 30,
        isCompleted = true,
        exercises = listOf("Running", "Stretching")
    )

    // Creating Instance 2
    val yogaSession = Workout(
        name = "Evening Yoga",
        durationMinutes = 45,
        isCompleted = false,
        exercises = listOf("Sun Salutation", "Warrior Pose", "Tree Pose")
    )

    // Calling functions
    println(morningRun.getSummary())
    println("Calories burned: ${morningRun.calculateBurnedCalories()}")

    println(yogaSession.getSummary())
    println("Calories burned: ${yogaSession.calculateBurnedCalories()}")
}
