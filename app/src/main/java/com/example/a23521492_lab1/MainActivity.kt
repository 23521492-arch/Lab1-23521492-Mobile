package com.example.a23521492_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*

import androidx.compose.ui.unit.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.a23521492_lab1.ui.theme._23521492Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Text(
                    text = "Profile",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "I'm a student",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Image(
                    painter = painterResource(id = R.drawable.cat),
                    contentDescription = "profile",
                    modifier = Modifier
                        .size(200.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "About me",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "I am a lovely cat. I have passion in IT and want to become a data analyst."
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Details",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("Name: Nguyen Nhan Thieu ")
                Text("Age: 3 years")
                Text("Location: UIT, VNU-HCM")

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Experiences",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("Educations")
                Text("UIT, VNU-HCM (2023 - 2027)")
                Text("Information System")

                Spacer(modifier = Modifier.height(10.dp))

                Text("Working Experiences")
                Text("Facebook - Fresher Engineer (2024 - current)")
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _23521492Lab1Theme {
        Greeting("Android")
    }
}