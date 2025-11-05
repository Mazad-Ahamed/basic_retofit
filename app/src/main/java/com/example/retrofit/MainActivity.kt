package com.example.retrofit

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofit.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: productAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        productViewModel = ViewModelProvider(this)[ProductViewModel::class.java]

        // Initialize adapter with empty list
        productAdapter = productAdapter(emptyList())

        // Setup RecyclerView
        binding.recycle.layoutManager = LinearLayoutManager(this)
        binding.recycle.adapter = productAdapter

        // Setup refresh button
        binding.refreshbtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Observe LiveData
        productViewModel.products.observe(this) { products ->
            products?.let {
                // Instead of recreating the adapter, update its data
                productAdapter = productAdapter(it)
                binding.recycle.adapter = productAdapter
            }
        }

    }
}