package com.example.ej1_tema4_pmdm

import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import java.io.File

class CameraViewModel : ViewModel() {
    var capturedUri: Uri? = null

    fun createPhotoUri(context: Context): Uri {
        val dir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val file = File(dir, "photo_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        capturedUri = uri
        return uri
    }
}