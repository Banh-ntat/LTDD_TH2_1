package com.example.thuc_hanh1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        val tvError = findViewById<TextView>(R.id.tvError)
        val container = findViewById<LinearLayout>(R.id.container)

        btnCreate.setOnClickListener {
            val input = edtNumber.text.toString().trim()
            container.removeAllViews()
            tvError.text = ""

            // Kiểm tra hợp lệ
            val number = input.toIntOrNull()
            if (number == null || number !in 1..4) {
                tvError.text = "Dữ liệu bạn nhập không hợp lệ"
                return@setOnClickListener
            }

            // Tạo các button
            for (i in 1..number) {
                val btn = Button(this)
                btn.text = i.toString()
                btn.background = resources.getDrawable(R.drawable.red_button)
                btn.setTextColor(resources.getColor(android.R.color.white))
                btn.setTextColor(resources.getColor(android.R.color.white))
                btn.setPadding(20, 10, 20, 10)

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(20, 10, 20, 10)
                btn.layoutParams = params

                container.addView(btn)
            }
        }
    }
}
