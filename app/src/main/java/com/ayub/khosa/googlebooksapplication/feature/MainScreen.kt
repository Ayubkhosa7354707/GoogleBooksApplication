package com.ayub.khosa.googlebooksapplication.feature

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


import android.annotation.SuppressLint
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun MainScreen(viewModel : MainScreenViewModel ,modifier: Modifier = Modifier) {


    Box(
        modifier = modifier.wrapContentSize(), contentAlignment = Alignment.Center
    ) {


        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center, // Centers children vertically in the main axis
            horizontalAlignment = Alignment.CenterHorizontally // Centers children horizontally in the cross axis
        ) {


            Text(
                "Get observeDataworkinfo ", modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        viewModel.fetchPost(1)
                    })


        }
    }


}