package com.example.paam_lab2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp


// TODO 4: All application components must be added to manifest. Make sure to add this one.
class ComposeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val startText = intent.getStringExtra(Intent.EXTRA_TEXT) ?: ""
        val taskIndex = intent.getIntExtra("task_index", -1)

        setContent {
            ComposeScreen(startText = startText, taskIndex = taskIndex)
        }
    }

    @Composable
    private fun ComposeScreen(startText: String, taskIndex: Int) {
        var text by remember { mutableStateOf(startText) }

        Surface(color = Color.White) {
            Box(modifier = Modifier.fillMaxSize()) {
                TextField(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .padding(16.dp),
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Enter your task") }
                )

                FloatingActionButton(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    onClick = { onSaveClick(text, taskIndex) },
                ) {
                    Icon(Icons.Filled.Check, contentDescription = "Save")
                }
            }
        }
    }

    private fun onSaveClick(text: String, taskIndex: Int) {
        val returnIntent = Intent().apply {
            putExtra(EXTRA_TEXT, text)
            putExtra("task_index", taskIndex)
        }
        setResult(RESULT_OK, returnIntent)
        finish()
    }

    @Preview(showBackground = true)
    @Composable
    private fun DefaultPreview() {
        ComposeScreen("", -1)
    }

    companion object {
        const val EXTRA_TEXT = "extra_text"
    }
}