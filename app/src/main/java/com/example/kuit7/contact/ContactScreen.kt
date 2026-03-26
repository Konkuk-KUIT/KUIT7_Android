package com.example.kuit7.contact

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kuit7.R

@Composable
fun ContactScreen(modifier: Modifier = Modifier) {
    val callList = listOf<Call>(
        Call(
            image = R.drawable.image1,
            name = "박서연",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image2,
            name = "김건국",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image3,
            name = "홍길동",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image1,
            name = "이지은",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image2,
            name = "최승우",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image3,
            name = "이준호",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image1,
            name = "김하윤",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image2,
            name = "정민수",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image3,
            name = "강현우",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image1,
            name = "윤아름",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image2,
            name = "조경훈",
            phone = "010-1234-5678"
        ),
        Call(
            image = R.drawable.image3,
            name = "임태양",
            phone = "010-1234-5678"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.Start
        ) {
            Text("연락처",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp))
        }

        Spacer(modifier = Modifier.height(42.dp))

        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)) {
            items(callList) { call ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(call.image),
                        contentDescription = null,
                        modifier = Modifier.size(63.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(call.name, fontSize = 16.sp)

                        Text(call.phone, fontSize = 16.sp)
                    }
                }
                HorizontalDivider(thickness = 1.dp)
            }
        }

    }


}

@Preview
@Composable
fun ContactScreenPreview(modifier: Modifier = Modifier) {
    ContactScreen()
}