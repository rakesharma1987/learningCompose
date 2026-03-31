package com.rakesh.upskillcompose.screens

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import java.io.File

@Composable
fun ImagePickerDialog(
    showDialog: Boolean,
    onDismiss:() -> Unit,
    onImageSelected:(Uri?) -> Unit
){
    val context = LocalContext.current

    // Create temp file for camera image
    val imageFile = remember {
        File.createTempFile(
            "camera_image",
            ".jpg",
            context.cacheDir
        )
    }

    val cameraUri = remember {
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            imageFile
        )
    }

    //Gallary Launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        onImageSelected(uri)
    }

    //Camera Launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) {success ->
        if (success){
            onImageSelected(cameraUri)
        }
    }

    //permission launcher
    var permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        cameraLauncher.launch(cameraUri)
    }

    if (showDialog){
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Select Image") },
            text = {Text("Choose Image From")},
            confirmButton = {
                TextButton(
                    onClick = {
                        when{
                            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED ->{
                                cameraLauncher.launch(cameraUri)
                                onDismiss()
                            }
                            else ->{
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }
                    }
                ) {
                    Text("Camera", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        galleryLauncher.launch("image/*")
                        onDismiss()
                    }
                ) {
                    Text("Files", color = Color.White)
                }
            }
        )
    }
}