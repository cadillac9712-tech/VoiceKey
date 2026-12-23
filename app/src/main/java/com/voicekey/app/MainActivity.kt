package com.voicekey.keyboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }
        val title = TextView(this).apply {
            text = "语音键盘 · 测试版 0.1.0"
            textSize = 24f
        }
        val info = TextView(this).apply {
            text = "\n第一阶段：验证输入法和系统语音合成。\n\n注意：本版本不会向微信发送原生语音消息。"
            textSize = 16f
        }
        val enable = Button(this).apply {
            text = "1. 打开系统输入法设置"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        }
        val choose = Button(this).apply {
            text = "2. 选择语音键盘"
            setOnClickListener {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showInputMethodPicker()
            }
        }
        val test = Button(this).apply {
            text = "3. 测试键盘与语音试听"
            setOnClickListener { startActivity(Intent(this@MainActivity, KeyboardTestActivity::class.java)) }
        }
        layout.addView(title); layout.addView(info); layout.addView(enable); layout.addView(choose); layout.addView(test)
        setContentView(layout)
    }
}
