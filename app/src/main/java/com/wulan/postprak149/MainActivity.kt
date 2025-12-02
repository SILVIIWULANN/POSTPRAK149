package com.wulan.postprak149

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.wulan.postprak149.databinding.ActivityMainBinding
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var api: APIService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvBooks.layoutManager = LinearLayoutManager(this)

        api = Retrofit.Builder()
            .baseUrl("https://potterapi-fedeperin.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(APIService::class.java)

        loadBooks()
    }

    private fun loadBooks() {
        api.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(
                call: Call<List<Book>>,
                response: Response<List<Book>>
            ) {
                val books = response.body() ?: return

                val adapter = BookAdapter(books) { book ->
                    val intent = Intent(this@MainActivity, BookDetailActivity::class.java)
                    intent.putExtra("TITLE", book.title)
                    intent.putExtra("ORIGINAL_TITLE", book.originalTitle)
                    intent.putExtra("RELEASE_DATE", book.releaseDate)
                    intent.putExtra("DESCRIPTION", book.description)
                    intent.putExtra("COVER", book.cover)
                    intent.putExtra("PAGES", book.pages)
                    startActivity(intent)
                }

                binding.rvBooks.adapter = adapter
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Toast.makeText(
                    this@MainActivity,
                    "Failed: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}
