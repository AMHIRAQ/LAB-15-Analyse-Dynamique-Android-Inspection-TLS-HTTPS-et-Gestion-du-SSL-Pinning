package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.Request
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Greeting(
                            name = "Android"
                        )
                        NetworkButton()
                    }
                }
            }
        }
    }
}

@Composable
fun NetworkButton() {
    val scope = rememberCoroutineScope()
    Button(onClick = {
        scope.launch {
            makeNetworkRequest()
        }
    }) {
        Text("Test HTTPS Request (OkHttp)")
    }
}

suspend fun makeNetworkRequest() {
    withContext(Dispatchers.IO) {
        try {
            // Certificate Pinner with a WRONG pin to force failure, or correct pin to test bypass
            val certificatePinner = CertificatePinner.Builder()
                .add("www.google.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=") // Fake pin
                .build()

            val client = OkHttpClient.Builder()
                .certificatePinner(certificatePinner)
                .build()

            val request = Request.Builder()
                .url("https://www.google.com")
                .build()

            val response = client.newCall(request).execute()
            Log.d("Lab15", "Response: ${response.code}")
            response.close()
        } catch (e: Exception) {
            Log.e("Lab15", "Request failed: ${e.message}")
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}