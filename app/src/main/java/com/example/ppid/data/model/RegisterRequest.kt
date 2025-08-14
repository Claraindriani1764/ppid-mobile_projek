package com.example.ppid.data.model

data class RegisterRequest(
    val nama_lengkap: String,
    val nik: String,
    val alamat: String?,
    val provinsi: String?,      // ubah nama
    val kota_kab: String?,      // ubah nama
    val telepon: String?,       // ubah nama
    val email: String,
    val username: String,
    val password: String,
    val password_confirmation: String
)

