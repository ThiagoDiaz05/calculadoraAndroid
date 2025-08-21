package com.example.appcalculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val valor1 = findViewById<EditText>(R.id.num1)
        val valor2 = findViewById<EditText>(R.id.num2)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val button = findViewById<Button>(R.id.button)
        val textView = findViewById<TextView>(R.id.textView)


        button.setOnClickListener {
            val valor1 = valor1.text.toString().toDoubleOrNull()
            val valor2 = valor2.text.toString().toDoubleOrNull()

            if (valor1 == null || valor2 == null) {
                textView.text = "Digite valores válidos"
                return@setOnClickListener
            }

            // Descobrindo qual operação foi selecionada
            val operacaoSelecionada = radioGroup.checkedRadioButtonId

            val resultado = when (operacaoSelecionada) {
                R.id.radioButton2 -> valor1 + valor2 // Soma
                R.id.rb_subtracao -> valor1 - valor2 // Subtração
                R.id.radioButton4 -> valor1 * valor2 // Multiplicação
                R.id.rb_divisao -> {
                    if (valor2 != 0.0) valor1 / valor2 else {
                        textView.text = "Erro: divisão por zero"
                        return@setOnClickListener
                    }
                }
                else -> {
                    textView.text = "Selecione uma operação"
                    return@setOnClickListener
                }
            }

            // Mostrando o resultado
            textView.text = "Resultado: $resultado"
        }
    }
}