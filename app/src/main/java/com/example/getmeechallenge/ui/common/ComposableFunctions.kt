package com.example.getmeechallenge.ui.common

import androidx.annotation.RawRes
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SmartDisplay
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.domain.model.ExpenseCategory

/**
Returns an icon associated with each ExpenseCategory.
This is used to visually represent categories in the UI.
 */
fun ExpenseCategory.getIcon(): ImageVector = when (this) {
    ExpenseCategory.ENTERTAINMENT -> Icons.Filled.Movie
    ExpenseCategory.FOOD -> Icons.Filled.Restaurant
    ExpenseCategory.STREAMING_SERVICES -> Icons.Filled.SmartDisplay
    ExpenseCategory.STATIONERY -> Icons.Filled.Create
    ExpenseCategory.HOME_LOAN -> Icons.Filled.Home
    ExpenseCategory.PERSONAL_LOAN -> Icons.Filled.AccountBalance
}

/**
Composable to display a Lottie animation from a raw resource file.
Animates the Lottie indefinitely and allows specifying the size.
Useful for showing loading states or empty data animations.
 */
@Composable
fun LottieFromAssets(
    @RawRes asset:  Int,
    size: Dp = 200.dp
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(asset))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever
    )

    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = Modifier.size(size)
    )
}