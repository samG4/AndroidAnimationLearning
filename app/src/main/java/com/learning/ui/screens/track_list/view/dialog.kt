package com.learning.ui.screens.track_list.view

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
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
fun ExpenseEditDialogShared(
    expense: TrackingData,
    onEvent: (TrackEvent) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedContentScope: AnimatedContentScope
) {
    var amount by remember { mutableStateOf(expense.amount) }
    var expenseName by remember { mutableStateOf(expense.expense) }
    var method by remember { mutableStateOf(expense.method) }

    Box(
        Modifier
            .fillMaxSize()
            .blur(16.dp)
    )

    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        with(sharedTransitionScope) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .sharedElement(
                        rememberSharedContentState(key = "card-${expense.expense}"),
                        animatedVisibilityScope = animatedContentScope
                    ),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.background,
                tonalElevation = 6.dp
            ) {
                Column(
                    Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = expenseName,
                        onValueChange = {
                            expenseName = it
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .sharedElement(
                                rememberSharedContentState(key = "expense-${expense.expense}"),
                                animatedVisibilityScope = animatedContentScope
                            )
                    )
                    OutlinedTextField(
                        value = method,
                        onValueChange = {
                            method = it
                        },
                        modifier = Modifier.fillMaxWidth()
                            .sharedElement(
                                rememberSharedContentState(key = "expense-${expense.method}"),
                                animatedVisibilityScope = animatedContentScope
                            )
                    )
                    OutlinedTextField(
                        value = amount,
                        onValueChange = {
                            amount = it
                        },
                        modifier = Modifier.fillMaxWidth()
                            .sharedElement(
                                rememberSharedContentState(key = "expense-${expense.amount}"),
                                animatedVisibilityScope = animatedContentScope
                            )
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = {
                            onEvent(TrackEvent.DialogClosed)
                        }) { Text("Cancel") }
                        Spacer(Modifier.width(8.dp))
                        Button(onClick = {
                            onEvent(
                                TrackEvent.UpdateData(
                                    TrackingData(
                                        id = expense.id,
                                        expense = expenseName,
                                        method = method,
                                        amount = amount
                                    )
                                )
                            )
                        }) { Text("Done") }
                    }
                }
            }
        }
    }
}