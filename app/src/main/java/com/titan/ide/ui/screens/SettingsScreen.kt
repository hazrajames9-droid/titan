package com.titan.ide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineSmall)
        Text("Editor, AI, Build, GitHub, Terminal, Appearance, Plugins, Backup & Restore.", style = MaterialTheme.typography.bodyMedium)
        Card {
            Text("Dynamic color, AMOLED dark mode, secure storage, biometric lock, and permission management are ready for integration.", modifier = Modifier.padding(16.dp))
        }
    }
}
