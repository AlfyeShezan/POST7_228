package com.example.post7_228

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.post7_228.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val coverUrl = intent.getStringExtra("coverUrl")

        binding.txtDetailTitle.text = title ?: "No Title"
        supportActionBar?.title = title ?: "Book Detail"

        if (!originalTitle.isNullOrEmpty()) {
            binding.txtDetailOriginalTitle.text = originalTitle
            binding.txtDetailOriginalTitle.visibility = View.VISIBLE
        } else {
            binding.txtDetailOriginalTitle.visibility = View.GONE
        }

        binding.txtDetailRelease.text = if (!releaseDate.isNullOrEmpty()) {
            releaseDate
        } else {
            "Release Date: Unknown"
        }

        binding.txtDetailDesc.text = description ?: "No description available"

        if (pages > 0) {
            binding.txtDetailPages.text = "Pages: $pages"
            binding.txtDetailPages.visibility = View.VISIBLE
        } else {
            binding.txtDetailPages.visibility = View.GONE
        }

        if (!coverUrl.isNullOrEmpty()) {
            Glide.with(this)
                .load(coverUrl)
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.ic_book_placeholder)
                        .error(R.drawable.ic_book_placeholder)
                        .transform(RoundedCorners(30))
                )
                .into(binding.imgDetailCover)
        } else {
            binding.imgDetailCover.setImageResource(R.drawable.ic_book_placeholder)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}