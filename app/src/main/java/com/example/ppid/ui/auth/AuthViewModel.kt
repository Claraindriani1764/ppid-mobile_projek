package com.example.ppid.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.ppid.data.repository.AuthRepository
import com.example.ppid.util.Resource
import kotlinx.coroutines.Dispatchers
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class  AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    fun login(username: String, password: String) = liveData(Dispatchers.IO) {
        emit(Resource.Loading)
        try {
            val response = repository.login(username, password)
            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }

    fun register(
        nik: String,
        namaLengkap: String,
        pekerjaan: String,
        alamat: String,
        telepon: String,
        email: String,
        username: String,
        namaLembaga: String,
        provinsi: String,
        kotaKab: String,
        ktpFile: File
    ) = liveData(Dispatchers.IO) {
        emit(Resource.Loading)
        try {
            val textPlain = "text/plain".toMediaType()

            val nikBody = nik.toRequestBody(textPlain)
            val namaLengkapBody = namaLengkap.toRequestBody(textPlain)
            val pekerjaanBody = pekerjaan.toRequestBody(textPlain)
            val alamatBody = alamat.toRequestBody(textPlain)
            val teleponBody = telepon.toRequestBody(textPlain)
            val emailBody = email.toRequestBody(textPlain)
            val usernameBody = username.toRequestBody(textPlain)
            val namaLembagaBody = namaLembaga.toRequestBody(textPlain)
            val provinsiBody = provinsi.toRequestBody(textPlain)
            val kotaKabBody = kotaKab.toRequestBody(textPlain)

            val ktpRequestBody = ktpFile.asRequestBody("image/*".toMediaType())
            val ktpPart = okhttp3.MultipartBody.Part.createFormData("ktp", ktpFile.name, ktpRequestBody)

            val response = repository.register(
                nikBody, namaLengkapBody, pekerjaanBody, alamatBody, teleponBody,
                emailBody, usernameBody, namaLembagaBody, provinsiBody, kotaKabBody, ktpPart
            )

            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }
}