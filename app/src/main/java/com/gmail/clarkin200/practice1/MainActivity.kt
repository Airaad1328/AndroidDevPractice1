package com.gmail.clarkin200.practice1
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val languages = listOf("uk", "en", "zh")
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val languageLayout = findViewById<LinearLayout>(R.id.languageLayout)

        currentIndex = getCurrentLanguageIndex()

        languageLayout.setOnClickListener {
            currentIndex = (currentIndex + 1) % languages.size
            val nextLanguage = languages[currentIndex]
            setLocale(nextLanguage)
            recreate()
        }
    }

    private fun getCurrentLanguageIndex(): Int {
        val currentLanguage = Locale.getDefault().language
        val index = languages.indexOf(currentLanguage)
        return if (index == -1) 0 else index
    }

    private fun setLocale(languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val config = resources.configuration
        config.setLocale(locale)

        resources.updateConfiguration(config, resources.displayMetrics)
    }
}
