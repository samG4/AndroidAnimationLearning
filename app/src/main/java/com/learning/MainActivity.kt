package com.learning

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavOptions
import androidx.navigation.NavType
import androidx.navigation.Navigator
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.learning.data.datasource.remote.image.MangaImage
import com.learning.ui.screens.detail.view.DetailScreen
import com.learning.ui.screens.gallery.view.GalleryBaseScreen
import com.learning.ui.screens.gallery.view.GalleryScreen
import com.learning.ui.screens.gallery.viewmodel.GalleryViewmodel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.json.Json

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
        val json = remember { Json { encodeDefaults = true } }
        val viewModel: GalleryViewmodel = hiltViewModel()
        val state by viewModel.uiState.collectAsStateWithLifecycle()
        SharedTransitionLayout {
            NavHost(
                navController = navController,
                startDestination = "gallery"
            ) {
                composable("gallery") {
                    val animatedVisibilityScope = this
                    GalleryBaseScreen(
                        state = state,
                        onGalleryItemClick = { image ->
                            val encoded = Uri.encode(json.encodeToString(image))
                            navController.navigate("detail/$encoded")
                        },
                        animatedVisibilityScope = animatedVisibilityScope,
                        sharedTransitionScope = this@SharedTransitionLayout,
                        onEvent = { event ->
                            viewModel.notifyEvent(event)
                        }
                    )
                }
                composable(
                    "detail/{imageJson}",
                    arguments = listOf(navArgument("imageJson") { type = NavType.StringType })
                ) { backStackEntry ->
                    val animatedVisibilityScope = this

                    val encoded =
                        backStackEntry.arguments?.getString("imageJson") ?: return@composable
                    val decodedImage = json.decodeFromString<MangaImage>(Uri.decode(encoded))
                    DetailScreen(
                        animatedVisibilityScope = animatedVisibilityScope,
                        image = decodedImage,
                        sharedTransitionScope = this@SharedTransitionLayout
                    )
                }
            }
        }
    }
}