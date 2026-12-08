package vn.edu.vlsc.lab6_retrofit_api_2500114939.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("price") val price: Double,
    @SerializedName("image") val imageUrl: String,
    @SerializedName("description") val description: String = "",
    @SerializedName("rating") val rating: Rating? = null
)

data class Rating(
    @SerializedName("rate") val rate: Double,
    @SerializedName("count") val count: Int
)