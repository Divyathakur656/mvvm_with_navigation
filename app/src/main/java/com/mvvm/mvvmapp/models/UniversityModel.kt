package com.mvvm.mvvmapp.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable


data class UniversityModel(
                           val country: String = "",
                           @SerializedName("web_pages")
                           val webPages: List<String>?,
                           val name: String = "",
                           val domains: List<String>?,
                           @SerializedName("state-province")
                           val stateProvince: String = "",
                           @SerializedName("alpha_two_code")
                           val alphaTwoCode: String = ""): Serializable