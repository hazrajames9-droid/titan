package com.titan.ide.data.repository

import com.titan.ide.data.local.AppDatabase
import com.titan.ide.data.local.ProjectEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProjectRepository @Inject constructor(
    private val db: AppDatabase
) {
    fun observeProjects(): Flow<List<ProjectEntity>> = db.projectDao().getAllProjects()

    suspend fun addProject(project: ProjectEntity) = db.projectDao().insertProject(project)
}
