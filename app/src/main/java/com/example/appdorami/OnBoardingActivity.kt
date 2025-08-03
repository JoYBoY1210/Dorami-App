package com.example.appdorami
import android.os.Bundle
import android.text.Html
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OnBoardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedPref=getSharedPreferences("doramiPrefs", MODE_PRIVATE)
        val isFirstRun = sharedPref.getBoolean("isFirstRun", true)
        if (!isFirstRun) {
            val intent = android.content.Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            return
        }
        enableEdgeToEdge()
        setContentView(R.layout.activity_on_boarding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val welcomeTextView:TextView=findViewById(R.id.welcomeTextView)
        val startButton:Button=findViewById(R.id.LetsGoButton)
        welcomeTextView.text=Html.fromHtml(getString(R.string.welcome),Html.FROM_HTML_MODE_LEGACY)
        startButton.setOnClickListener {
            sharedPref.edit().putBoolean("isFirstRun", false).apply()
            val intent= android.content.Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}