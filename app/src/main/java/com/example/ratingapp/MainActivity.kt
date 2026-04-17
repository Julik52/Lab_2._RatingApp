package com.example.ratingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.ratingapp.ui.VoteScreen
import com.example.ratingapp.ui.theme.RatingAppTheme
import com.example.ratingapp.viewmodel.VoteViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: VoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RatingAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    VoteScreen(viewModel = viewModel)
                }
            }
        }
    }
}