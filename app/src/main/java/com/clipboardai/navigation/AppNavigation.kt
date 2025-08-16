package com.clipboardai.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.clipboardai.ai.GemmaModel
import com.clipboardai.repository.ClipboardRepository
import com.clipboardai.services.TextEnrichmentService
import com.clipboardai.ui.screens.CategoryExplanationScreen
import com.clipboardai.ui.screens.ClipboardDetailScreen
import com.clipboardai.ui.screens.MainScreenV2
import com.clipboardai.ui.screens.SearchScreen
import com.clipboardai.ui.viewmodels.ClipboardDetailViewModel
import com.clipboardai.ui.viewmodels.MainViewModel
import com.clipboardai.ui.viewmodels.SearchViewModel

sealed class AppDestination(val route: String) {
    object Main : AppDestination("main")
    object Search : AppDestination("search")
    object Detail : AppDestination("detail/{itemId}") {
        fun createRoute(itemId: Long) = "detail/$itemId"
    }
    object Categories : AppDestination("categories")
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    clipboardRepository: ClipboardRepository,
    gemmaModel: GemmaModel,
    textEnrichmentService: TextEnrichmentService
) {
    // Create ViewModels - in a real app, these would be properly injected
    val mainViewModel: MainViewModel = remember {
        MainViewModel(clipboardRepository)
    }
    
    val searchViewModel: SearchViewModel = remember {
        SearchViewModel(clipboardRepository, gemmaModel)
    }
    
    val clipboardDetailViewModel: ClipboardDetailViewModel = remember {
        ClipboardDetailViewModel(clipboardRepository, gemmaModel)
    }
    
    NavHost(
        navController = navController,
        startDestination = AppDestination.Main.route
    ) {
        composable(AppDestination.Main.route) {
            MainScreenV2(
                mainViewModel = mainViewModel,
                onNavigateToSearch = {
                    navController.navigate(AppDestination.Search.route)
                },
                onNavigateToDetail = { itemId ->
                    navController.navigate(AppDestination.Detail.createRoute(itemId))
                },
                onNavigateToSettings = {
                    // Settings navigation to be implemented
                }
            )
        }
        
        composable(AppDestination.Search.route) {
            SearchScreen(
                viewModel = searchViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToDetail = { itemId ->
                    navController.navigate(AppDestination.Detail.createRoute(itemId))
                },
                onFavoriteToggle = { itemId ->
                    mainViewModel.toggleFavorite(itemId)
                }
            )
        }
        
        composable(AppDestination.Detail.route) { backStackEntry ->
            val itemIdString = backStackEntry.arguments?.getString("itemId")
            val itemId = itemIdString?.toLongOrNull() ?: 0L
            
            ClipboardDetailScreen(
                itemId = itemId,
                viewModel = clipboardDetailViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(AppDestination.Categories.route) {
            CategoryExplanationScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
