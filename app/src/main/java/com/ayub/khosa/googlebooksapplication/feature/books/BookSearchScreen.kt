package com.ayub.khosa.googlebooksapplication.feature.books

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.ayub.khosa.googlebooksapplication.api.booksapi.BookItem
import com.ayub.khosa.googlebooksapplication.utils.PrintLogs

@Composable
fun BookSearchScreen(viewModel: BooksViewModel ,modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search books") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { viewModel.searchBooks(query) }) {
                Text("Search")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {
            is BooksUiState.Idle -> Text("Enter a title, author, or ISBN to search.")
            is BooksUiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            is BooksUiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
            is BooksUiState.Success -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.books, key = { it.id }) { book ->
                        BookRow(book)
                    }
                }
            }
        }
    }
}

@Composable
fun BookRow(book: BookItem) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(12.dp)) {


            AsyncImage(
                model = book.volumeInfo.imageLinks?.secureThumbnail,
                contentDescription = book.volumeInfo.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(64.dp, 96.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(book.volumeInfo.title, style = MaterialTheme.typography.titleMedium)
                if (book.volumeInfo.authors.isNotEmpty()) {
                    Text(
                        text = book.volumeInfo.authors.joinToString(", "),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
