package com.example.registerapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister: Button = findViewById(R.id.btnRegister)
        val txtRegisterToLogin: TextView = findViewById(R.id.txtRegisterToLogin)

        val editTxtEmail: TextInputEditText = findViewById(R.id.editTxtEmail)
        val editTxtPassword: TextInputEditText = findViewById(R.id.editTxtPassword)
        val editTxtConfirmPassword: TextInputEditText = findViewById(R.id.editTxtConPassword)
        val editTxtFullName: TextInputEditText = findViewById(R.id.editTxtFullName)

        /*
         App-in daxili yaddaşında "user_info" adlı SharedPreferences faylını açır.
         MODE_PRIVATE → yalnız bu tətbiq (app) oxuya və yaza bilər.
        */
        val sharedPreference = getSharedPreferences("user_info", MODE_PRIVATE)

        /*
         SharedPreferences-ə məlumat yaza bilməyimiz üçün Editor obyektini alırıq.
         edit() metodu vasitəsilə dəyişikliklər hazırlayırıq.
        */
        val shared = sharedPreference.edit()

        btnRegister.setOnClickListener {

            val email: String = editTxtEmail.text.toString()
            val password: String = editTxtPassword.text.toString()
            val cPassword: String = editTxtConfirmPassword.text.toString()
            val fullname: String = editTxtFullName.text.toString()


             //"email" açarı (key) ilə EditText-dən daxil etdiyimiz email məlumatını (value) saxlayırıq.
            shared.putString("email", email)
            // "password" açarı (key) ilə EditText-dən daxil etdiyimiz şifrəni (value) saxlayırıq.
            shared.putString("password", password)
            //"fullname" açarı (key) ilə istifadəçinin tam adını (value) saxlayırıq.
            shared.putString("fullname", fullname)

            /*
            apply()-> Bütün put əməliyyatları ilə hazırlanan dəyişiklikləri(melumatlari)
             bir dəfəlik SharedPreferences faylına yazır.
            */
            shared.apply()

            // Qeydiyyat bitdikdən sonra Login səhifəsinə keçid edirik, ve hazirdaki RegisterActivity ni yaddasdan(stack den) silirik
            val intent = Intent(this, LogInActivity::class.java)
            startActivity(intent)
            finish()
        }


        txtRegisterToLogin.setOnClickListener {
            finish()
        }


    }
}