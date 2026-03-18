package com.example.kuit7

import android.R.attr.top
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kuit7.ui.theme.KUIT7week1Theme

class MainActivity : ComponentActivity() {
    val myTextStyle = TextStyle(
        fontSize = 8.sp,
        lineHeight = 10.sp,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KUIT7week1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(Modifier.padding(innerPadding)) {
                        Column(
                            Modifier
                                .padding(top = 30.dp, start = 70.dp),
                        ) {
                            Box(
                                Modifier
                                    .size(140.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color.Black,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                            ) {
                                Column(
                                    Modifier
                                        .padding(top = 9.dp, start = 9.dp),
                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.image2),
                                        contentDescription = "감자 이미지",
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                    )
                                    Column(
                                        Modifier
                                            .fillMaxHeight()
                                            .padding(bottom = 9.dp),
                                        verticalArrangement = Arrangement.SpaceEvenly
                                    ) {
                                        Text("이름: 박민우", style = myTextStyle)
                                        Text("학번: 202415187", style = myTextStyle)
                                        Text("학과: 컴퓨터공학부", style = myTextStyle)
                                        Text("생년월일: 2001/12/13", style = myTextStyle)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}