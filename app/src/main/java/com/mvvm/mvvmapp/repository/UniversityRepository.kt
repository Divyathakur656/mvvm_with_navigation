package com.mvvm.mvvmapp.repository

import com.mvvm.mvvmapp.models.UniversityModel
import com.mvvm.mvvmapp.networks.ApiServices
import com.mvvm.mvvmapp.networks.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UniversityRepository(val apiServices: ApiServices) {

    suspend fun getUniversities(country: String): NetworkResult<List<UniversityModel>> {
        return try {
            val response = withContext(Dispatchers.IO) {
                apiServices.getUniversities(country)
            }
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    if(body.isEmpty()){
                        return NetworkResult.Error(Exception("No data found"))
                    }else{
                        NetworkResult.Success(body)
                    }

                } else {
                    NetworkResult.Error(Exception("Response body is null"))
                }
            } else {
                NetworkResult.Error(Exception("Error ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            NetworkResult.Error(e)
        }
    }


}