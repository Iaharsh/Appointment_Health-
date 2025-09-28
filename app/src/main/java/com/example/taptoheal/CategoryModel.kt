package com.example.taptoheal

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CategoryModel(
    val id: String = "",
    val name: String = "",
    val icon: String = "",
    val description: String = "",
    val color: String = ""
) : Parcelable

@Parcelize
data class CategoryModelPascal(
    val Id: String = "",
    val Name: String = "",
    val Icon: String = "",
    val Description: String = "",
    val Color: String = ""
) : Parcelable