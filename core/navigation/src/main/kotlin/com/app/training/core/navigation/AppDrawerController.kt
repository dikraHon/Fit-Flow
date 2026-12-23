package com.app.training.core.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface AppDrawerController {
    val isOpen: StateFlow<Boolean>
    fun open()
    fun close()
    fun toggle()
}

class DefaultAppDrawerController : AppDrawerController {
    private val _isOpen = MutableStateFlow(false)
    override val isOpen: StateFlow<Boolean> = _isOpen.asStateFlow()

    override fun open() {
        _isOpen.value = true
    }

    override fun close() {
        _isOpen.value = false
    }

    override fun toggle() {
        _isOpen.value = !_isOpen.value
    }
}
