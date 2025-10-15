package com.ejemplo.compose

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ejemplo.compose.R // ESTA ES LA LÍNEA CRUCIAL QUE FALTABA

class MainActivity : AppCompatActivity() {

    private var counter = 0
    private lateinit var counterValue: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        counterValue = findViewById(R.id.counter_value)
        val plusButton: Button = findViewById(R.id.plus)
        val minusButton: Button = findViewById(R.id.minus)

        counterValue.text = counter.toString()

        plusButton.setOnClickListener {
            counter++
            counterValue.text = counter.toString()
        }

        minusButton.setOnClickListener {
            if (counter > 0) {
                counter--
                counterValue.text = counter.toString()
            }
        }
    }
}