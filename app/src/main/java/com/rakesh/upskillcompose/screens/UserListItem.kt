package com.rakesh.upskillcompose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rakesh.upskillcompose.model.User

@Composable
fun UserListItem(user: User){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
//            if (user.imageUri != null) {
//                AsyncImage(
//                    model = user.imageUri,
//                    contentDescription = "Profile Image",
//                    contentScale = ContentScale.Crop,
//                    modifier = Modifier
//                        .size(60.dp)
//                        .clip(CircleShape)
//                        .border(1.dp, androidx.compose.ui.graphics.Color.Gray, CircleShape)
//                )
//            }else{
//                Box(
//                    modifier = Modifier
//                        .size(60.dp)
//                        .clip(CircleShape)
//                        .background(Color.Gray),
//                    contentAlignment = Alignment.Center
//                ) {
//
//                    Text(
//                        text = user.userName.first().uppercase(),
//                        color = Color.White,
//                        fontSize = 22.sp
//                    )
//
//                }
//            }
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = user.userName.first().uppercase(),
                    color = Color.White,
                    fontSize = 22.sp
                )

            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = user.userName,
                    color = Color.Black,
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = user.mobileNo,
                    color = Color.Black,
                    fontSize = 16.sp
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserListItemPreView(){
    val user = User(
        imageUri = "https://randomuser.me/api/portraits/men/1.jpg",
        userName = "Rakesh Sharma",
        mobileNo = "9876543210",
        email = "william.henry.harrison@example-pet-store.com",
        dob = "1990-01-01",
        gender = "Male",
        skills = "Android, Kotlin",
        qualification = "Bachelor"
    )
    UserListItem(user)
}