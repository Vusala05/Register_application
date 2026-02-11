package com.example.registerapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class LogInActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_in)

        val loginBtn: Button = findViewById(R.id.btnLogin)
        val editTxtEmail: TextInputEditText = findViewById(R.id.editTxtEmail)
        val editTxtPassword: TextInputEditText = findViewById(R.id.editTxtPassword)
        val txtLoginToRegister: TextView = findViewById(R.id.txtLoginToRegister)

        /*App-in daxili yaddaşında saxlanılan "user_info" adlı SharedPreferences faylını açırıq
        Register zamanı saxlanılan məlumatlar buradan oxunacaq*/
        val sharedPreference = getSharedPreferences("user_info", MODE_PRIVATE)

        loginBtn.setOnClickListener {

            // SharedPreferences-dən saxlanılmış email məlumatını oxuyuruq
            // Əgər tapılmasa, default olaraq boş String ("") qaytarır
            val savedEmail = sharedPreference.getString("email", "")
            // SharedPreferences-dən saxlanılmış şifrəni oxuyuruq
            val savedPassword = sharedPreference.getString("password", "")
            // Login ekranında istifadəçinin daxil etdiyi email
            val email: String = editTxtEmail.text.toString()
            // Login ekranında istifadəçinin daxil etdiyi şifrə
            val password: String = editTxtPassword.text.toString()

            when {
                email.isEmpty() || password.isEmpty()-> showMessage("Melumatlar tam doldurulmalidir")

                // Daxil edilən email və şifrə saxlanılan məlumatlarla üst-üstə düşürsə
                email == savedEmail && password == savedPassword -> {
                    // Login uğurludur → MainActivity-yə keçid edirik
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish() // LoginActivity-ni back stack-dən çıxarırıq(yeni yaddasdan silirik kimi basa duse bilersiniz)
                }

                // Əks halda login xətası göstəririk
                else -> showMessage("Xəta: İstifadəçi adı və ya şifrə yanlışdır", Toast.LENGTH_SHORT)
            }
        }


        txtLoginToRegister.setOnClickListener {

            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

    }

    fun showMessage(message: String, duration: Int = Toast.LENGTH_LONG) {
        Toast.makeText(this, message, duration).show()
    }

    }