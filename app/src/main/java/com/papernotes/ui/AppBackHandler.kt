package com.papernotes.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable

/** Android back-navigation hook used by the shared UI. */
@Composable
fun AppBackHandler(enabled: Boolean, onBack: () -> Unit) {
    BackHandler(enabled = enabled, onBack = onBack)
}
