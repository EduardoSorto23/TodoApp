package com.sorto.todoapp.presentation.screens.home

import com.sorto.todoapp.domain.Task

data class HomeDataState(
    val date:String = "",
    val summary:String =  "",
    val completedTask:List<Task> = emptyList(),
    val pendingTask:List<Task> = emptyList(),
)