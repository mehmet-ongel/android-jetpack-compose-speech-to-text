package com.oakacademy.speechtotext

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oakacademy.speechtotext.ui.theme.SpeechToTextTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpeechToTextTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainSpeechToTextScreen(
                        paddingValues = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun MainSpeechToTextScreen(paddingValues: PaddingValues) {

    var speechText by remember { mutableStateOf("Please tap to mic to speak") }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->

        val resultCode = result.resultCode
        val data = result.data

        if (resultCode == Activity.RESULT_OK && data != null){

            val speakResults = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)

            speechText = speakResults?.get(0) ?: "Please tap to mic to speak"

        }

    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = {
                convertSpeech(speechLauncher)
            },
            modifier = Modifier.size(150.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.mic),
                contentDescription = "Mic",
                modifier = Modifier.size(150.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = speechText,
            fontSize = 18.sp,
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
            textAlign = TextAlign.Center
        )
    }

}

private fun convertSpeech(
    speechLauncher: ActivityResultLauncher<Intent>
){

    //Intent
    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {

        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        putExtra(RecognizerIntent.EXTRA_PROMPT, "You can start speaking...")

    }

    //start intent
    //ActivityResultLuncher
    speechLauncher.launch(intent)
}
















