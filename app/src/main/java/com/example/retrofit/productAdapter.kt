package com.example.retrofit

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofit.Data.DataModel
import com.example.retrofit.databinding.ItemListBinding


class productAdapter(private val products : List<DataModel>) : RecyclerView.Adapter<productAdapter.ProductViewHolder>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.bind(products[position])

    }

    override fun getItemCount(): Int {
        return products.size
    }

    class ProductViewHolder(val binding: ItemListBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(product: DataModel) {
            with(binding) {
                Glide.with(root.context)
                    .load(product.images.firstOrNull())
                    .into(imageView)

                textView.text = product.title
                textViewtwo.text = "$${product.price}"
            }


        }
    }
}