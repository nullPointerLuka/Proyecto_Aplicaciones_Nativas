package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.fragment.app.Fragment
import com.example.tienda.R

class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referencia al Spinner
        val spinnerDocumentType = view.findViewById<Spinner>(R.id.spinnerDocumentType)

        // Cargar las opciones desde strings.xml
        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.document_types,                         // <-- definido en res/values/strings.xml
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerDocumentType.adapter = adapter
        }

        // Botón Register (puedes modificar la acción más adelante)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        btnRegister.setOnClickListener {
            // Por ahora, al registrar vuelve al WelcomeFragment
            parentFragmentManager.beginTransaction()
                .replace(R.id.authFragmentContainer, WelcomeFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}
