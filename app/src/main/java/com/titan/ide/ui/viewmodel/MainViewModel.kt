package com.titan.ide.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titan.ide.data.local.ProjectEntity
import com.titan.ide.data.repository.ProjectRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: ProjectRepository
) : ViewModel() {
    val projects = repository.observeProjects().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    fun addSampleProject() {
        viewModelScope.launch {
            repository.addProject(
                ProjectEntity(
                    id = "sample-project",
                    name = "Titan Sample",
                    path = "/storage/emulated/0/TitanProjects/Sample",
                    type = "Android"
                )
            )
        }
    }
}
