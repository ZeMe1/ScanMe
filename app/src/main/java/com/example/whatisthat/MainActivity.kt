package com.example.whatisthat

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.whatisthat.screens.MainScreen
import com.example.whatisthat.screens.SplashScreen
import com.example.whatisthat.ui.theme.WhatIsThatTheme
import com.example.whatisthat.util.saveToPDF
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.RESULT_FORMAT_JPEG
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.RESULT_FORMAT_PDF
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.SCANNER_MODE_FULL
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult
import kotlinx.coroutines.delay
import java.io.File
import java.io.FileOutputStream

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val options = GmsDocumentScannerOptions.Builder()
            .setScannerMode(SCANNER_MODE_FULL)
            .setGalleryImportAllowed(true)
            .setPageLimit(15)
            .setResultFormats(RESULT_FORMAT_JPEG, RESULT_FORMAT_PDF)
            .build()
        val scanner = GmsDocumentScanning.getClient(options)

        enableEdgeToEdge()
        setContent {
            WhatIsThatTheme {

                var imageUris by remember {
                    mutableStateOf<List<Uri>>(emptyList())
                }

                var pdfUri by remember {
                    mutableStateOf<Uri?>(null)
                }

                val scannerLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.StartIntentSenderForResult(),
                    onResult = {
                        if (it.resultCode == RESULT_OK) {
                            val result = GmsDocumentScanningResult.fromActivityResultIntent(it.data)
                            imageUris = result?.pages?.map { it.imageUri } ?: emptyList()

                            result?.pdf?.let { pdf ->
                                val tempFile = File(filesDir, "scan.pdf")
                                val fos = FileOutputStream(File(filesDir, "scan.pdf"))
                                contentResolver.openInputStream(pdf.uri)?.use {
                                    it.copyTo(fos)
                                }
                                pdfUri = Uri.fromFile(tempFile)
                            }
                        }
                    }
                )

                var showSplash by remember {
                    mutableStateOf(true)
                }

                LaunchedEffect(Unit) {
                    delay(1200L)
                    showSplash = false
                }

                if (showSplash) {
                    SplashScreen()
                } else {
                    MainScreen(
                        imageUris = imageUris,
                        onDeleteClick = {
                            imageUris = emptyList()
                        },
                        onSaveClick = {
                            pdfUri?.let { uri ->
                                saveToPDF(
                                    context = this@MainActivity,
                                    sourceUri = uri,
                                    onSuccess = {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "PDF saved successfully!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        imageUris = emptyList()
                                        pdfUri = null
                                    },
                                    onError = { error ->
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Failed to save PDF: $error",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                )
                            }
                        },
                        onScanClick = {
                            scanner.getStartScanIntent(this@MainActivity)
                                .addOnSuccessListener {
                                    scannerLauncher.launch(
                                        IntentSenderRequest.Builder(it).build()
                                    )
                                }
                                .addOnFailureListener {
                                    Toast.makeText(
                                        applicationContext,
                                        it.message,
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                        }
                    )
                }
            }
        }
    }
}