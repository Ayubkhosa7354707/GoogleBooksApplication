package com.ayub.khosa.googlebooksapplication.api.post

data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String
)