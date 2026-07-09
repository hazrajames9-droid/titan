package com.titan.ide.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AIScreen() {
    var prompt by rememberSaveable { mutableStateOf("Generate a Compose screen for a project dashboard") }
    var response by rememberSaveable { mutableStateOf("AI assistant ready to generate code, explain files, fix errors, and suggest architecture.") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("AI Assistant", style = MaterialTheme.typography.headlineSmall)
        Text("Supports OpenRouter, OpenAI, Gemini, Claude, DeepSeek, Mistral, Groq, Ollama, LM Studio, and custom compatible endpoints.", style = MaterialTheme.typography.bodyMedium)
        OutlinedTextField(value = prompt, onValueChange = { prompt = it }, label = { Text("Prompt") }, modifier = Modifier.fillMaxSize(0.95f))
        Button(onClick = { response = "AI response for: $prompt" }) {
            Text("Run AI Request")
        }
        Card(modifier = Modifier.padding(top = 8.dp)) {
            Text(response, modifier = Modifier.padding(16.dp))
        }
    }
}
