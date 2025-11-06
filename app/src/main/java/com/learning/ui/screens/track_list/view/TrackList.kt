package com.learning.ui.screens.track_list.view

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
                expenses = ui.data,
                onEvent = { event ->
                    viewModel.notifyTrackingDataChange(event)
                },
                sharedTransitionScope = sharedTransitionScope,
                animatedContentScope = animatedContentScope
            )
        }

        is TrackUiModel.ShowEditDialog -> {

            ExpenseEditDialogShared(
                expense = ui.selected,
                onEvent = {
                    viewModel.notifyTrackingDataChange(TrackEvent.DialogClosed)
                },
                sharedTransitionScope = sharedTransitionScope,
                animatedContentScope = animatedContentScope
            )
        }
    }

}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun ExpenseSheet(
    modifier: Modifier = Modifier,
    expenses: List<TrackingData>,
    onEvent: (TrackEvent) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedContentScope: AnimatedContentScope
) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        HeaderRow()
        HorizontalDivider(thickness = 1.dp, color = Color(0xFFE5E5E5))
        expenses.forEachIndexed { index, item ->
            ExpenseRow(
                expense = item,
                onEdit = onEvent,
                showDivider = index != expenses.lastIndex,
                sharedTransitionScope = sharedTransitionScope,
                animatedContentScope = animatedContentScope,
            )
        }
    }
}


@Composable
private fun HeaderRow() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HeaderCell(modifier = Modifier.weight(1f), "Expense")
        HeaderCell(modifier = Modifier.weight(1f), "Method")
        HeaderCell(modifier = Modifier.weight(1f), "Amount")
        Spacer(Modifier.width(32.dp))
    }
}

@Composable
private fun HeaderCell(
    modifier: Modifier,
    text: String,
) {
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.labelMedium.copy(
            color = Color.Gray,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp
        )
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun ExpenseRow(
    expense: TrackingData,
    onEdit: (TrackEvent) -> Unit,
    showDivider: Boolean,
    animatedContentScope: AnimatedContentScope,
    sharedTransitionScope: SharedTransitionScope,
) {
    with(sharedTransitionScope) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                    ) {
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
                    modifier = Modifier
                        .weight(1.5f)
                        .sharedElement(
                            rememberSharedContentState(key = "expense-${expense.expense}"),
                            animatedVisibilityScope = animatedContentScope
                        )
                )
                Text(
                    text = expense.method,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.DarkGray
                    ),
                    modifier = Modifier
                        .weight(1.2f)
                        .sharedElement(
                            rememberSharedContentState(key = "method-${expense.expense}"),
                            animatedVisibilityScope = animatedContentScope
                        )
                )
                Text(
                    text = "$${expense.amount.toInt()}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .sharedElement(
                            rememberSharedContentState(key = "method-${expense.expense}"),
                            animatedVisibilityScope = animatedContentScope
                        ),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                )
            }
            if (showDivider)
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFEAEAEA))
        }
    }
}
