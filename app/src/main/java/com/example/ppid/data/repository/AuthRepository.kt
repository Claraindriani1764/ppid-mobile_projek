package com.example.ppid.data.repository

import com.example.ppid.data.model.LoginRequest
import com.example.ppid.data.network.AuthApiService
import okhttp3.MultipartBody
import okhttp3.RequestBody

class AuthRepository {

    suspend fun login(username: String, password: String) =
        AuthApiService.api.login(LoginRequest(username, password))

    suspend fun register(
        nik: RequestBody,
        namaLengkap: RequestBody,
        pekerjaan: RequestBody,
        alamat: RequestBody,
        telepon: RequestBody,
        email: RequestBody,
        username: RequestBody,
        namaLembaga: RequestBody,
        provinsi: RequestBody,
        kotaKab: RequestBody,
        ktp: MultipartBody.Part
    ) = AuthApiService.api.register(
        nik, namaLengkap, pekerjaan, alamat, telepon,
        email, username, namaLembaga, provinsi, kotaKab, ktp
    )
}
