package com.learning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.learning.ui.screens.track_list.view.TrackSheetList
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainContent()
        }
    }

    @OptIn(ExperimentalSharedTransitionApi::class)
    @Composable
    fun MainContent(modifier: Modifier = Modifier) {
        val navController = rememberNavController()

        SharedTransitionLayout {
            NavHost(
                navController = navController,
                startDestination = "track_sheet"
            ) {
                composable("track_sheet") {
                    TrackSheetList(
                        modifier = Modifier,
                        onEvent = {},
                        animatedContentScope = this,
                        sharedTransitionScope = this@SharedTransitionLayout
                    )
                }
            }
        }
    }
}