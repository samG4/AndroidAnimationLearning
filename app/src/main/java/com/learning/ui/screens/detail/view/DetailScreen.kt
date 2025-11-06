package com.learning.ui.screens.detail.view

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.learning.data.datasource.remote.image.MangaImage
import java.util.Date

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DetailScreen(
    image: MangaImage,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    val scrollState = rememberScrollState()
    with(sharedTransitionScope) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = image.title,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .sharedElement(
                        sharedContentState = rememberSharedContentState("text_${image.id}"),
                        animatedVisibilityScope = animatedVisibilityScope,
                        boundsTransform = { _, _ ->
                            tween(500, easing = LinearOutSlowInEasing)
                        }
                    )
            )

            Image(
                painter = rememberAsyncImagePainter(image.image),
                contentDescription = image.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(300.dp)
                    .aspectRatio(3f / 4f)
                    .clip(RoundedCornerShape(0.dp))
                    .sharedElement(
                        sharedContentState = rememberSharedContentState("image_${image.id}"),
                        animatedVisibilityScope = animatedVisibilityScope,
                        boundsTransform = { _, _ ->
                            tween(600, easing = FastOutSlowInEasing)
                        }
                    )
                    .graphicsLayer{
                        translationY = scrollState.value * .2f
                    }
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(vertical = 16.dp)
            ) {
                Text(
                    "Category: ${image.category}",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text("Score: ${image.score}", style = MaterialTheme.typography.bodyMedium)
                Text(
                    "Popularity: ${image.popularity}",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    "Published: ${Date(image.publishedChapterDate * 1000)}",
                    style = MaterialTheme.typography.bodyMedium,
                )

            }
        }
    }
}