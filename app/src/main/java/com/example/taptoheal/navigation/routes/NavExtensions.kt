package com.example.taptoheal.navigation.routes

import androidx.navigation.NavController
import com.example.taptoheal.core.model.DoctorModel

fun NavController.navigateToDetail(doctor: DoctorModel) {
    currentBackStackEntry?.savedStateHandle?.set("doctor", doctor)
    navigate(Screen.Detail.route)
}