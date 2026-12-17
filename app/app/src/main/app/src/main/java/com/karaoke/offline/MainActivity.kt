
package com.karaoke.offline

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KaraokeHome()
        }
    }
}

@Composable
fun KaraokeHome() {
    var selected by remember {
        mutableStateOf("Home")
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎤 KARAOKE OFFLINE PRO",
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "Sing Your Favorite Songs!",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = { selected = "Song Library" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🎵 Song Library")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { selected = "Import Songs" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📂 Import Songs")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { selected = "Now Playing" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("▶ Now Playing")
                }

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = selected,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Your karaoke experience starts here.",
                    fontSize = 14.sp
                )
            }
        }
    }
}
