package com.example.a8ariketa.data

import androidx.annotation.DrawableRes
import kotlinx.serialization.Serializable

@Serializable
data class Txakurra(
    @DrawableRes val irudia: Int,
    val izena: String,
    val adina: Int,
    val deskribapena: String
)