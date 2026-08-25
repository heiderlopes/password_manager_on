package br.com.heiderlopes.passwordmanager.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HorizontalAnimatedContent(
    currentPage: Int, modifier: Modifier = Modifier, content: @Composable (Int) -> Unit
) {
    AnimatedContent(
        targetState = currentPage, transitionSpec = {

            if (targetState > initialState) {

                slideInHorizontally { width -> width } + fadeIn() togetherWith slideOutHorizontally { width ->
                    -width
                } + fadeOut()

            } else {

                slideInHorizontally { width ->
                    -width
                } + fadeIn() togetherWith slideOutHorizontally { width ->
                    width
                } + fadeOut()
            }.using(
                SizeTransform(
                    clip = false
                )
            )
        }, modifier = modifier
    ) { page ->

        content(page)
    }
}