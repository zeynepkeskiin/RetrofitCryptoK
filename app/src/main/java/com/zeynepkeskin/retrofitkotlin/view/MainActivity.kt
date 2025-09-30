package com.zeynepkeskin.retrofitkotlin.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.zeynepkeskin.retrofitkotlin.R
import com.zeynepkeskin.retrofitkotlin.adapter.RecyclerViewAdapter
import com.zeynepkeskin.retrofitkotlin.model.CryptoModel
import com.zeynepkeskin.retrofitkotlin.service.CryptoAPI

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import io.reactivex.schedulers.Schedulers
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory


class MainActivity : AppCompatActivity() ,RecyclerViewAdapter.Listener{

    private val BASE_URL ="https://raw.githubusercontent.com/"
    private var cryptoModels:ArrayList<CryptoModel>? = null
    private var recyclerViewAdapter :RecyclerViewAdapter? = null

    private var compositeDisposable : CompositeDisposable? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        compositeDisposable = CompositeDisposable()


        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val layoutManager :RecyclerView.LayoutManager =LinearLayoutManager(this)
        recyclerView.layoutManager = layoutManager
        loadData()
    }
    private fun loadData(){
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(CryptoAPI::class.java)
            val call =service.getData()
                call.enqueue(object : Callback<List<CryptoModel>> {
                    override fun onResponse(
                        call: Call<List<CryptoModel>>,
                        response: Response<List<CryptoModel>>
                    ) {
                        if (response.isSuccessful){
                            response.body()?.let {
                                cryptoModels =ArrayList(it)
                                cryptoModels?.let {
                                    val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
                                    recyclerViewAdapter =RecyclerViewAdapter(it,this@MainActivity)
                                    recyclerView.adapter=recyclerViewAdapter
                                }





                                for(cryptoModel : CryptoModel in cryptoModels!!){
                                    println(cryptoModel.currency)
                                    println(cryptoModel.price)
                                }



                            }
                        }

                    }

                    override fun onFailure(call: Call<List<CryptoModel>>, t: Throwable) {
                        t.printStackTrace()

                    }

                })


    }

    override fun onItemClick(cryptoModel: CryptoModel) {
        Toast.makeText(this,"Clicked : ${cryptoModel.currency}" ,Toast.LENGTH_LONG).show()
    }
}