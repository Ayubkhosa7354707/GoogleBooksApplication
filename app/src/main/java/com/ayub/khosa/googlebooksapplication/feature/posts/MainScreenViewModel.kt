package com.ayub.khosa.googlebooksapplication.feature.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.googlebooksapplication.api.RetrofitClient
import com.ayub.khosa.googlebooksapplication.utils.PrintLogs
import kotlinx.coroutines.launch

class MainScreenViewModel : ViewModel() {



    fun fetchPost(id: Int) {
        viewModelScope.launch {
            try {

                val posts = RetrofitClient.apiService.getPosts()

                posts.forEach { post->
                    PrintLogs.printInfo("Post -> "+post.title)

                }





            } catch (e: Exception) {

                // Handle network or parsing errors
                PrintLogs.printE("Exception -> "+e.message)
                e.printStackTrace()
            }
        }
    }
}