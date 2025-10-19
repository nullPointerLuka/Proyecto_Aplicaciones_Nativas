package com.example.tienda.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.models.Product

class CartAdapter(
    private var cartItems: List<Product>,
    private val onRemoveClick: (Product) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.imgProduct)
        val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvProductPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val tvProductQuantity: TextView = itemView.findViewById(R.id.tvProductQuantity)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val product = cartItems[position]
        holder.imgProduct.setImageResource(product.imageResId)
        holder.tvProductName.text = product.name
        holder.tvProductPrice.text = "$${"%.2f".format(product.price)}"
        holder.tvProductQuantity.text = "x${product.quantity}"


        holder.btnRemove.setOnClickListener {
            onRemoveClick(product)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateData(newList: List<Product>) {
        this.cartItems = newList
        notifyDataSetChanged()
    }
}
