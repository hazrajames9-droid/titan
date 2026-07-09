package com.titan.ide.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.titan.ide.R
import com.titan.ide.ui.screens.HomeScreen
import com.titan.ide.ui.screens.EditorScreen
import com.titan.ide.ui.screens.AIScreen
import com.titan.ide.ui.screens.TerminalScreen
import com.titan.ide.ui.screens.BuildScreen
import com.titan.ide.ui.screens.SettingsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TitanApp() {
    val viewModel: com.titan.ide.ui.viewmodel.MainViewModel = hiltViewModel()
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    val items = listOf(
        Triple("Home", Icons.Filled.Home, R.string.nav_home),
        Triple("Editor", Icons.Filled.Code, R.string.nav_editor),
        Triple("Explorer", Icons.Filled.FolderOpen, R.string.nav_explorer),
        Triple("AI", Icons.Filled.Memory, R.string.nav_ai),
        Triple("Terminal", Icons.Filled.Terminal, R.string.nav_terminal),
        Triple("Build", Icons.Filled.Build, R.string.nav_build),
        Triple("Settings", Icons.Filled.Settings, R.string.nav_settings),
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = {
                            Icon(item.second, contentDescription = null)
                        },
                        label = {
                            Text(stringResource(item.third))
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Top
        ) {
            when (selectedIndex) {
                0 -> HomeScreen(viewModel)
                1 -> EditorScreen()
                2 -> HomeScreen()
                3 -> AIScreen()
                4 -> TerminalScreen()
                5 -> BuildScreen()
                6 -> SettingsScreen()
                else -> HomeScreen()
            }
        }
    }
}
