package com.zeynepkeskin.retrofitkotlin.service

import android.database.Observable
import com.zeynepkeskin.retrofitkotlin.model.CryptoModel
import retrofit2.Call
import retrofit2.http.GET

interface CryptoAPI {

    @GET("atilsamancioglu/K21-JSONDataSet/master/crypto.json")
    fun getData(): Call<List<CryptoModel>>
}
    //fun getData() : Observable<List<CryptoModel>>


