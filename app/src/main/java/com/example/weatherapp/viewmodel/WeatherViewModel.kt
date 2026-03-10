
package com.example.weatherapp.viewmodel

import androidx.lifecycle.*
import kotlinx.coroutines.launch
import com.example.weatherapp.network.RetrofitClient
import com.example.weatherapp.data.WeatherResponse

class WeatherViewModel : ViewModel() {

    private val apiKey = "e29c2f48414f1dccfeaad4e0b5a6add5"

    private val _weather = MutableLiveData<WeatherResponse>()
    val weather: LiveData<WeatherResponse> = _weather

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getWeatherByCity(city, apiKey)
                if (response.isSuccessful) {
                    _weather.value = response.body()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
