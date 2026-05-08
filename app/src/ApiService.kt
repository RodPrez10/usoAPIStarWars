package com.example.starwarsapp

import retrofit2.http.GET

interface ApiService {

    @GET("people/")
    suspend fun getCharacters(): StarWarsResponse
}