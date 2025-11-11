package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.content.edit

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val loginEmail = findViewById<EditText>(R.id.login_email)
        val loginPassword = findViewById<EditText>(R.id.login_password)
        val loginButton = findViewById<Button>(R.id.login_button)
        val registerSwitch = findViewById<Button>(R.id.register_switch)

        loginButton.setOnClickListener {
            val email = loginEmail.text.toString().trim()
            val password = loginPassword.text.toString().trim()
            var isValid = true

            if (email.isEmpty()) {
                loginEmail.error = "Please enter your Email"
                isValid = false
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                loginEmail.error = "Enter a valid email address"
                isValid = false
            }
            if (password.isEmpty()) {
                loginPassword.error = "Please enter your password"
                isValid = false
            } else if (password.length < 6) {
                loginPassword.error = "Password must be 6 characters"
                isValid = false
            }

            if (isValid) {
                val sharedPref = getSharedPreferences("user_data", MODE_PRIVATE)
                val savedEmail = sharedPref.getString("email", "")
                val savedPassword = sharedPref.getString("password", "")
                if (email == savedEmail && password == savedPassword) {
                    Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

                    sharedPref.edit {
                        putBoolean("isLoggedIn", true)
                    }
                    val intent = Intent(this, HomeActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
                }
            }
        }
        registerSwitch.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}