package com.example.tcc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etResponsavel = findViewById<EditText>(R.id.etResponsavel)
        val etDependente = findViewById<EditText>(R.id.etDependente)
        val etTelefone = findViewById<EditText>(R.id.etTelefone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNascimento = findViewById<EditText>(R.id.etNascimento)
        val etSenha = findViewById<EditText>(R.id.etSenha)
        val etConfirmarSenha = findViewById<EditText>(R.id.etConfirmarSenha)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        btnRegister.setOnClickListener {

            val responsavel = etResponsavel.text.toString().trim()
            val dependente = etDependente.text.toString().trim()
            val telefone = etTelefone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val nascimento = etNascimento.text.toString().trim()
            val senha = etSenha.text.toString().trim()
            val confirmarSenha = etConfirmarSenha.text.toString().trim()

            // VALIDAÇÃO
            if (responsavel.isEmpty() || dependente.isEmpty() || telefone.isEmpty()
                || email.isEmpty() || nascimento.isEmpty() || senha.isEmpty() || confirmarSenha.isEmpty()) {

                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (senha.length < 6) {
                Toast.makeText(this, "A senha deve ter pelo menos 6 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            if (senha != confirmarSenha) {
                Toast.makeText(this, "As senhas não coincidem", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_LONG).show()
            finish()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}
