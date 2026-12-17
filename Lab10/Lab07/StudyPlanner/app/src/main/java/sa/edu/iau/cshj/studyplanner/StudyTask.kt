package sa.edu.iau.cshj.studyplanner

data class StudyTask(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)

val sampleTasks = listOf(
    StudyTask(1, "Lab 7 report", "CSC 402"),
    StudyTask(2, "Read Lecture 7 slides", "CSC 402", isDone = true),
    StudyTask(3, "Solve sheet 3", "MATH 201"),
    StudyTask(4, "Prepare presentation", "CSC 410", isDone = true),
    StudyTask(5, "Review for quiz 2", "CSC 305"),
    StudyTask(6, "Practice SQL queries", "CSC 350")
)
