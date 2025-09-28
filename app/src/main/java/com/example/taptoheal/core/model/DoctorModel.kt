package com.example.taptoheal.core.model

import android.annotation.SuppressLint
import android.os.Parcelable
import com.google.firebase.database.PropertyName
import kotlinx.parcelize.Parcelize

@SuppressLint("ParcelCreator")
@Parcelize
data class DoctorModel(
    val Address: String = "",
    val Biography: String = "",
    val Id: Int = 0,
    val Name: String = "",

    @field:PropertyName("Picture")
    val picture: String = "",

    val Special: String = "",

    @field:PropertyName("Expriense")
    val Exprience: Int = 0,

    val Location: String = "",
    val Mobile: String = "",

    @field:PropertyName("Patiens")
    val Patiens: String = "",

    @field:PropertyName("Rating")
    val rating: Double = 0.0,

    val Site: String = ""
) : Parcelable