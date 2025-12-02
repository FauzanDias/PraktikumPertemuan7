package com.khairi.pertemuan7

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.khairi.pertemuan7.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        binding.rvBooks.setHasFixedSize(true)

        fetchBooksFromApi()
    }

    private fun fetchBooksFromApi() {
        RetrofitClient.instance.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                if (response.isSuccessful) {
                    response.body()?.let {
                        val adapter = BookAdapter(it)
                        binding.rvBooks.adapter = adapter
                    }
                } else {
                    Log.e("MainActivity", "Response not successful: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Log.e("MainActivity", "Failed to fetch data", t)
            }
        })
    }
}