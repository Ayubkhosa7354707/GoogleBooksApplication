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
import com.ayub.khosa.googlebooksapplication.feature.books.BookSearchScreen
import com.ayub.khosa.googlebooksapplication.feature.books.BooksViewModel
import com.ayub.khosa.googlebooksapplication.feature.posts.MainScreen
import com.ayub.khosa.googlebooksapplication.feature.posts.MainScreenViewModel
import com.ayub.khosa.googlebooksapplication.ui.theme.GoogleBooksApplicationTheme

class MainActivity : ComponentActivity() {

    private var mainScreenViewModel: MainScreenViewModel = MainScreenViewModel()
    private var booksViewModel : BooksViewModel = BooksViewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

//            AIzaSyCtbgFX90_czZqHt_CwNr13ywAeEmCGlII

            // Client ID   819098496538-77asb01d5ar7mipvl0vpd60tclqao799.apps.googleusercontent.com
            GoogleBooksApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "GoogleBooksApplication",
//                        modifier = Modifier.padding(innerPadding)
//                    )

//                    MainScreen(
//                        mainScreenViewModel,
//                        modifier = Modifier.padding(innerPadding)
//                    )


                    BookSearchScreen(
                        booksViewModel,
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