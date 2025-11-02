package com.example.prac_work_3

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import kotlin.math.pow

class MainActivity : ComponentActivity(), View.OnClickListener {

    lateinit var btnRes : Button
    lateinit var btnBack : Button
    lateinit var pc : EditText // Вхідні дані введені користувачем pc
    lateinit var sigma1 : EditText // sigma1
    lateinit var sigma2 : EditText // sigma2
    lateinit var vartist : EditText // vartist
    var delta1 : Double = 0.2 // Частки енергії без небалансів для σ1
    var delta2 : Double = 0.68 // та σ2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        pc = findViewById(R.id.pc)
        sigma1 = findViewById(R.id.sigma1)
        sigma2 = findViewById(R.id.sigma2)
        vartist = findViewById(R.id.vartist)
        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View?) {
        val pc = pc.text.toString().toDouble()
        val sigma1 = sigma1.text.toString().toDouble()
        val sigma2 = sigma2.text.toString().toDouble()
        val vartist = vartist.text.toString().toDouble()

        when(v?.id){
            R.id.btn_res -> {
                // Розрахунки для σ1
                val W1 = pc * 24 * delta1
                val P1 = W1 * vartist * 1000
                val W2 = pc * 24 * (1 - delta1)
                val S1 = W2 * vartist * 1000

                // Розрахунки для σ2
                val W3 = pc * 24 * delta2
                val P2 = W3 * vartist * 1000
                val W4 = pc * 24 * (1 - delta2)
                val S2 = W4 * vartist * 1000

                // Остаточний прибуток
                val profit = (P2 - S2) / 1000

                fun Double.round(decimals: Int): Double {
                    return "%.${decimals}f".format(this).toDouble()
                }

                val resultText = """
                    Прибуток: ${profit.round(3)} тис.
                """.trimIndent()
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("RESULT_TEXT", resultText)
                startActivity(intent)
            }
            R.id.btn_back -> {
                val intent = Intent(this, HomePage::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
