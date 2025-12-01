    package com.example.post7_228

    import android.content.Intent
    import android.os.Bundle
    import android.widget.Toast
    import androidx.appcompat.app.AppCompatActivity
    import androidx.recyclerview.widget.LinearLayoutManager
    import com.example.post7_228.databinding.ActivityMainBinding
    import retrofit2.Call
    import retrofit2.Callback
    import retrofit2.Response
    import retrofit2.Retrofit
    import retrofit2.converter.gson.GsonConverterFactory
    import okhttp3.OkHttpClient
    import okhttp3.logging.HttpLoggingInterceptor
    import java.util.concurrent.TimeUnit

    class MainActivity : AppCompatActivity() {

        private lateinit var binding: ActivityMainBinding
        private lateinit var adapter: BookAdapter

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            supportActionBar?.title = "Harry Potter Books"

            binding.rvBooks.layoutManager = LinearLayoutManager(this)

            fetchBooks()
        }

        private fun fetchBooks() {
            // Create logging interceptor
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }

            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl("https://potterapi-fedeperin.vercel.app/")
                .addConverterFactory(GsonConverterFactory.create())
                .client(okHttpClient)
                .build()

            val api = retrofit.create(ApiService::class.java)

            api.getBooks().enqueue(object : Callback<List<Book>> {
                override fun onResponse(
                    call: Call<List<Book>>,
                    response: Response<List<Book>>
                ) {
                    if (response.isSuccessful) {
                        val books = response.body() ?: emptyList()

                        adapter = BookAdapter(books) { book ->
                            val intent = Intent(this@MainActivity, DetailActivity::class.java).apply {
                                putExtra("title", book.title)
                                putExtra("releaseDate", book.releaseDate)
                                putExtra("description", book.description)
                                putExtra("pages", book.pages ?: 0)
                                putExtra("author", "J.K. Rowling")
                                putExtra("coverUrl", book.cover)
                                putExtra("number", book.number ?: 0)
                                putExtra("originalTitle", book.originalTitle)
                            }
                            startActivity(intent)
                        }

                        binding.rvBooks.adapter = adapter
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }
    }