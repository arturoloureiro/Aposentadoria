package com.example.aposentadoria

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aposentadoria.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val items = listOf("Masculino", "Feminino")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,items)

        binding.spinner.adapter = adapter

        binding.buttonCalcular.setOnClickListener {
            val sexoSelecionado = binding.spinner.selectedItem as String
            var idade = binding.textIdade.text.toString().toLongOrNull()
            var resultado: Long
            if (idade != null) {
                if (idade >= 0) {
                    if (sexoSelecionado.trim()=="Masculino" ){
                        resultado = 65 - idade
                    } else {
                        resultado = 62 - idade
                    }
                    if (resultado > 0) {
                        if (resultado > 1) {
                            binding.textviewResultado.text =
                                "Faltam $resultado anos para você se aposentar."
                        } else {
                            binding.textviewResultado.text =
                                "Falta 1 ano para você se aposentar."
                        }
                    } else {
                        resultado = -resultado
                        if (resultado > 1) {
                            binding.textviewResultado.text =
                                "Você já pode se aposentar há $resultado anos."
                        } else {
                            binding.textviewResultado.text =
                                "Você já pode se aposentar há 1 ano."
                        }
                    }
            }
            }else{
                binding.textviewResultado.text = "Informe uma idade."
            }
        }
}}