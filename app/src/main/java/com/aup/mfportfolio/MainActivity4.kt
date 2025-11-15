package com.aup.mfportfolio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)

        // Insets setup (default Android Studio code)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val phone = findViewById<TextView>(R.id.phoneText)
        phone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+923170422268"))
            startActivity(intent)
        }

        val email = findViewById<TextView>(R.id.emailText)
        email.setOnClickListener {
            val intent= Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:mfawad317tt@gmail.com"))
            startActivity(intent)
        }

        val linkedin = findViewById<TextView>(R.id.linkedinText)
        linkedin.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,Uri.parse("https://www.linkedin.com/in/muhammad-fawad-2612b0345?utm_source=shareutm_campaign=share_viautm_content=profileutm_medium=android_app"))
            startActivity(intent)
        }
        val fiverr = findViewById<TextView>(R.id.fiverrText)
        fiverr.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fiverr.com/s/m59ow19"))
            startActivity(intent)
        }


    }
}
