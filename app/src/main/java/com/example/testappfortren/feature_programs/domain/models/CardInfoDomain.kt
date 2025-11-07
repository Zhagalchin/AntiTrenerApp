package com.example.testappfortren.feature_programs.domain.models

data class CardInfoDomian(
    val chips: List<String>,
    val programName: String,
    val imageUrl: String,
    val unlockStatus: Boolean
)
