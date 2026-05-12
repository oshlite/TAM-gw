package com.example.praktam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.praktam.ui.theme.PraktamTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PraktamTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Oryza Surya Hapsari")
        Text(text = "2317051107")
        Text(text = "D")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PraktamTheme {
        Greeting(name = "Preview")
    }
}


//@Composable
//fun praktam(){
//    Column {
//        Text(text="Oryza Surya Hapsari")
//        Text(text="2317051107")
//        Text(text="D")
//    }
//}
//@Preview(showBackground = true)
//@Composable
//fun praktamPreview(){
//    PraktamTheme {
//        praktam()
//    }
//
//}