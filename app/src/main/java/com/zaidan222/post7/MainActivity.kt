package com.zaidan222.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager
import com.zaidan222.post7.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadBooks()
    }

    private fun loadBooks() {
        RetrofitClient.instance.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                if (response.isSuccessful && response.body() != null) {
                    binding.recyclerView.layoutManager =
                        LinearLayoutManager(this@MainActivity)

                    binding.recyclerView.adapter =
                        BookAdapter(response.body()!!)
                } else {
                    Log.e("API_ERROR", "Response gagal / body null")
                }
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Log.e("API_ERROR", t.message ?: "Unknown error")
            }
        })
    }
}

