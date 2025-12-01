package com.example.post7_228

import com.google.gson.annotations.SerializedName

data class Book(
    @SerializedName("number")
    val number: Int?,

    @SerializedName("title")
    val title: String?,

    @SerializedName("originalTitle")
    val originalTitle: String?,

    @SerializedName("releaseDate")
    val releaseDate: String?,

    @SerializedName("description")
    val description: String?,

    @SerializedName("pages")
    val pages: Int?,

    @SerializedName("cover")
    val cover: String?,

    @SerializedName("index")
    val index: Int?
)