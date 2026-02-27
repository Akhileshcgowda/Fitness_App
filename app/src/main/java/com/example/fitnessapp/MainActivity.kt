package com.example.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitnessapp.ui.theme.FitnessAppTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Sample Data Instances for Task 1.3
        val workoutList = listOf(
            Workout("Morning Run", 30, true, listOf("Warm up", "Running", "Cooldown")),
            Workout("Evening Yoga", 45, false, listOf("Sun Salutation", "Warrior Pose", "Tree Pose")),
            Workout("Strength Training", 60, false, listOf("Squats", "Bench Press", "Deadlifts")),
            Workout("Quick HIIT", 15, true, listOf("Burpees", "Mountain Climbers", "Plank"))
        )

        setContent {
            FitnessAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(title = { Text("Fitness Tracker") })
                    }
                ) { innerPadding ->
                    WorkoutListScreen(
                        workouts = workoutList,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun WorkoutListScreen(workouts: List<Workout>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                text = "Today's Workouts",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        items(workouts) { workout ->
            WorkoutCard(workout)
        }
    }
}

@Composable
fun WorkoutCard(workout: Workout) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = workout.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${workout.durationMinutes} mins | ${workout.calculateBurnedCalories()} cal",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Exercises: ${workout.exercises.joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1
                )
            }
            
            Icon(
                imageVector = if (workout.isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                contentDescription = "Completion Status",
                tint = if (workout.isCompleted) Color(0xFF4CAF50) else Color.Gray,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkoutPreview() {
    val sampleWorkout = Workout("Morning Run", 30, true, listOf("Warm up", "Running"))
    FitnessAppTheme {
        WorkoutCard(sampleWorkout)
    }
}
