package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.ui.adapters.CartAdapter
import com.example.tienda.ui.viewmodels.CartViewModel

class CartFragment : Fragment() {

    private lateinit var rvCart: RecyclerView
    private lateinit var tvTotalAmount: TextView
    private lateinit var btnCheckout: Button
    private lateinit var adapter: CartAdapter

    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        rvCart = view.findViewById(R.id.rvCart)
        tvTotalAmount = view.findViewById(R.id.tvTotalAmount)
        btnCheckout = view.findViewById(R.id.btnCheckout)

        rvCart.layoutManager = LinearLayoutManager(requireContext())

        // 🔥 Pasamos el callback para eliminar un producto
        adapter = CartAdapter(emptyList()) { product ->
            cartViewModel.removeFromCart(product)
        }

        rvCart.adapter = adapter

        // Observamos los cambios del carrito
        cartViewModel.cartItems.observe(viewLifecycleOwner) { items ->
            adapter.updateData(items.toList())
            tvTotalAmount.text = "$${"%.2f".format(cartViewModel.getTotal())}"
        }

        // Vaciar carrito al finalizar compra
        btnCheckout.setOnClickListener {
            cartViewModel.clearCart()
        }

        return view
    }
}
