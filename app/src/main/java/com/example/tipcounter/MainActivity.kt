package com.example.tipcounter

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tipcounter.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // إظهار خانة الدولار لما يختار راديو
        binding.RadGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId != -1) {
                binding.dollar.visibility = View.VISIBLE
                binding.dollarsign.visibility = View.VISIBLE
            }
        }

        binding.submit.setOnClickListener {
            val name = binding.name.text.toString().trim()

            if (name.isEmpty()) {
                binding.name.error = "Please enter your name"
                return@setOnClickListener
            }

            val dollarInput = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.dollar)
            val input = dollarInput.text?.toString() ?: ""
            val dollar = input.toIntOrNull() ?: 0
            var total = dollar

            if (binding.transfer.isChecked) {
                total *= 40
            }

            binding.result?.text = "$total EGP"

            if (binding.RadGroup.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Please select a rating, $name", Toast.LENGTH_SHORT).show()
            } else if (binding.five.isChecked || binding.four.isChecked || binding.three.isChecked) {
                Toast.makeText(this, "Thanks for your feedback, $name!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Your feedback helps us improve, $name!", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
