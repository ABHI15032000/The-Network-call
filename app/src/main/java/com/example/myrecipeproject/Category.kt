package com.example.myrecipeproject

data class Category(val idCategory: String,
    val strCategory: String,
    val strCategoryThumb: String,
    val strCategoryDescription: String
    )

data class CategoriesResponse(val categories : List<Category>)


//Making data class of https://www.themealdb.com/api/json/v1/1/categories.php
