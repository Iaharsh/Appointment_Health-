package com.example.taptoheal.navigation.routes

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.taptoheal.core.model.viewmodel.MainViewModel

@Composable
fun AppNavGraph(
    nav: NavHostController,
    vm: MainViewModel
) {
    NavHost(navController = nav, startDestination = Screen.Intro.route) {
        introRoute(
            onStart = {
                nav.navigate(Screen.Home.route) {
                    popUpTo(Screen.Intro.route) {
                        inclusive = true
                    }
                }
            }
        )

        homeRoute(
            vm = vm,
            onOpenDetail = {doctorModel -> nav.navigateToDetail(doctorModel)},
            onOpenTopDoctors= {nav.navigate(Screen.TopDoctors.route)
            }
        )

        topDoctorsRoute(
            vm = vm,
            onBack={ nav.popBackStack() },
            onOpenDetail = {doctorModel -> nav.navigateToDetail(doctorModel)}
        )

        detailRoute(
            nav = nav,
            onBack = { nav.popBackStack() }
        )
    }
}