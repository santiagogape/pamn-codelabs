package com.example.learntogetherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogetherapp.Preview.grid
import com.example.learntogetherapp.Preview.learn
import com.example.learntogetherapp.Preview.tasks
import com.example.learntogetherapp.ui.theme.LearnTogetherAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherAppTheme {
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
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

enum class Preview {
    learn, tasks, grid
}

@Preview(showBackground = true )
@Composable
fun GreetingPreview() {
    LearnTogetherAppTheme {
        val type = grid
        when (type) {
            learn -> LearnTogether(
                painterResource(R.drawable.bg_compose_background),
                stringResource(R.string.title),
                stringResource(R.string.first),
                stringResource(R.string.second)
            )
            tasks -> TaskManager(
                painterResource(R.drawable.ic_task_completed),
                stringResource(R.string.message),
                stringResource(R.string.exclamation)
            )
            grid -> Grid()
        }
    }
}

@Composable
fun HeadImage(painter: Painter, description : String? = null, modifier: Modifier){
    Image(painter,description, modifier)
}

@Composable
fun Header(text: String, modifier: Modifier) {
    Text(text = text, fontSize = 24.sp, modifier = modifier)
}

@Composable
fun LearnTogether(painter: Painter, title: String, first: String, second : String){
    val padding = Modifier.padding(16.dp)
    Column {
        HeadImage(painter, null, Modifier.fillMaxWidth())
        Header(title, padding)
        Text(first,padding, textAlign = TextAlign.Justify)
        Text(second,padding, textAlign = TextAlign.Justify)
    }
}

@Composable
fun TaskManager(painter: Painter, message: String, feedback: String){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter,null)
        Text(
            message,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )
        Text(feedback, fontSize = 16.sp)
    }

}

@Composable
fun Card(title: String, text: String, color: Color, modifier: Modifier){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxHeight().background(color).padding(16.dp),
    ) {
        Text(
            title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(text, textAlign = TextAlign.Justify)
    }

}

@Composable
fun Grid(){
    Column(Modifier.fillMaxSize()) {
        val fraction = Modifier.weight(1f)
        Row(fraction.fillMaxWidth()) {
            Card(
                stringResource(R.string.card1_title),
                stringResource(R.string.card1_text),
                Color(0xFFEADDFF), fraction
            )
            Card(
                stringResource(R.string.card2_title),
                stringResource(R.string.card2_text),
                Color(0xFFD0BCFF), fraction
            )
        }
        Row(fraction.fillMaxWidth()) {
            Card(
                stringResource(R.string.card3_title),
                stringResource(R.string.card3_text),
                Color(0xFFB69DF8), fraction
            )
            Card(
                stringResource(R.string.card4_title),
                stringResource(R.string.card4_text),
                Color(0xFFF6EDFF), fraction
            )
        }
    }
}