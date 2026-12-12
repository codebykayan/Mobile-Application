package sa.edu.iau.cshj.studyplanner.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import sa.edu.iau.cshj.studyplanner.StudyPlannerRoute
import sa.edu.iau.cshj.studyplanner.ui.PlannerHomeRoute
import sa.edu.iau.cshj.studyplanner.ui.TaskDetailRoute

// P2.7 — The only place that knows the NavController.
@Composable
fun StudyPlannerApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome,
        modifier = modifier
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { title ->
                    navController.navigate(TaskDetail(title))      // go forward
                },
                onAddTaskClick = {
                    navController.navigate(AddTask)                // Lab 6 screen
                }
            )
        }

        composable<TaskDetail> { backStackEntry ->
            val detail: TaskDetail = backStackEntry.toRoute()      // read the argument
            TaskDetailRoute(
                title = detail.title,
                onBackClick = { navController.popBackStack() }     // go back
            )
        }

        // Lab 6 — Appendix: show StudyPlannerRoute() inside the destination for this screen
        composable<AddTask> {
            StudyPlannerRoute()
        }
    }
}
