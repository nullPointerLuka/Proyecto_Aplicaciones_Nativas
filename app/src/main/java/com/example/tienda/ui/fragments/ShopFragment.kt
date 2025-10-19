package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.adapters.ProductAdapter
import com.example.tienda.models.Product
import com.example.tienda.ui.fragments.CartFragment
import com.example.tienda.ui.viewmodels.CartViewModel

class ShopFragment : Fragment() {

    private lateinit var recyclerProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_shop, container, false)

        recyclerProducts = view.findViewById(R.id.recyclerProducts)
        recyclerProducts.layoutManager = GridLayoutManager(requireContext(), 2)

        val productList = listOf(
            Product("Camiseta Urbana", 19.99, R.drawable.ic_placeholder),
            Product("Pantalón Cargo", 34.50, R.drawable.ic_placeholder),
            Product("Sudadera Oversize", 29.99, R.drawable.ic_placeholder),
            Product("Tenis Blancos", 49.99, R.drawable.ic_placeholder),
            Product("Gorra Negra", 14.99, R.drawable.ic_placeholder),
            Product("Chaqueta Jeans", 39.99, R.drawable.ic_placeholder)
        )

        productAdapter = ProductAdapter(productList) { product ->
            cartViewModel.addToCart(product)
            Toast.makeText(requireContext(), "${product.name} agregado al carrito", Toast.LENGTH_SHORT).show()
        }

        recyclerProducts.adapter = productAdapter

        val btnCart = view.findViewById<ImageButton>(R.id.btnCart)
        btnCart.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.mainFragmentContainer, CartFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
