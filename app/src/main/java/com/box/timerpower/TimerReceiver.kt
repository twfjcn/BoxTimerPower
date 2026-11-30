package com.box.timerpower

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class TimerReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val action = intent?.action
        when(action) {
            "TIMER_SHUTDOWN" -> {
                Log.d("TimerPower", "执行定时关机")
                RootShell.runSuCommand("reboot -p")
            }
            "TIMER_WAKE" -> {
                // RTC唤醒由alarm内核驱动，这里仅日志
                Log.d("TimerPower", "RTC唤醒触发")
            }
        }
    }
}
