package com.example.restapiproject.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.restapiproject.view.adapter.ProductAdapter
import com.example.restapiproject.viewmodel.ProductViewModel
import com.example.restapiproject.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductBinding
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: ProductAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)
        productAdapter = ProductAdapter(emptyList())



        binding.refreshBtn.setOnClickListener {
            startActivity(Intent(this, ProductActivity::class.java))
            finish()
        }


        binding.productRV.layoutManager = LinearLayoutManager(this)
        binding.productRV.adapter = productAdapter

        productViewModel.products.observe(this, Observer { products ->
            products?.let {
                productAdapter = ProductAdapter(it)
                binding.productRV.adapter = productAdapter
            }
        })
    }
}