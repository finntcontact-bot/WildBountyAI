package com.example.sample

import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var resultText: TextView

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                try {
                    val stream = contentResolver.openInputStream(uri)
                    val bitmap = stream?.use {
                        BitmapFactory.decodeStream(it)
                    }

                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap)

                        val pixel = bitmap.getPixel(
                            bitmap.width / 2,
                            bitmap.height / 2
                        )

                        val r = Color.red(pixel)
                        val g = Color.green(pixel)
                        val b = Color.blue(pixel)

                        resultText.text =
                            "Màu tại tâm ảnh\nRGB: $r, $g, $b\nHEX: #%02X%02X%02X".format(r, g, b)
                    }
                } catch (e: Exception) {
                    resultText.text = "Không thể đọc ảnh."
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "ANDROID COLOR ANALYZER"
            textSize = 22f
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "CHỌN ẢNH TỪ ĐIỆN THOẠI"
            setOnClickListener {
                imagePicker.launch("image/*")
            }
        }

        imageView = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            minimumHeight = 400
        }

        resultText = TextView(this).apply {
            text = "Chưa có ảnh được chọn"
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        }

        layout.addView(title)
        layout.addView(button)
        layout.addView(imageView)
        layout.addView(resultText)

        setContentView(layout)
    }
}
