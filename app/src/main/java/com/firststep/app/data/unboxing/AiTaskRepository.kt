package com.firststep.app.data.unboxing

import retrofit2.http.Body
import retrofit2.http.POST
import javax.inject.Inject

interface AiTaskApi {
    @POST("api/generate-task")
    suspend fun generateTask(@Body request: GenerateTaskRequest): MiniTask

    @POST("api/evaluate-task")
    suspend fun evaluateTask(@Body request: EvaluateTaskRequest): TaskEvaluation
}

interface AiTaskRepository {
    suspend fun generateTask(role: Role, skillLevel: UserSkillLevel): MiniTask
    suspend fun evaluateTask(
        role: Role,
        skillLevel: UserSkillLevel,
        task: MiniTask,
        answer: String
    ): TaskEvaluation
}

class AiTaskRepositoryImpl @Inject constructor(
    private val api: AiTaskApi
) : AiTaskRepository {
    override suspend fun generateTask(role: Role, skillLevel: UserSkillLevel): MiniTask =
        api.generateTask(
            GenerateTaskRequest(
                role = role.title,
                userSkillLevel = skillLevel.name.lowercase()
            )
        )

    override suspend fun evaluateTask(
        role: Role,
        skillLevel: UserSkillLevel,
        task: MiniTask,
        answer: String
    ): TaskEvaluation = api.evaluateTask(
        EvaluateTaskRequest(
            role = role.title,
            userSkillLevel = skillLevel.name.lowercase(),
            task = task,
            answer = answer
        )
    )
}
