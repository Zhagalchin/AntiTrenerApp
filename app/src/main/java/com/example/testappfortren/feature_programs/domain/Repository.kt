package com.example.testappfortren.feature_programs.domain

import com.example.testappfortren.feature_programs.domain.models.CardInfoDomian

interface Repository {
    suspend fun getPrograms(): List<CardInfoDomian>
}