package com.example.flash.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

enum class FlashAppScreen(val title : String){
    Start("FlashCart"),
    Items("Choose the Items"),
    Cart("Your Cart")
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashApp(
    flashViewModel: FlashViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val isVisible by flashViewModel.isVisible.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FlashAppScreen.valueOf(
        backStackEntry?.destination?.route ?: FlashAppScreen.Start.name
    )
    val canNavigateBack = navController.previousBackStackEntry != null

    if(isVisible){
        OfferScreen()
    }
    else{
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(text = currentScreen.title, fontSize = 28.sp, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, color = Color.Blue)
                    },
                    navigationIcon = {
                        if(canNavigateBack) {
                            IconButton(onClick = {
                                navController.navigateUp()
                            }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back Button"
                                )
                            }
                        }
                    }
                )
            },
            bottomBar = { FlashAppBar(navController, currentScreen) }
        ) {
            NavHost(navController, startDestination = FlashAppScreen.Start.name,
                Modifier.fillMaxSize().padding(it)){

                composable(route = FlashAppScreen.Start.name){
                    StartScreen(flashViewModel, onCategoryClicked = {
                        flashViewModel.updateSelectedCategory(it)
                        navController.navigate(FlashAppScreen.Items.name)
                    })
                }
                composable(route = FlashAppScreen.Items.name){
                    InternetItemScreen(flashViewModel = flashViewModel, itemUiState = flashViewModel.itemUiState)

                }
                composable (route = FlashAppScreen.Cart.name){
                    CartScreen(flashViewModel)
                }
            }
        }
    }
}
@Composable
fun FlashAppBar(navController: NavHostController,currentScreen : FlashAppScreen){
    Row (
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 70.dp, vertical = 10.dp)
    ){
        Column(         //HOME BUTTON
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.clickable {
                navController.navigate(FlashAppScreen.Start.name){
                    popUpTo(0)
                }
            }
        ) {
            Icon(imageVector = Icons.Outlined.Home, contentDescription = "Home")
            Text(text = "Home", fontSize = 10.sp)
        }
        Column(         //CART SCREEN
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.clickable {
                if(currentScreen != FlashAppScreen.Cart){
                    navController.navigate(FlashAppScreen.Cart.name){
                        popUpTo(0)
                    }
                }
            }
        ) {
            Icon(imageVector = Icons.Outlined.ShoppingCart, contentDescription = "Cart")
            Text(text = "Cart", fontSize = 10.sp)
        }
    }
}