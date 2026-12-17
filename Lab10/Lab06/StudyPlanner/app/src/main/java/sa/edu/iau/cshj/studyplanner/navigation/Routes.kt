package sa.edu.iau.cshj.studyplanner.navigation

import kotlinx.serialization.Serializable

// P2.3 — Home needs nothing to open → object
@Serializable
object PlannerHome

// P2.3 — Task detail needs the task title → data class
@Serializable
data class TaskDetail(val title: String)

// Lab 6 — the "Add a task" screen needs nothing to open → object
@Serializable
object AddTask
