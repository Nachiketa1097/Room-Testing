package com.example.roomtesting.ui.listItem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.roomtesting.db.Note
import com.example.roomtesting.util.toColor

@Composable
fun NoteItem(
    noteItem: Note,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = noteItem.bgColor.toColor(), shape = RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = noteItem.date,
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray
        )
        Text(
            text = noteItem.title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.Black,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = noteItem.note,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.DarkGray,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}