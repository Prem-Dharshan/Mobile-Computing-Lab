package com.example.progress_bar

import android.os.AsyncTask
import android.os.Bundle
import android.os.SystemClock
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        class DelayTask : AsyncTask<Void?, Int?, String>() {
            var count: Int = 0

            override fun onPreExecute() {
                pb.setVisibility(ProgressBar.VISIBLE)
            }

            override fun doInBackground(vararg params: Void): String {
                while (count < 5) {
                    SystemClock.sleep(1000)
                    count++
                    publishProgress(count * 20)
                }
                return "Complete"
            }

            override fun onProgressUpdate(vararg values: Int) {
                pb.setProgress(values[0])
            }
        }
    }
}