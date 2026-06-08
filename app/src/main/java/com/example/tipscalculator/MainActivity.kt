package com.example.tipscalculator

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.RadioButton
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var orderSumEdit: EditText
    private lateinit var dishCountEdit: EditText
    private lateinit var tipsSeekBar: SeekBar
    private lateinit var tipsText: TextView
    private lateinit var resultText: TextView

    private lateinit var radio3: RadioButton
    private lateinit var radio5: RadioButton
    private lateinit var radio7: RadioButton
    private lateinit var radio10: RadioButton

    private var tipsPercent = 0
    private var discountPercent = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        orderSumEdit = findViewById(R.id.orderSumEdit)
        dishCountEdit = findViewById(R.id.dishCountEdit)
        tipsSeekBar = findViewById(R.id.tipsSeekBar)
        tipsText = findViewById(R.id.tipsText)
        resultText = findViewById(R.id.resultText)

        radio3 = findViewById(R.id.radio3)
        radio5 = findViewById(R.id.radio5)
        radio7 = findViewById(R.id.radio7)
        radio10 = findViewById(R.id.radio10)

        orderSumEdit.addTextChangedListener(simpleWatcher)
        dishCountEdit.addTextChangedListener(simpleWatcher)

        tipsSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tipsPercent = progress
                tipsText.text = "Чаевые: $tipsPercent%"
                calculate()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private val simpleWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            updateDiscount()
            calculate()
        }

        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    }

    private fun updateDiscount() {
        val dishCount = dishCountEdit.text.toString().toIntOrNull() ?: 0

        discountPercent = when {
            dishCount in 1..2 -> 3
            dishCount in 3..5 -> 5
            dishCount in 6..10 -> 7
            dishCount > 10 -> 10
            else -> 0
        }

        when (discountPercent) {
            3 -> radio3.isChecked = true
            5 -> radio5.isChecked = true
            7 -> radio7.isChecked = true
            10 -> radio10.isChecked = true
            else -> {
                radio3.isChecked = false
                radio5.isChecked = false
                radio7.isChecked = false
                radio10.isChecked = false
            }
        }
    }

    private fun calculate() {
        val orderSum = orderSumEdit.text.toString().toDoubleOrNull() ?: 0.0

        val discount = orderSum * discountPercent / 100
        val sumAfterDiscount = orderSum - discount
        val tips = sumAfterDiscount * tipsPercent / 100
        val total = sumAfterDiscount + tips

        resultText.text = "Итого: %.2f ₽".format(total)
    }
}
