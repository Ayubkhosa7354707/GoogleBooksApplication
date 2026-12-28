package com.ayub.khosa.googlebooksapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ayub.khosa.googlebooksapplication.feature.MainScreen
import com.ayub.khosa.googlebooksapplication.feature.MainScreenViewModel
import com.ayub.khosa.googlebooksapplication.ui.theme.GoogleBooksApplicationTheme

class MainActivity : ComponentActivity() {

    private var mainScreenViewModel: MainScreenViewModel = MainScreenViewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoogleBooksApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "GoogleBooksApplication",
//                        modifier = Modifier.padding(innerPadding)
//                    )

                    MainScreen(
                        mainScreenViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GoogleBooksApplicationTheme {
        Greeting("Android")
    }
}