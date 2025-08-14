package com.example.ppid.data.network

object AuthApiService {
    val api: ApiService by lazy {
        ApiClient.retrofit.create(ApiService::class.java)
    }
}
