package com.example.myrecipeproject

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

private val baseurl = "www.themealdb.com/api/json/v1/1/"

private val retrofit = Retrofit.Builder().baseUrl(baseurl)
    .addConverterFactory(GsonConverterFactory.create())
    .build()
//its saying lets build connection with this URL

     val recipeService = retrofit.create(ApiService::class.java)
//Its saying we want a service that allows to get this categories.php file, which then  will convert
//into Json object



interface ApiService{
    @GET("categories.php")
    suspend fun getCategories() : CategoriesResponse
}
//Suspend keyword making calls to API's are set to be an expensive operation. Coz it could take longer than usual to display data on UI and they are
// processing asynchronously, means that they are happening in the background so to avoid boring the user during the waiting time
//Suspend keyword comes which maintain concurrency