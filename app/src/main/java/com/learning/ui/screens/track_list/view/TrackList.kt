package com.learning.ui.screens.track_list.view

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.IntegerRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.learning.R
import com.learning.ui.screens.track_list.states.TrackEvent
import com.learning.ui.screens.track_list.states.TrackUiModel
import com.learning.ui.screens.track_list.states.TrackingData
import com.learning.ui.screens.track_list.viewmodel.TrackingDataViewModel

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun TrackSheetList(
    modifier: Modifier = Modifier,
    onEvent: (TrackEvent) -> Unit,
    animatedContentScope: AnimatedContentScope,
    sharedTransitionScope: SharedTransitionScope
) {
    val viewModel: TrackingDataViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    when (val ui = state) {
        is TrackUiModel.Data -> {
            ExpenseSheet(
                modifier = modifier,
                expenses = ui.data,
                selectedTrack = ui.selectedTrack,
                onEvent = viewModel::notifyTrackingDataChange,
                sharedTransitionScope = sharedTransitionScope
            )
        }

        is TrackUiModel.Loading -> { /* Your loading state */
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun ExpenseSheet(
    modifier: Modifier = Modifier,
    expenses: List<TrackingData>,
    onEvent: (TrackEvent) -> Unit,
    selectedTrack: TrackingData?,
    sharedTransitionScope: SharedTransitionScope,
) {
    val isAnyTrackSelected = selectedTrack != null
    val blurEffect = if (isAnyTrackSelected && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        RenderEffect.createBlurEffect(16f, 16f, Shader.TileMode.DECAL)
            .asComposeRenderEffect()
    } else {
        null
    }
    Scaffold() { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .graphicsLayer {
                        renderEffect = blurEffect
                    }
            ) {
                HeaderRow()
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFE5E5E5))
            }
            expenses.forEachIndexed { index, item ->
                AnimatedContent(
                    targetState = selectedTrack?.id == item.id,
                    label = "expense-item-animation",
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(300)) togetherWith
                                fadeOut(animationSpec = tween(300)))
                            .using(SizeTransform(clip = true))
                    }
                ) { isExpanded ->
                    if (isExpanded) {
                        ExpenseEditView(
                            modifier = Modifier
                                .graphicsLayer {
                                    renderEffect = null
                                },
                            isVisible = true,
                            expense = item,
                            onEvent = onEvent,
                            sharedTransitionScope = sharedTransitionScope,
                            animatedContentScope = this
                        )
                    } else {
                        ExpenseRow(
                            expense = item,
                            onEdit = { event ->
                                if (isAnyTrackSelected)
                                    return@ExpenseRow
                                onEvent(event)
                            },
                            showDivider = index != expenses.lastIndex,
                            sharedTransitionScope = sharedTransitionScope,
                            animatedContentScope = this,
                            modifier = Modifier
                                .graphicsLayer {
                                    renderEffect = blurEffect
                                },
                        )
                    }
                }
            }
        }
    }
}


@Composable
private fun HeaderRow() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HeaderCell(
            modifier = Modifier.weight(1f), "Expense",
            resId = R.drawable.ic_expense
        )
        HeaderCell(
            modifier = Modifier.weight(1f), "Method",
            resId = R.drawable.ic_category
        )
        HeaderCell(
            modifier = Modifier.weight(1f), "Amount",
            resId = R.drawable.ic_amount
        )
    }
}

@Composable
fun HeaderCell(
    modifier: Modifier,
    text: String,
    @DrawableRes resId: Int,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Image(
            painter = painterResource(resId),
            contentDescription = text,
            modifier = Modifier
                .size(20.dp),
            colorFilter = ColorFilter.tint(
                color = Color.Gray
            )
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            textAlign = TextAlign.Left,
            style = MaterialTheme.typography.labelMedium.copy(
                color = Color.Gray,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun ExpenseRow(
    modifier: Modifier,
    expense: TrackingData,
    onEdit: (TrackEvent) -> Unit,
    showDivider: Boolean,
    animatedContentScope: AnimatedContentScope,
    sharedTransitionScope: SharedTransitionScope,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource =
        remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    with(sharedTransitionScope) {
        Column(modifier = modifier) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                    ) {
                        haptic.performHapticFeedback(HapticFeedbackType.Confirm)
                        onEdit(TrackEvent.EventClicked(expense))
                    }
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = expense.expense,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    textAlign = TextAlign.Left,
                    modifier = Modifier
                        .weight(1f)
                        .sharedElement(
                            rememberSharedContentState(key = "expense-${expense.id}"),
                            animatedVisibilityScope = animatedContentScope
                        )
                )
                Text(
                    textAlign = TextAlign.Left,
                    text = expense.method,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.DarkGray
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .sharedElement(
                            rememberSharedContentState(key = "method-${expense.id}"),
                            animatedVisibilityScope = animatedContentScope
                        )
                )
                Row(
                    modifier = Modifier
                        .weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "$${expense.amount.toInt()}",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier
                            .sharedElement(
                                rememberSharedContentState(key = "amount-${expense.id}"),
                                animatedVisibilityScope = animatedContentScope
                            ),
                        textAlign = TextAlign.Left
                    )
                    Image(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        colorFilter = ColorFilter.tint(
                            color = Color.Gray.copy(alpha = 0.8F)
                        )
                    )
                }
            }
            if (showDivider)
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFEAEAEA))
        }
    }
}
