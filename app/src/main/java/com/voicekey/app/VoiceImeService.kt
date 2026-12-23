package com.voicekey.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import android.speech.tts.TextToSpeech
import java.util.Locale

class VoiceImeService : InputMethodService(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    override fun onCreate() {
        super.onCreate()
        tts = TextToSpeech(this, this)
    }

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
        }
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val keys = listOf("你", "好", "我", "是", "的", "吗", "。", "？", "！", "⌫")
        keys.forEach { key ->
            row.addView(Button(this).apply {
                text = key
                isAllCaps = false
                setOnClickListener {
                    val ic: InputConnection? = currentInputConnection
                    if (key == "⌫") ic?.deleteSurroundingText(1, 0)
                    else ic?.commitText(key, 1)
                }
            }, LinearLayout.LayoutParams(0, 120, 1f))
        }
        val preview = Button(this).apply {
            text = "语音试听（不会发送）"
            setOnClickListener {
                val text = currentInputConnection?.getTextBeforeCursor(500, 0)?.toString().orEmpty()
                if (text.isBlank()) {
                    Toast.makeText(this@VoiceImeService, "请先输入文字", Toast.LENGTH_SHORT).show()
                } else if (ttsReady) {
                    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ime-preview")
                } else {
                    Toast.makeText(this@VoiceImeService, "语音引擎尚未准备好", Toast.LENGTH_SHORT).show()
                }
            }
        }
        root.addView(row)
        root.addView(preview)
        return root
    }

    override fun onInit(status: Int) {
        ttsReady = status == TextToSpeech.SUCCESS
        if (ttsReady) tts?.language = Locale.SIMPLIFIED_CHINESE
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
