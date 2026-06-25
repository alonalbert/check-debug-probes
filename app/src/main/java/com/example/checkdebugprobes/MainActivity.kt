package com.example.checkdebugprobes

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.checkdebugprobes.ui.theme.CheckDebugProbesTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CheckDebugProbesTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Greeting(
            modifier = Modifier.padding(innerPadding)
          )
        }
      }
    }
  }

  companion object {
    @Composable
    fun Greeting(modifier: Modifier = Modifier) {
      Button({ Log.i("CheckDebugProbes", "isDebugProbesInstalled() = ${isDebugProbesInstalled()}") }, modifier = modifier) {
        Text(text = "Click")
      }
    }
  }
}
