package com.example.drinkyy

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ReminderActivity : AppCompatActivity() {

    lateinit var player: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reminder)

        val gif = findViewById<ImageView>(R.id.penguinGif)
        gif.setImageResource(R.drawable.penguin)

        player = MediaPlayer.create(this, R.raw.drink_water)
        player.start()

        findViewById<Button>(R.id.btnDone).setOnClickListener {
            Scheduler.scheduleNext(this, 90)
            finish()
        }

        findViewById<Button>(R.id.btnSnooze).setOnClickListener {
            Scheduler.scheduleNext(this, 30)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }
}
