package com.zaidan222.post7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.zaidan222.post7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val date = intent.getStringExtra("date")
        val desc = intent.getStringExtra("desc")
        val cover = intent.getStringExtra("cover")
        val pages = intent.getIntExtra("pages", 0)
        val secondTitle = intent.getStringExtra("secondTitle")

        binding.titleDetail.text = title
        binding.subTitleDetail.text = secondTitle ?: ""
        binding.dateDetail.text = date
        binding.descDetail.text = desc
        binding.pagesDetail.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.coverDetail)
    }
}
