package com.example.gichimu_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.google.android.gms.common.api.Api
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //codes comes here
        //create variable for the views
        val productNameTxt : TextView=findViewById(R.id.product_name)
        val productDescText : TextView=findViewById(R.id.product_description)
        val productCostTxt: TextView=findViewById(R.id.product_cost)
        val productImgView: ImageView=findViewById(R.id.product_photo)

        //retrieve product information from intent
        val productName=intent.getStringExtra("product_name")
        val productDesc=intent.getStringExtra("product_description")
        val productImage=intent.getStringExtra("Product_image")
        val productCost=intent.getIntExtra("product_cost",0)

        //put the product information in the corresponding view
        productNameTxt.text=  productName
        productDescText.text= productDesc
        productCostTxt.text= "Ksh $productCost"

        // for the image we define image url
        val imgUrl="https://gichimu.alwaysdata.net/static/images/$productImage"

        //use glide to load images
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)
        //end of product image

        val phoneEditText: EditText=findViewById(R.id.phonTxt)
        val payBtn: Button=findViewById(R.id.payBtn)
        payBtn.setOnClickListener {
            val data = RequestParams()

            val phone=phoneEditText.text.toString()

            if (phone.length<10){
                Toast.makeText(applicationContext,"Enter a valid number", Toast.LENGTH_SHORT).show()
            }else{
                //add data
                data.put("phone",phone)
                data.put("amount",productCost)
                //define the end point url for mpesa payment
                val api="https://gichimu.alwaysdata.net/api/mpesa_payment"
                //get helper to send data to api
                val helper= ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }


    }
}