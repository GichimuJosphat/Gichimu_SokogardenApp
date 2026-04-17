package com.example.gichimu_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //Variables for all the views

        val usernameEditText: EditText=findViewById(R.id.username)
        val emailEditText: EditText=findViewById(R.id.email)
        val passwordEditText: EditText=findViewById(R.id.password)
        val phoneEditText: EditText=findViewById(R.id.phone)
        val signinEditText: TextView=findViewById(R.id.signin)
        val signupEditText: Button=findViewById(R.id.signup_btn)


        //intent to go to activity
        signinEditText.setOnClickListener {
            val intent= Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //end of intent to signinActivity
        signupEditText.setOnClickListener {
            val userData= RequestParams()
            //handle signup
            val username=usernameEditText.text.toString()
            val email=emailEditText.text.toString()
            val phone=phoneEditText.text.toString()
            val password=passwordEditText.text.toString()

            if (username!="" && phone!="" && password!=""){
                //retrieve data from views
                userData.put("username",username)
                userData.put("email",email)
                userData.put("phone",phone)
                userData.put("password",password)
                //api signup endpoint
                val api="https://gichimu.alwaysdata.net/api/signup"
                //get the api helper to send data
                val helper= ApiHelper(applicationContext)
                helper.post(api,userData)
            }else {
                Toast.makeText(applicationContext,"Please fill out the form completely", Toast.LENGTH_SHORT).show()
            }
        }

    }
}