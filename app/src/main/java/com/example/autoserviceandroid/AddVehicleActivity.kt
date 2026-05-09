package com.example.autoserviceandroid

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class AddVehicleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_vehicle)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val etBrand = findViewById<android.widget.EditText>(R.id.etBrand)
        val etModel = findViewById<android.widget.EditText>(R.id.etModel)
        val etPlate = findViewById<android.widget.EditText>(R.id.etPlate)
        val etYear = findViewById<android.widget.EditText>(R.id.etYear)
        val btnSave = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnSave)

        btnSave.setOnClickListener {
            var isValid = true

            if (etBrand.text.toString().trim().isEmpty()) {
                etBrand.error = "Merk kendaraan harus diisi"
                isValid = false
            }
            if (etModel.text.toString().trim().isEmpty()) {
                etModel.error = "Model kendaraan harus diisi"
                isValid = false
            }
            if (etPlate.text.toString().trim().isEmpty()) {
                etPlate.error = "Nomor plat harus diisi"
                isValid = false
            }
            if (etYear.text.toString().trim().isEmpty()) {
                etYear.error = "Tahun kendaraan harus diisi"
                isValid = false
            }

            if (isValid) {
                // Mock saving to database
                android.widget.Toast.makeText(this, "Kendaraan berhasil disimpan!", android.widget.Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}


