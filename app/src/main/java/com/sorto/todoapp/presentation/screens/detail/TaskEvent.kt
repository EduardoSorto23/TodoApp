package com.sorto.todoapp.presentation.screens.detail

sealed interface TaskEvent{
    data object TaskCreated: TaskEvent
}