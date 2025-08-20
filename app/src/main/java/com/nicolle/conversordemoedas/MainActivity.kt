package com.nicolle.conversordemoedas
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // taxa fixa: 1 USD = 5.48 BRL
    private val exchangeRateUSD = 5.48

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputValue = findViewById<EditText>(R.id.inputValue)
        val spinnerFrom = findViewById<Spinner>(R.id.spinnerFrom)
        val spinnerTo = findViewById<Spinner>(R.id.spinnerTo)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val textResult = findViewById<TextView>(R.id.textResult)

        // opções de moedas
        val currencies = arrayOf("BRL", "USD")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        btnConvert.setOnClickListener {
            val valueText = inputValue.text.toString()

            if (valueText.isNotEmpty()) {
                val value = valueText.toDouble()
                val fromCurrency = spinnerFrom.selectedItem.toString()
                val toCurrency = spinnerTo.selectedItem.toString()

                var result = 0.0

                // lógica de conversão fixa
                if (fromCurrency == "BRL" && toCurrency == "USD") {
                    result = value / exchangeRateUSD
                } else if (fromCurrency == "USD" && toCurrency == "BRL") {
                    result = value * exchangeRateUSD
                } else {
                    result = value // mesma moeda
                }

                textResult.text = "Resultado: %.2f $toCurrency".format(result)

            } else {
                Toast.makeText(this, "Digite um valor!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}