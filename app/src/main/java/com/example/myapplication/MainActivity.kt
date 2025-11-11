package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.edit


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharedPref = getSharedPreferences("user_data", MODE_PRIVATE)

        val loginSwitch = findViewById<Button>(R.id.login_switch)
        val registerName = findViewById<EditText>(R.id.register_name)
        val registerEmail = findViewById<EditText>(R.id.register_email)
        val registerPassword = findViewById<EditText>(R.id.register_password)
        val registerGender = findViewById<RadioGroup>(R.id.gender_radio_group)
        val registerButton = findViewById<Button>(R.id.register_button)

        registerButton.setOnClickListener {
            val username = registerName.text.toString().trim()
            val email = registerEmail.text.toString().trim()
            val password = registerPassword.text.toString().trim()
            val selectedGenderId = registerGender.checkedRadioButtonId

            when {
                username.isEmpty() -> {
                    Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                    registerName.error = "Please enter your name"
                }

                email.isEmpty() -> {
                    Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
                    registerEmail.error = "Please enter your email"
                }

                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    Toast.makeText(this, "Enter a valid email address", Toast.LENGTH_SHORT).show()
                    registerEmail.error = "Enter a valid email address"
                }

                password.isEmpty() -> {
                    Toast.makeText(this, "Please enter your password", Toast.LENGTH_SHORT).show()
                    registerPassword.error = "Please enter your password"
                }

                password.length < 6 -> {
                    Toast.makeText(
                        this,
                        "Password must be  6 characters",
                        Toast.LENGTH_SHORT
                    ).show()
                    registerPassword.error = "Password must be  6 characters"

                }

                selectedGenderId == -1 -> {
                    Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show()
                }

                else -> {
                    sharedPref.edit {
                        putString("username", username)
                        putString("email", email)
                        putString("password", password)
                        putBoolean("isLoggedIn", false)
                    }

                    Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }

        loginSwitch.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
