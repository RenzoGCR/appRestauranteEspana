package com.example.apprestaurantesespana

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import com.example.apprestaurantesespana.databinding.ActivityLoginBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Extensión global para DataStore
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "RESTAURANTES_PREFS")

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    companion object {
        val USER_KEY = stringPreferencesKey("user")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Verificar si ya hay una sesión activa al abrir la app
        lifecycleScope.launch(Dispatchers.IO) {
            verificarSesion()
        }

        binding.btnLogin.setOnClickListener {
            val user = binding.etUser.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            // Lógica de Admin Hardcodeado
            if (user == "admin" && pass == "1234") {
                iniciarSesion(user)
            } else {
                Toast.makeText(this, "Credenciales de administrador incorrectas", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnRegister.setOnClickListener {
            val user = binding.etUser.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            // Validación de reglas (3 caracteres usuario, 4 contraseña)
            if (user.length >= 3 && pass.length >= 4) {
                iniciarSesion(user)
            } else {
                Toast.makeText(this, "Usuario (min. 3) o Contraseña (min. 4) inválidos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun iniciarSesion(user: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            guardarSesion(user)
            withContext(Dispatchers.Main) {
                navigateToMain()
            }
        }
    }

    private suspend fun guardarSesion(user: String) {
        dataStore.edit { prefs ->
            prefs[USER_KEY] = user
            prefs[IS_LOGGED_IN] = true
        }
    }

    private suspend fun verificarSesion() {
        val prefs = dataStore.data.first()
        val isLoggedIn = prefs[IS_LOGGED_IN] ?: false

        if (isLoggedIn) {
            withContext(Dispatchers.Main) {
                navigateToMain()
            }
        }
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}