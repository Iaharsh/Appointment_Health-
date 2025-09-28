package com.example.taptoheal.feature.detail.topDoctors

import android.R.attr.numStars
import android.content.res.ColorStateList
import android.widget.RatingBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun ComposeRatingBar(
    rating: Float,
    stars: Int = 5,
    modifier: Modifier = Modifier
) {
    val starTint = Color(0xFFffc160).toArgb()

    AndroidView(
        modifier = modifier,
        factory = { context ->
            RatingBar(context, null, android.R.attr.ratingBarStyleSmall).apply {
                setNumStars(stars)
                setStepSize(0.5f)
                setIsIndicator(true)
                progressTintList = ColorStateList.valueOf(starTint)
            }
        },
        update = {rb ->
            rb.setRating(rating)
        }
    )
}

