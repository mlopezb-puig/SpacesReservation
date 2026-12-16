package com.example.spacesreservation

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spacesreservation.data.SpaceRepository
import com.example.spacesreservation.ui.screen.spaces.SpacesViewModel
import com.example.spacesreservation.ui.theme.SpacesReservationTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpacesReservationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    SpacesScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SpacesScreen() {
    val viewModel: SpacesViewModel = viewModel()
    val spacesList by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        LazyColumn() {
            items(spacesList.spaces) { spa ->
                Text(text = spa.name,
                    modifier = Modifier.border(1.dp, Color.Black, RectangleShape).padding(10.dp).width(175.dp))
            }
        }
        Button(modifier = Modifier.padding(top = 175.dp), onClick = {}) {
            Text("Les meves reserves")
        }
    }
}