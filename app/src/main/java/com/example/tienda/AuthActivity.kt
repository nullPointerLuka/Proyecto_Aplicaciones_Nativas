package com.example.tienda

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentTransaction
import com.example.tienda.ui.fragments.WelcomeFragment

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        setContentView(R.layout.activity_auth)

        if (savedInstanceState == null) {
            val fragment = WelcomeFragment()
            val transaction: FragmentTransaction = supportFragmentManager.beginTransaction()
            transaction.replace(R.id.authFragmentContainer, fragment)
            transaction.commit()
        }
    }
}
