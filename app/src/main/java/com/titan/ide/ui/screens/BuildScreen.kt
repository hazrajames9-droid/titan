package com.titan.ide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BuildScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Build & Deploy", style = MaterialTheme.typography.headlineSmall)
        Text("Gradle, APK, AAB, debug/release builds, signing, install, and build logs are built into the experience.", style = MaterialTheme.typography.bodyMedium)
        Button(onClick = {}) {
            Text("Build Debug APK")
        }
        Card {
            Text("BUILD SUCCESSFUL\n• app-debug.apk\n• app-release.aab", modifier = Modifier.padding(16.dp))
        }
    }
}
