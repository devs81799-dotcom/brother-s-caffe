package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.ui.CafeAppMainScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.CafeViewModel
import com.example.viewmodel.CafeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Retrieve our reactive CafeViewModel via its custom application factory
        val viewModel: CafeViewModel by viewModels {
            CafeViewModelFactory(application)
        }
        
        setContent {
            MyApplicationTheme(darkTheme = viewModel.isDarkMode) {
                CafeAppMainScreen(viewModel = viewModel)
            }
        }
    }
}
