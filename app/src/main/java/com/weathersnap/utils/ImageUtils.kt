package com.weathersnap.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageUtils {
    fun compressAndSaveImage(context: Context, uri: Uri): Pair<String, Pair<Long, Long>>? {
        try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val originalFile = File(context.cacheDir, "original_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(originalFile)
            inputStream?.copyTo(outputStream)
            inputStream?.close()
            outputStream.close()

            val originalSize = originalFile.length()

            val bitmap = BitmapFactory.decodeFile(originalFile.absolutePath)
            val compressedFile = File(context.filesDir, "report_${System.currentTimeMillis()}.jpg")
            val compressedOutputStream = FileOutputStream(compressedFile)
            
            // Compress using Bitmap.compress() as requested
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, compressedOutputStream)
            compressedOutputStream.close()

            val compressedSize = compressedFile.length()
            
            return Pair(compressedFile.absolutePath, Pair(originalSize, compressedSize))
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun getFileSize(path: String): Long {
        val file = File(path)
        return if (file.exists()) file.length() else 0L
    }
}
