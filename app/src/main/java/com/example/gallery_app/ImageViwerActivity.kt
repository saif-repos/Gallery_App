package com.example.gallery_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.gallery_app.Adapters.ImagePagerAdapter
import com.example.gallery_app.Adapters.PicAdapter
import com.example.gallery_app.Models.PicModel
import com.example.gallery_app.databinding.ActivityImageViwerBinding

class ImageViwerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageViwerBinding
    private lateinit var imageList: List<PicModel>
    private var currentPosition: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageViwerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imageList = PicAdapter.imagesList
        currentPosition = intent.getIntExtra("position", 0)

        val adapter = ImagePagerAdapter(this, imageList)
        binding.viewPager.adapter = adapter
        binding.viewPager.setCurrentItem(currentPosition, false)

        updateCounter(currentPosition)

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateCounter(position)
            }
        })
    }

    private fun updateCounter(position: Int) {
        binding.imageCounter.text = "${position + 1} / ${imageList.size}"
    }
}