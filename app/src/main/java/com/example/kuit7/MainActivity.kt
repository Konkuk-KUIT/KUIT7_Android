package com.example.kuit7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kuit7.ui.theme.KUIT7week1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KUIT7week1Theme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            // Row containing practice elements
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(40.dp)
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                                    Box(
                                        Modifier
                                            .size(60.dp)
                                            .background(Color.Black, shape = RoundedCornerShape(size = 20.dp))
                                    )
                                    Box(
                                        Modifier
                                            .size(60.dp)
                                            .border(
                                                width = 2.dp,
                                                color = Color.Black,
                                                shape = RoundedCornerShape(size = 20.dp)
                                            )
                                    )
                                    Box(
                                        Modifier
                                            .size(70.dp)
                                            .border(
                                                width = 1.dp,
                                                color = Color.Black
                                            )
                                            .padding(all = 8.dp)
                                            .background(Color.Red)
                                    )
                                    Image(
                                        painter = painterResource(R.drawable.image),
                                        contentDescription = "img_1",
                                        modifier = Modifier.size(80.dp)
                                    )
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                                    Box(
                                        Modifier
                                            .size(60.dp)
                                            .background(Color.Black, shape = CircleShape)
                                    )
                                    Box(
                                        Modifier
                                            .size(60.dp)
                                            .border(
                                                width = 2.dp,
                                                color = Color.Black,
                                                shape = CircleShape
                                            )
                                    )
                                    Box(
                                        Modifier
                                            .size(70.dp)
                                            .border(
                                                width = 1.dp,
                                                color = Color.Black
                                            )
                                            .padding(all = 8.dp)
                                            .background(Color.Blue, CircleShape)
                                    )
                                    Image(
                                        painter = painterResource(R.drawable.img_1),
                                        contentDescription = "img_1",
                                        modifier = Modifier
                                            .size(80.dp)
                                            .background(Color.Black, CircleShape)
                                            .clip(CircleShape)
                                    )
                                }
                            }

                            // Business Card Composable
                            BusinessCard()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    // 1. 외곽 카드 컨테이너
    Card(
        modifier = Modifier
            .size(width = 280.dp, height = 350.dp) // 적절한 카드 비율
            .border(1.dp, Color.Black, RoundedCornerShape(24.dp)), // 검정 테두리
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(30.dp), // 내부 여백
            verticalArrangement = Arrangement.spacedBy(16.dp) // 요소 간 간격
        ) {
            // 2. 프로필 이미지 (고양이 사진)
            Image(
                painter = painterResource(R.drawable.img_1), // 등록하신 이미지 리소스명 확인
                contentDescription = "Profile Image",
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(20.dp)), // 둥근 사각형 커팅
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 3. 텍스트 정보 영역
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoText(label = "이름", value = "김세연")
                InfoText(label = "학번", value = "202415063")
                InfoText(label = "학과", value = "건축공학과")
                InfoText(label = "생년월일", value = "2002/01/04")
            }
        }
    }
}

@Composable
fun InfoText(label: String, value: String) {
    Row {
        Text(
            text = "$label : ",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}
