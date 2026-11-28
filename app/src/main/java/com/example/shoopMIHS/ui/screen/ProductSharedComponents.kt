package com.example.shoopMIHS.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.shoopMIHS.R
import com.example.shoopMIHS.data.model.Product
import com.example.shoopMIHS.ui.viewmodel.ProductUiState

/** Handles Loading, Error, and Success rendering for [ProductUiState]. */
@Composable
fun ProductUiStateContent(
    uiState: ProductUiState,
    onSuccess: @Composable (ProductUiState.Success) -> Unit
) {
    when (uiState) {
        is ProductUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is ProductUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Error: ${uiState.message}",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        is ProductUiState.Success -> onSuccess(uiState)
    }
}

/** Displays a square product image loaded via Coil with a local drawable fallback. */
@Composable
fun ProductImageBox(
    product: Product,
    modifier: Modifier = Modifier,
    overlayContent: @Composable BoxScope.() -> Unit = {}
) {
    Box(modifier = modifier.fillMaxWidth()) {
        AsyncImage(
            model = product.resolveImageModel(),
            contentDescription = product.name,
            placeholder = painterResource(R.drawable.dummy_product),
            error = painterResource(R.drawable.dummy_product),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            contentScale = ContentScale.Fit
        )
        overlayContent()
    }
}

