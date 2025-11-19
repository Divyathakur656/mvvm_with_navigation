package com.mvvm.mvvmapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvvm.mvvmapp.models.UniversityModel
import com.mvvm.mvvmapp.networks.NetworkResult
import com.mvvm.mvvmapp.repository.UniversityRepository
import kotlinx.coroutines.launch

class UniViewModel(val repository: UniversityRepository) : ViewModel()
{
    private val _universitiesState = MutableLiveData<NetworkResult<List<UniversityModel>>>()
    val universitiesState: LiveData<NetworkResult<List<UniversityModel>>> = _universitiesState

    fun fetchUniversities(country: String) {
        viewModelScope.launch {
            _universitiesState.value = NetworkResult.Loading
            val result = repository.getUniversities(country)
            _universitiesState.value = result
        }
    }




}