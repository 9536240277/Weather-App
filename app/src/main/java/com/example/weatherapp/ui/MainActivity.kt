
package com.example.weatherapp.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import com.example.weatherapp.databinding.ActivityMainBinding
import com.example.weatherapp.viewmodel.WeatherViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.searchButton.setOnClickListener {
            val city = binding.cityInput.text.toString()
            viewModel.fetchWeather(city)
        }

        viewModel.weather.observe(this) {
            binding.cityName.text = it.name
            binding.temperature.text = "Temp: ${it.main.temp}"
            binding.description.text = it.weather[0].description
        }
    }
}
