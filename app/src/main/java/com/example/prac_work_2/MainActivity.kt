package com.example.prac_work_2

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
    lateinit var masaVug : EditText // Вхідні дані введені користувачем et_masaVug
    lateinit var masaMaz : EditText // et_masaMaz
    lateinit var masaGas : EditText // et_masaGas
    var lowHeatVug : Double = 20.47 // Нижча теплота згоряння вугілля, МДж/кг
    var lowHeatMaz : Double = 39.48 // Нижча теплота згоряння мазуту, МДж/кг
    var lowHeatGas : Double = 33.08 // Нижча теплота згоряння газу, МДж/м3
    var masaContVug : Double = 25.2 // Масовий вміст золи в паливі на робочу масу, %
    var masaContMaz : Double = 0.15 // Масовий вміст золи в мазуті на робочу масу, %
    var masaContSubstancesVug : Double = 1.5 // Масовий вміст горючих речовин у викидах твердих частинок, %
    var masaContSubstancesMaz: Double = 0.0
    var efficiencyCleaning: Double = 0.985 // Ефективність очищення димових газів від твердих частинок
    var fractionVug: Double = 0.8 // Частка золи, яка виходить з котла у вигляді легкої золи
    var fractionMaz: Double = 1.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        masaVug = findViewById(R.id.et_masaVug)
        masaMaz = findViewById(R.id.et_masaMaz)
        masaGas = findViewById(R.id.et_masaGas)
        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View?) {
        val masaVug = masaVug.text.toString().toDouble()
        val masaMaz = masaMaz.text.toString().toDouble()
        val masaGas = masaGas.text.toString().toDouble()

        when(v?.id){
            R.id.btn_res -> {
                // Показник емісії твердих частинок при спалюванні вігулля
                val emvug = (10.0.pow(6.0) / lowHeatVug) * fractionVug * (masaContVug / (100 - masaContSubstancesVug)) * (1 - efficiencyCleaning)
                // Валовий викид при спалюванні вугілля
                val vukvug = 10.0.pow(-6.0) * emvug * lowHeatVug * masaVug

                // Показник емісії твердих частинок при спалюванні мазуту
                val emmaz = (10.0.pow(6.0) / lowHeatMaz) * fractionMaz * (masaContMaz / (100 - masaContSubstancesMaz)) * (1 - efficiencyCleaning)
                // Валовий викид при спалюванні мазуту
                val vukmaz = 10.0.pow(-6.0) * emmaz * lowHeatMaz * masaMaz

                // Показник емісії твердих частинок при спалюванні природного газу
                val emgaz = 0.0
                // Валовий викид при спалюванні природного газу
                val vukgaz = 10.0.pow(-6.0) * emgaz * lowHeatGas * masaGas

                fun Double.round(decimals: Int): Double {
                    return "%.${decimals}f".format(this).toDouble()
                }

                val resultText = """
                    Показник емісії твердих частинок при спалюванні вігулля становитиме: ${emvug.round(3)} г/ГДж;
                    Валовий викид при спалюванні вугілля становитиме: ${vukvug.round(3)} т;
                
                    Показник емісії твердих частинок при спалюванні мазуту становитиме: ${emmaz.round(3)} г/ГДж;
                    Валовий викид при спалюванні мазуту становитиме: ${vukmaz.round(3)} т;
                
                    Показник емісії твердих частинок при спалюванні природного газу становитиме: ${emgaz.round(3)} г/ГДж;
                    Валовий викид при спалюванні природного газу становитиме: ${vukgaz.round(3)} т;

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
