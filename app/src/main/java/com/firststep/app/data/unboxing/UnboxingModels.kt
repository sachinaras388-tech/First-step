package com.firststep.app.data.unboxing

data class MiniTask(
    val title: String,
    val description: String,
    val timeLimitMinutes: Int,
    val evaluationRubric: List<String>
)

data class TaskEvaluation(
    val score: Int,
    val strengths: List<String>,
    val improvements: List<String>,
    val verdict: String
)

enum class Role(
    val title: String,
    val emoji: String,
    val tagline: String
) {
    NEW_MEDIA_OPS("New Media Ops", "📱", "Make digital stories happen"),
    FRONTEND_INTERN("Frontend Intern", "💻", "Build what people click"),
    UX_DESIGNER("UX Designer", "🎨", "Make apps feel effortless"),
    DATA_ANALYST("Data Analyst", "📊", "Find the story in the data"),
    VIDEO_EDITOR("Video Editor", "🎬", "Turn raw clips into a vibe")
}

enum class UserSkillLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

data class GenerateTaskRequest(
    val role: String,
    val userSkillLevel: String
)

data class EvaluateTaskRequest(
    val role: String,
    val userSkillLevel: String,
    val task: MiniTask,
    val answer: String
)
