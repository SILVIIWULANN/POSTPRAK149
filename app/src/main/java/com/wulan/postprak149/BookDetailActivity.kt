package com.wulan.postprak149

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.wulan.postprak149.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)   // ← ini yang hilangkan POST&PRAK149
        binding.toolbar.setNavigationOnClickListener { onBackPressed() }

        val title = intent.getStringExtra("TITLE")
        val originalTitle = intent.getStringExtra("ORIGINAL_TITLE")
        val releaseDate = intent.getStringExtra("RELEASE_DATE")
        val description = intent.getStringExtra("DESCRIPTION")
        val cover = intent.getStringExtra("COVER")
        val pages = intent.getIntExtra("PAGES", 0)

        binding.txtDetailTitle.text = title
        binding.txtDetailOriginal.text = originalTitle
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.txtDetailPages.text = "Pages : $pages"

        Glide.with(this)
            .load(cover)
            .placeholder(R.drawable.ic_launcher_background)
            .into(binding.imgDetailCover)
    }
}
