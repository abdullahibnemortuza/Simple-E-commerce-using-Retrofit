package com.example.restapiproject.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.restapiproject.databinding.ProductListBinding
import com.example.restapiproject.model.Product

class ProductAdapter(private val products: List<Product>) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ProductListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.bind(product)
    }

    override fun getItemCount(): Int {
        return products.size
    }

    inner class ProductViewHolder(val binding: ProductListBinding) : RecyclerView.ViewHolder(binding.root) {


        fun bind(product: Product) {
            Glide.with(binding.root)
                .load(product.images[0])
                .into(binding.productImage)

            binding.nametxt.text = product.title
            binding.pricetxt.text = "$${product.price}"
        }
    }
}