package com.installer.app

import android.app.DownloadManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val apkUrl = "https://your-site.com/game.apk"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val installBtn = findViewById<Button>(R.id.installBtn)
        val status = findViewById<TextView>(R.id.status)

        installBtn.setOnClickListener {
            status.text = "Скачивание APK..."
            downloadFile(apkUrl, "game.apk")
        }
    }

    private fun downloadFile(url: String, name: String) {
        val request = DownloadManager.Request(Uri.parse(url))
        request.setTitle("Загрузка игры")
        request.setDestinationInExternalPublicDir(
            Environment.DIRECTORY_DOWNLOADS,
            name
        )

        val manager = getSystemService(DOWNLOAD_SERVICE) as DownloadManager
        manager.enqueue(request)

        Toast.makeText(this, "Загрузка началась", Toast.LENGTH_LONG).show()
    }
}
