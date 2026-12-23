package com.app.training.domain.model

data class UserProfile(
    val name: String = ""
) {
    val isRegistered: Boolean
        get() = name.isNotBlank()
}
