package vn.edu.vlsc.lab6_retrofit_api_2500114939.api

import retrofit2.http.GET
import vn.edu.vlsc.lab6_retrofit_api_2500114939.model.Product

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}