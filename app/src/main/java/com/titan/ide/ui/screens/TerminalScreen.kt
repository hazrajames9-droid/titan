package com.titan.ide.ui.screens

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
fun TerminalScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Integrated Terminal", style = MaterialTheme.typography.headlineSmall)
        Text("Bash, BusyBox, Git, SSH, curl, wget, Node.js, npm, pnpm, Yarn, Python, Java, Gradle, ADB, and SDK tools.", style = MaterialTheme.typography.bodyMedium)
        Card(modifier = Modifier.padding(top = 12.dp)) {
            Text("root@titan:~# git status\nOn branch main\nYour branch is up to date with 'origin/main'.", modifier = Modifier.padding(16.dp))
        }
    }
}
