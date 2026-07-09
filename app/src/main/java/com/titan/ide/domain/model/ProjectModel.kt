package com.titan.ide.domain.model

data class ProjectModel(
    val id: String,
    val name: String,
    val path: String,
    val type: String = "Android"
)
