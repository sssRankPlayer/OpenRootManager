package com.example.openrootmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.openrootmanager.root.SuClient

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StatusScreen()
            }
        }
    }
}

@Composable
fun StatusScreen(viewModel: RootViewModel = viewModel()) {
    val result by viewModel.result.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("OpenRootManager", style = MaterialTheme.typography.headlineSmall)
        Text("Manages an already installed root backend. It does not obtain root by exploiting vulnerabilities.")

        Button(onClick = viewModel::checkRoot) {
            Text("Check root access")
        }

        when {
            result == null -> Text("Press the button to check access.")
            result?.granted == true -> Text(
                "Root access granted.\n\n${result?.output}",
                color = Color(0xFF2E7D32)
            )
            else -> Text(
                "Root access is unavailable or was denied.\n\n${result?.output}",
                color = Color(0xFFC62828)
            )
        }
    }
}
