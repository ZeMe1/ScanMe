package com.example.whatisthat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.whatisthat.util.safeClickable

@Composable
fun TopBar(
    onDeleteClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(100.dp)
            .fillMaxWidth()
            .background(color = Color(0xFF_1E2A3A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 24.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            CustomButton(
                modifierText = Modifier,
                text = "Delete",
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(14.dp))
                    .background(Color(0xFF_8774FF).copy(alpha = 0.2f))
                    .safeClickable(onClick = onDeleteClick)
            )

            CustomButton(
                modifierText = Modifier,
                text = "Save",
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(14.dp))
                    .background(Color(0xFF_8774FF).copy(alpha = 0.2f))
                    .safeClickable(onClick = onSaveClick)
            )
        }
    }
}