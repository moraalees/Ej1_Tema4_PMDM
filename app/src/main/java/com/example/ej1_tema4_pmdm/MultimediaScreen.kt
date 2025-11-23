@file:OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)

package com.example.ej1_tema4_pmdm

import android.Manifest
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import androidx.media3.ui.PlayerView
import com.google.accompanist.permissions.isGranted
import java.io.File

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun MultimediaScreen() {
    val context = LocalContext.current

    val soundVM: SoundPoolViewModel = viewModel()
    val audioVM: AudioPlayerViewModel = viewModel()
    val videoVM: VideoPlayerViewModel = viewModel()
    val cameraVM: CameraViewModel = viewModel()

    val permisosCamara = rememberPermissionState(Manifest.permission.CAMERA)
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { exito ->
        if (exito) {
            Toast.makeText(context, "Foto tomada con éxito", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "No se tomó la foto", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(Unit) {
        audioVM.load("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3")
        videoVM.load("https://www.w3schools.com/html/mov_bbb.mp4")
    }

    fun tomarFoto(context: Context): Uri {
        val dir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val file = File(dir, "photo_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        cameraVM.capturedUri = uri
        return uri
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Multimedia App") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Button(onClick = { soundVM.playSound() }) {
                Text("Sonido corto")
            }
            Text("Audio remoto")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { audioVM.play() }) { Text("Play") }
                Button(onClick = { audioVM.pause() }) { Text("Parar") }
            }
            Text("Video remoto")
            AndroidView(
                factory = {
                    PlayerView(it).apply {
                        player = videoVM.player
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            400
                        )
                    }
                }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { videoVM.play() }) { Text("Play") }
                Button(onClick = { videoVM.pause() }) { Text("Parar") }
            }
            Text("Tomar foto")
            Button(onClick = {
                if (permisosCamara.status.isGranted) {
                    val uri = tomarFoto(context)
                    launcher.launch(uri)
                } else {
                    permisosCamara.launchPermissionRequest()
                }
            }) {
                Text("Abrir cámara")
            }

            cameraVM.capturedUri?.let { uri ->
                Image(
                    painter = rememberAsyncImagePainter(uri),
                    contentDescription = "Foto tomada",
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                )
            }
        }
    }
}