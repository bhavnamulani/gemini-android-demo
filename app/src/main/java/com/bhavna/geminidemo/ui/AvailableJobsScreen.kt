package com.bhavna.geminidemo.ui

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bhavna.geminidemo.ui.theme.GeminiAndroidDemoTheme

@Composable
fun AvailableJobsScreen() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // TopBar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF003087))
                .padding(16.dp)
        ) {
            Text("demo trying to add bg color", color = Color.White)
        }
        //card
        Card(modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp)) {

            Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Location",
                tint = Color.Gray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "STATEN ISLAND, NY, 10309",
                color = Color.Gray,
                fontSize = 13.sp
            )
        }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Color.Gray,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "STATEN ISLAND, NY, 10309",
                    color = Color.Gray,
                    fontSize = 13.sp
                )
            }

        }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun AvailableJobsScreenPreview() {
    GeminiAndroidDemoTheme {
        AvailableJobsScreen()
    }
}