package com.example.gichimu_sokogardenapp

import android.content.Intent
import android.media.tv.AdRequest
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        MobileAds.initialize(applicationContext)

        //variable
        val adRequest= com.google.android.gms.ads.AdRequest.Builder().build()
        val adView : AdView =findViewById(R.id.adview)
        adView.loadAd(adRequest)

        val signupBtn : Button=findViewById(R.id.signup)
        signupBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        val signinBtn : Button=findViewById(R.id.signin)
        signinBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

        //about btn

        val aboutBtn : Button=findViewById(R.id.about_us)
        aboutBtn.setOnClickListener {
            startActivity(Intent(applicationContext, AboutUsActivity::class.java))
        }

        val contactBtn : Button=findViewById(R.id.contact_us)
        contactBtn.setOnClickListener {
            startActivity(Intent(applicationContext, ContactUsActivity::class.java))
        }
        val logoutBtn : Button=findViewById(R.id.logout)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()

        }
        //end of logoutBtn
        val prefs=getSharedPreferences("user_session",MODE_PRIVATE)
        val username=prefs.getString("username","")
        val usernameTxt: TextView=findViewById(R.id.username_txt)

        if (username==""){
            logoutBtn.visibility= View.GONE
            usernameTxt.visibility=View.GONE
        }else{
            signinBtn.visibility=View.GONE
            signupBtn.visibility= View.GONE
            logoutBtn.visibility=View.VISIBLE
            usernameTxt.visibility= View.VISIBLE
            usernameTxt.text="Welcome $username"
        }

        //find views for progress bar  and recycler view

        val progressBar : ProgressBar=findViewById(R.id.progress_bar)
        val recyclerView: RecyclerView=findViewById(R.id.recycler_view)

        //api end point for get products
        val api="https://gichimu.alwaysdata.net/api/get_products"

        //get api helper to fetch products
        val helper= ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)
    }
}