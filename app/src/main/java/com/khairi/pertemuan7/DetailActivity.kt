package com.khairi.pertemuan7

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.khairi.pertemuan7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_BOOK = "extra_book"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        setSupportActionBar(binding.detailToolbar)
//        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val book = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_BOOK, Book::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_BOOK)
        }

        if (book != null) {
            setupBookDetails(book)
        }
    }

    private fun setupBookDetails(book: Book) {
//        binding.detailToolbar.title = book.title

        Glide.with(this)
            .load(book.cover)
            .placeholder(R.drawable.ic_launcher_background)
            .into(binding.ivDetailCover)

        binding.tvDetailTitle.text = book.title
        binding.tvDetailAuthor.text = "J.K. Rowling"
        binding.tvDetailReleaseDate.text = book.releaseDate
        binding.tvDetailPages.text = book.pages.toString()
        binding.tvDetailDescription.text = book.description
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
