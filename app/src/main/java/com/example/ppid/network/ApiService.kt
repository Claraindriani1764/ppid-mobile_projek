package com.example.ppid.data.network

import com.example.ppid.data.model.LoginRequest
import com.example.ppid.data.model.LoginResponse
import com.example.ppid.data.model.RegisterResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("pemohon/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @Multipart
    @POST("pemohon/register")
    suspend fun register(
        @Part("nik") nik: RequestBody,
        @Part("nama_lengkap") namaLengkap: RequestBody,
        @Part("pekerjaan") pekerjaan: RequestBody,
        @Part("alamat") alamat: RequestBody,
        @Part("telepon") telepon: RequestBody,
        @Part("email") email: RequestBody,
        @Part("username") username: RequestBody,
        @Part("nama_lembaga") namaLembaga: RequestBody,
        @Part("provinsi") provinsi: RequestBody,
        @Part("kota_kab") kotaKab: RequestBody,
        @Part ktp: MultipartBody.Part
    ): Response<RegisterResponse>
}
