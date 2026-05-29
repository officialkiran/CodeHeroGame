package com.example.codeherogame

import android.content.ContentValues
import android.graphics.*
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.OutputStream

class CertificateActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_certificate)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)
        val name = sharedPref.getString("playerName", "Code Hero")

        val userName = findViewById<TextView>(R.id.userName)
        val downloadBtn = findViewById<Button>(R.id.downloadBtn)

        userName.text = "👤 $name"

        downloadBtn.setOnClickListener {
            generatePDF(name ?: "Code Hero")
        }
    }

    private fun generatePDF(name: String) {

        val pdfDocument = PdfDocument()

        val paint = Paint().apply {
            color = Color.WHITE
            textAlign = Paint.Align.CENTER
        }

        val titlePaint = Paint().apply {
            textSize = 30f
            isFakeBoldText = true
            color = Color.YELLOW
            textAlign = Paint.Align.CENTER
        }

        val pageInfo = PdfDocument.PageInfo.Builder(600, 800, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas

        // ✅ Background FIRST
        canvas.drawColor(Color.parseColor("#111827"))

        // ✅ Logo
        val bitmap = BitmapFactory.decodeResource(resources, R.drawable.app_logo)
        val scaledLogo = Bitmap.createScaledBitmap(bitmap, 100, 100, false)
        canvas.drawBitmap(scaledLogo, 250f, 20f, null)

        // ✅ Title
        canvas.drawText("Certificate of Completion", 300f, 180f, titlePaint)

        // ✅ Subtitle
        paint.textSize = 20f
        canvas.drawText("This is to certify that", 300f, 250f, paint)

        // ✅ Name (centered)
        paint.textSize = 28f
        paint.isFakeBoldText = true
        canvas.drawText(name, 300f, 320f, paint)

        // ✅ Description
        paint.textSize = 18f
        paint.isFakeBoldText = false
        canvas.drawText("has successfully completed", 300f, 380f, paint)
        canvas.drawText("all coding challenges", 300f, 420f, paint)

        // ✅ Achievement
        paint.textSize = 22f
        paint.color = Color.GREEN
        canvas.drawText("🏆 Code Hero Master", 300f, 500f, paint)

        pdfDocument.finishPage(page)
        savePDF(pdfDocument)
        pdfDocument.close()
    }

    private fun savePDF(pdfDocument: PdfDocument) {
        val fileName = "CodeHero_Certificate.pdf"

        val resolver = contentResolver
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
        }

        val uri = resolver.insert(MediaStore.Files.getContentUri("external"), contentValues)

        try {
            val outputStream: OutputStream? = uri?.let { resolver.openOutputStream(it) }
            pdfDocument.writeTo(outputStream)
            outputStream?.close()

            Toast.makeText(this, "✅ PDF saved in Downloads", Toast.LENGTH_LONG).show()

        } catch (e: Exception) {
            Toast.makeText(this, "❌ Error saving PDF", Toast.LENGTH_SHORT).show()
        }
    }
}