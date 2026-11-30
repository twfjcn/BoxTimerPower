package com.box.timerpower

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TimePicker
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    private lateinit var timePicker: TimePicker
    private lateinit var btnSetShutdown: Button
    private lateinit var btnSetWake: Button
    private lateinit var alarmManager: AlarmManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        timePicker = findViewById(R.id.timePicker)
        btnSetShutdown = findViewById(R.id.btnSetShutdown)
        btnSetWake = findViewById(R.id.btnSetWake)
        alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        btnSetShutdown.setOnClickListener { setShutdownTimer() }
        btnSetWake.setOnClickListener { setRtcWakeTimer() }
    }

    private fun setShutdownTimer() {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, timePicker.hour)
        cal.set(Calendar.MINUTE, timePicker.minute)
        cal.set(Calendar.SECOND,0)
        val intent = Intent(this, TimerReceiver::class.java)
        intent.action = "TIMER_SHUTDOWN"
        val pi = PendingIntent.getBroadcast(this,1001,intent,PendingIntent.FLAG_UPDATE_CURRENT)
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, cal.timeInMillis, pi)
    }

    private fun setRtcWakeTimer() {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, timePicker.hour)
        cal.set(Calendar.MINUTE, timePicker.minute)
        cal.set(Calendar.SECOND,0)
        val intent = Intent(this, TimerReceiver::class.java)
        intent.action = "TIMER_WAKE"
        val pi = PendingIntent.getBroadcast(this,1002,intent,PendingIntent.FLAG_UPDATE_CURRENT)
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, cal.timeInMillis, pi)
    }
}
