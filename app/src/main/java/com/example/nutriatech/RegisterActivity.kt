package com.example.nutriatech

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmailReg)
        val edtPassword = findViewById<EditText>(R.id.edtPasswordReg)
        val btnRegister = findViewById<Button>(R.id.btnRegisterConfirm)

        btnRegister.setOnClickListener {
            val name = edtName.text.toString()
            val email = edtEmail.text.toString()
            val pass = edtPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
                Toast.makeText(this, "Registro exitoso 🎉", Toast.LENGTH_SHORT).show()
                finish() // Vuelve a la pantalla anterior
            } else {
                Toast.makeText(this, "Por favor completa todos los campos ⚠️", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
