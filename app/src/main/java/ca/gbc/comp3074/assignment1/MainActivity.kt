package ca.gbc.comp3074.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Input fields
        val hoursWorkedInput = findViewById<EditText>(R.id.editHours)
        val hourlyRateInput = findViewById<EditText>(R.id.editRate)
        val taxRateInput = findViewById<EditText>(R.id.editTax)

        // Buttons
        val calculateBtn = findViewById<Button>(R.id.btnCalculate)
        val aboutBtn = findViewById<Button>(R.id.btnAbout)

        // Output fields
        val payText = findViewById<TextView>(R.id.txtPay)
        val overtimeText = findViewById<TextView>(R.id.txtOvertime)
        val totalText = findViewById<TextView>(R.id.txtTotal)
        val taxText = findViewById<TextView>(R.id.txtTax)

        calculateBtn.setOnClickListener {
            val hours = hoursWorkedInput.text.toString().toDoubleOrNull()
            val rate = hourlyRateInput.text.toString().toDoubleOrNull()
            val taxRate = taxRateInput.text.toString().toDoubleOrNull()

            if (hours == null || rate == null || taxRate == null) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val pay: Double
            val overtimePay: Double
            if (hours <= 40) {
                pay = hours * rate
                overtimePay = 0.0
            } else {
                pay = 40 * rate
                overtimePay = (hours - 40) * rate * 1.5
            }

            val totalPay = pay + overtimePay
            val tax = pay * taxRate

            payText.text = "Pay: $%.2f".format(pay)
            overtimeText.text = "Overtime Pay: $%.2f".format(overtimePay)
            totalText.text = "Total Pay: $%.2f".format(totalPay)
            taxText.text = "Tax: $%.2f".format(tax)
        }

        aboutBtn.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }
    }
}