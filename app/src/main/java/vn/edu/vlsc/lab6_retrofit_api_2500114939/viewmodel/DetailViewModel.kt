package vn.edu.vlsc.lab6_retrofit_api_2500114939.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import vn.edu.vlsc.lab6_retrofit_api_2500114939.model.Product
import vn.edu.vlsc.lab6_retrofit_api_2500114939.repository.ProductRepository

class DetailViewModel : ViewModel() {

    private val repository = ProductRepository()

    val product = MutableLiveData<Product>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadProduct(id: Int) {
        viewModelScope.launch {

            isLoading.value = true
            errorMessage.value = null

            try {
                product.value = repository.fetchProductById(id)

            } catch (e: Exception) {
                errorMessage.value =
                    e.localizedMessage ?: "Lỗi tải sản phẩm"

            } finally {
                isLoading.value = false
            }
        }
    }
}