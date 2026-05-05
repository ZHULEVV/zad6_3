package com.example.zad6_3

import android.app.Application
import com.example.zad6_3.data.local.TokenDataStore
import com.example.zad6_3.data.remote.api.AuthApiService
import com.example.zad6_3.data.repository.AuthRepositoryImpl
import com.example.zad6_3.domain.repository.AuthRepository

class App : Application() {
    val tokenDataStore by lazy { TokenDataStore(this) }
    val apiService by lazy { AuthApiService() }
    val repository: AuthRepository by lazy { AuthRepositoryImpl(apiService, tokenDataStore) }
}
