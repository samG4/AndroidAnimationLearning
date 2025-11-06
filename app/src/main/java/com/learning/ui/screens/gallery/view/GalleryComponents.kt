package com.learning.ui.screens.gallery.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandIn
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.learning.R
import com.learning.data.datasource.remote.image.MangaImage
import com.learning.ui.components.shimmerEffect
import com.learning.ui.screens.gallery.states.GalleryEvent
import com.learning.ui.screens.gallery.states.GalleryUiState
import kotlinx.coroutines.delay


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun GalleryImageItem(
    image: MangaImage,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 8.dp,
    onClick: (() -> Unit)? = null,
    animatedVisibilityScope: AnimatedVisibilityScope,

    sharedTransitionScope: SharedTransitionScope,
) {
    val painter = rememberAsyncImagePainter(
        model = ImageRequest.Builder(LocalContext.current)
            .data(image.image)
            .crossfade(true)
            .diskCachePolicy(CachePolicy.ENABLED)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .build(),
        contentScale = ContentScale.Crop
    )


    with(sharedTransitionScope) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .aspectRatio(listOf(0.7f, 0.8f, 1f, 1.2f, 1.4f).random())
                    .clickable(enabled = onClick != null) { onClick?.invoke() },
                shape = RoundedCornerShape(cornerRadius),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painter,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .sharedElement(
                                sharedContentState = rememberSharedContentState("image_${image.id}"),
                                animatedVisibilityScope = animatedVisibilityScope,
                            )

                    )

                    when (painter.state) {
                        is AsyncImagePainter.State.Loading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(8.dp))
                                    .shimmerEffect()
                            )
                        }

                        is AsyncImagePainter.State.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.LightGray),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_launcher_background),
                                    contentDescription = null
                                )
                            }
                        }

                        else -> Unit
                    }
                }
            }
            Text(
                text = image.title,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 12.dp)
                    .sharedElement(
                        sharedContentState = rememberSharedContentState("text_${image.id}"),
                        animatedVisibilityScope = animatedVisibilityScope,
                    )
            )
        }
    }
}

@Composable
fun CustomPullRefreshIndicator(
    state: PullToRefreshState,
    refreshing: Boolean,
    modifier: Modifier = Modifier
) {
    val progress = state.distanceFraction

    val scale = if (refreshing) 1f else (0.5f + (progress * 0.5f)).coerceIn(0.5f, 1f)
    val rotation by rememberInfiniteTransition(label = "spin").animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Box(
        modifier = modifier
            .padding(top = 12.dp)
            .size((36.dp * scale))
            .scale(scale)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawArc(
                color = if (refreshing) Color(0xFF00796B) else Color.Gray.copy(alpha = 0.5f),
                startAngle = if (refreshing) rotation else 270f,
                sweepAngle = if (refreshing) 270f else progress * 270f,
                useCenter = false,
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun GalleryContentScreen(
    modifier: Modifier,
    state: GalleryUiState.Success,
    onEvent: (GalleryEvent) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
) {
    var isRefreshing by remember { mutableStateOf(false) }
    val refreshState = rememberPullToRefreshState()
    val pullOffset = refreshState.distanceFraction * 120f

    Box(
        modifier = Modifier
            .pullToRefresh(
                isRefreshing = isRefreshing,
                onRefresh = {
                    isRefreshing = true
                    onEvent(GalleryEvent.PullToRefresh)
                },
                state = refreshState
            )
    ) {
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Adaptive(minSize = 140.dp),
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .graphicsLayer {
                    translationY = pullOffset
                },
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalItemSpacing = 8.dp
        ) {
            items(
                count = state.images.size,
                key = { index -> state.images[index].id }
            ) { index ->
                GalleryImageItem(
                    image = state.images[index],
                    modifier = Modifier
                        .fillMaxWidth(),
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = animatedVisibilityScope,
                    onClick = {
                        onEvent(GalleryEvent.ImageClicked(state.images[index]))
                    }
                )
            }
        }
        CustomPullRefreshIndicator(
            state = refreshState,
            refreshing = isRefreshing,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
    if (isRefreshing) {
        LaunchedEffect(Unit) {
            onEvent(GalleryEvent.PullToRefresh)
            delay(1000)
            isRefreshing = false
        }
    }
}