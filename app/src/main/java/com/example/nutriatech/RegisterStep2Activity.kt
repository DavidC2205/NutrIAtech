package com.example.nutriatech

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class RegisterStep2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_step2)

        val edtAge = findViewById<EditText>(R.id.edtAge)
        val edtHeight = findViewById<EditText>(R.id.edtHeight)
        val edtWeight = findViewById<EditText>(R.id.edtWeight)
        val spinnerGender = findViewById<Spinner>(R.id.spinnerGender)
        val spinnerLifestyle = findViewById<Spinner>(R.id.spinnerLifestyle)
        val spinnerDisease = findViewById<Spinner>(R.id.spinnerDisease)
        val edtAllergies = findViewById<EditText>(R.id.edtAllergies)
        val btnFinish = findViewById<Button>(R.id.btnFinish)

        btnFinish.setOnClickListener {
            if (
                edtAge.text.isEmpty() ||
                edtHeight.text.isEmpty() ||
                edtWeight.text.isEmpty()
            ) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Registro completado exitosamente 🎉", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
