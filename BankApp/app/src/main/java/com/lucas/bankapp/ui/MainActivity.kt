package com.lucas.bankapp.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.lucas.bankapp.R
import com.lucas.bankapp.data.network.RetrofitInstance
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtWelcome = findViewById<TextView>(R.id.txtWelcome)
        val txtBalance = findViewById<TextView>(R.id.txtBalance)

        val userId = intent.getIntExtra("USER_ID", -1)
        val userName = intent.getStringExtra("USER_NAME")

        txtWelcome.text = "Bem-vindo, ${userName ?: "Usuário"}"

        if (userId == -1) {
            txtBalance.text = "Usuário inválido"
            return
        }

        buscarSaldo(userId, txtBalance)
    }

    private fun buscarSaldo(userId: Int, txtBalance: TextView) {
        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getAccount(userId)
                if (response.isSuccessful && response.body() != null) {
                    txtBalance.text = "Saldo: R$ ${response.body()!!.balance}"
                } else {
                    txtBalance.text = "Erro ao buscar saldo"
                }
            } catch (e: Exception) {
                txtBalance.text = "Erro de conexão"
            }
        }
    }
}
