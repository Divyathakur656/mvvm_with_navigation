package com.mvvm.mvvmapp.networks

import com.mvvm.mvvmapp.models.UniversityModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {

    @GET("search")
    suspend fun getUniversities(@Query("country") country:String): Response<List<UniversityModel>>

}