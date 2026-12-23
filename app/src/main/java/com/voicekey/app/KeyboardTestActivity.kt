package com.voicekey.keyboard

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import java.util.Locale

class KeyboardTestActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private lateinit var input: EditText
    private var ready = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        input = EditText(this).apply {
            hint = "输入一句话，例如：你好，今天有空吗？"
            minLines = 3
            textSize = 18f
        }
        val play = Button(this).apply {
            text = "试听合成语音"
            setOnClickListener {
                val text = input.text.toString().trim()
                if (ready && text.isNotEmpty()) {
                    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "voicekey-preview")
                }
            }
        }
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 36)
            addView(input); addView(play)
        }
        setContentView(layout)
    }

    override fun onInit(status: Int) {
        ready = status == TextToSpeech.SUCCESS
        if (ready) tts?.language = Locale.SIMPLIFIED_CHINESE
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
