package com.example.multithemeexample.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.multithemeexample.theme.appColors
import com.example.multithemeexample.viewmodel.ThemeViewModel

@Composable
fun ExampleScreen(themeViewModel: ThemeViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.appColors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Primary Text",
            color = MaterialTheme.appColors.fontDefault,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Success Text",
            color = MaterialTheme.appColors.success,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { themeViewModel.updateUserThemeChoice(false) }) {
                Text("Light Theme")
            }
            Button(onClick = { themeViewModel.updateUserThemeChoice(true) }) {
                Text("Dark Theme")
            }
            Button(onClick = { themeViewModel.updateUserThemeChoice(null) }) {
                Text("System Default")
            }
        }
    }
}

