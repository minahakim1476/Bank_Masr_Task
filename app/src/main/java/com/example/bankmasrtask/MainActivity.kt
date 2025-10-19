package com.example.bankmasrtask

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.bankmasrtask.ui.theme.BankMasrTaskTheme

class MainActivity : ComponentActivity() {

    private lateinit var prefs: SharedPreferences
    private var currentLang: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        currentLang = prefs.getString("language", "en") ?: "en"

        LocaleHelper.setLocale(this, currentLang)

        enableEdgeToEdge()
        setContent {
            BankMasrTaskTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BankMasrLoginPage(
                        modifier = Modifier.padding(innerPadding),
                        currentLanguage = currentLang,
                        onLanguageChange = { lang ->
                            saveLanguage(lang)
                            recreate()
                        }
                    )
                }
            }
        }
    }

    private fun saveLanguage(lang: String) {
        prefs.edit().putString("language", lang).apply()
        currentLang = lang
    }

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("settings", Context.MODE_PRIVATE)
        val language = prefs.getString("language", "en") ?: "en"
        super.attachBaseContext(LocaleHelper.setLocale(newBase, language))
    }
}