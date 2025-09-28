package com.example.taptoheal.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.taptoheal.core.model.DoctorModel
import com.example.taptoheal.core.model.viewmodel.MainViewModel
import com.example.taptoheal.feature.detail.topDoctors.TopDoctorsScreen

fun NavGraphBuilder.topDoctorsRoute(
    vm: MainViewModel,
    onBack: () -> Unit,
    onOpenDetail: (DoctorModel) -> Unit
) {
    composable(Screen.TopDoctors.route) {
        val doctors by vm.Doctors.observeAsState(emptyList())

        LaunchedEffect(Unit) {
            if (doctors.isEmpty()) vm.loadDoctors()
        }

        TopDoctorsScreen(
            doctors = doctors,
            onBack = onBack,
            onOpenDetail = onOpenDetail
        )
    }
}