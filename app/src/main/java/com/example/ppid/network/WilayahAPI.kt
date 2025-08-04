package com.example.ppid.network

import com.example.ppid.data.Kota
import com.example.ppid.data.Provinsi
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("propinsi.json")
    fun getProvinsi(): Call<List<Provinsi>>

    @GET("kabupaten/{id}.json")
    fun getKota(@Path("id") provinsiId: Int): Call<List<Kota>>
}

