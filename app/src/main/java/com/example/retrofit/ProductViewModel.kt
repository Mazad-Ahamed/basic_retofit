package com.example.retrofit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.Api.Apiclient.apiService
import com.example.retrofit.Data.DataModel
import kotlinx.coroutines.launch


class ProductViewModel : ViewModel() {
    private val _products = MutableLiveData<List<DataModel>>()
    val products: LiveData<List<DataModel>> get() = _products

    init {
        viewModelScope.launch {
            fetchProducts()
        }
    }

    private suspend fun fetchProducts() {
        try {
            val response = apiService.getproductdata()
            _products.postValue(response)
        } catch (e: Exception) {
            // Handle error appropriately
        }
    }
}