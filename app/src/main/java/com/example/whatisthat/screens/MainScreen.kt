package com.example.whatisthat.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.example.whatisthat.components.BottomBar
import com.example.whatisthat.components.TopBar
import kotlin.collections.isNotEmpty

@Composable
fun MainScreen(
    imageUris: List<Uri>,
    onDeleteClick: () -> Unit,
    onSaveClick: () -> Unit,
    onScanClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF_F9FAFB)),
        topBar = {
            if (imageUris.isNotEmpty()) {
                TopBar(
                    onDeleteClick = onDeleteClick,
                    onSaveClick = onSaveClick
                )
            }
        },
        bottomBar = {
            BottomBar(onScanClick = onScanClick)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFF_F9FAFB))
                .verticalScroll(rememberScrollState())
                .padding(paddingValues),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            imageUris.forEach { uri ->
                AsyncImage(
                    model = uri,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}