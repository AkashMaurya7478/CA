package com.example.ca

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ca.ui.theme.CATheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SplashApp()
        }
    }
}

@Composable
fun Splash(onTimeout:()->Unit){
    LaunchedEffect(Unit) {
        delay(2000)
        onTimeout()
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Image(
            painter = painterResource(id = R.drawable.cloud),
            contentDescription = "Splash Screen",
            modifier = Modifier.size(1000.dp)

        )
    }
}
@Composable
fun WeatherDetails(){
    val items = listOf(
        "Monday,30°C,Sunny ",
        "Tuesday,30°C,Sunny ",
        "Wednesday,30°C,Sunny ",
        "Thursday,30°C,Sunny ",
        "Friday,30°C,Sunny ",
        "Saturday,30°C,Sunny ",
        "Sunday,30°C,Sunny ",
        "Monday,30°C,Sunny ",
        "Tuesday,30°C,Sunny ",
        "Wednesday,30°C,Sunny ",
        "Thursday,30°C,Sunny ",
        "Friday,30°C,Sunny ",
        "Saturday,30°C,Sunny ",
        "Sunday,30°C,Sunny "
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ){
        items(items){
            item ->
            Card(
                modifier = Modifier.padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(Color(0xFFF5F5F5))
            ){
                Text(
                    text = item,
                    modifier = Modifier.padding(16.dp),
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
fun SplashApp(){
    var showSplash by remember {mutableStateOf(true)}

    if(showSplash){
        Splash{
            showSplash = false
        }
    }
    else{
        WeatherDetails()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SplashApp()
}