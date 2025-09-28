package com.example.taptoheal.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.taptoheal.Home.MainScreen
import com.example.taptoheal.core.model.DoctorModel
import com.example.taptoheal.core.model.viewmodel.MainViewModel

fun NavGraphBuilder.homeRoute(
    vm: MainViewModel,
    onOpenTopDoctors: () -> Unit,
    onOpenDetail: (doctor: DoctorModel) -> Unit
) {
    composable(route = Screen.Home.route) {
        val categories by vm.Category.observeAsState(emptyList())
        val doctors by vm.Doctors.observeAsState(emptyList())

        LaunchedEffect(Unit) {
            if (categories.isEmpty()) vm.loadCategory()
            if (doctors.isEmpty()) vm.loadDoctors()
        }

        MainScreen(
            viewModel = vm,
            onOpenTopDoctors = onOpenTopDoctors,
            onOpenDoctorDetail = onOpenDetail
        )
    }
}