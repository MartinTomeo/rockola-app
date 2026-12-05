package com.example.parcial2.model

import java.io.Serializable

data class Album(
    val id: Int,
    val title:String,
    val cover:String,
    val author:String,
    val year:Int,
    val songs: List<String>
)
