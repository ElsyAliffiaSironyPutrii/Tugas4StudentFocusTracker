package com.example.tugas4studentfocustracker

import androidx.annotation.DrawableRes

data class Focus(
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val category: String
)