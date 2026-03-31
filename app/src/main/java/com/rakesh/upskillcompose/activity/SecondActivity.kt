package com.rakesh.upskillcompose.activity

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.rakesh.upskillcompose.ui.theme.UpSkillComposeTheme

class SecondActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val name = intent.getStringExtra("name") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val skill = intent.getStringExtra("skills") ?: ""
        val imageUriString = intent.getStringExtra("imageUri")
        val imageUri = imageUriString!!.let {
            Uri.parse(it)
        }
        setContent {
            UpSkillComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("Details page", color = Color.White)
                            }
                        )
                    }) { innerPadding ->
                    SimpleCard(name, gender, skill, imageUri, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun SimpleCard(name: String, gender: String, skills: String, imageUri: Uri, modifier: Modifier){
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center   // ✅ Perfect center (horizontal + vertical)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f).padding(10.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = "selected Image",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.Gray, CircleShape)
                    )
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = name, fontSize = 20.sp, color = Color.Black)
                Text(text = gender, fontSize = 20.sp, color = Color.Black)
                Text(text = skills, fontSize = 20.sp, color = Color.Black)

            }
        }
    }
}

