package com.example.ratingapp.model

import java.util.UUID

data class VoteOption(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val votes: Int = 0
)