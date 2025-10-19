package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.models.HistoryItem
import com.example.tienda.ui.adapters.HistoryAdapter

class HistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_history, container, false)
        val recycler = view.findViewById<RecyclerView>(R.id.recyclerHistory)

        val historyList = listOf(
            HistoryItem("July 20, 2024", "$125.00", "Delivered"),
            HistoryItem("June 15, 2024", "$75.50", "Delivered"),
            HistoryItem("May 1, 2024", "$200.00", "Processing"),
            HistoryItem("April 10, 2024", "$50.00", "Delivered")
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = HistoryAdapter(historyList)
        return view
    }
}
