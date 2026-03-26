package com.example.kuit7


import android.R.attr.text
import androidx.compose.animation.expandHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ArticleBoard(modifier: Modifier = Modifier) {
    val articleList = listOf<Article>(
        Article(
            image = R.drawable.aimg1,
            genre = "Europe",
            title = "Ukraine's President Zelensky to BBC: Blood money being paid...",
            srcicon = R.drawable.bbcicon,
            src = "BBC News",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "14m ago"
        ),
        Article(
            image = R.drawable.aimg2,
            genre = "Travel",
            title = "Her train broke down. Her phone died. And then she met her..",
            srcicon = R.drawable.cnnicon,
            src = "CNN",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "1h ago"
        ),
        Article(
            image = R.drawable.aimg3,
            genre = "Europe",
            title = "Russian warship: Moskva sinks in Black Sea",
            srcicon = R.drawable.bbcicon,
            src = "BBC News",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "4h ago"
        ),
        Article(
            image = R.drawable.aimg4,
            genre = "Money",
            title = "Wind power produced more electricity than coal and nucle...",
            srcicon = R.drawable.usaicon,
            src = "USA Today",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "4h ago"
        ),
        Article(
            image = R.drawable.aimg5,
            genre = "Life",
            title = "\'We keep rising to new challenges:\' For churches hit by",
            srcicon = R.drawable.usaicon,
            src = "USA Today",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "4h ago"
        ),
        Article(
            image = R.drawable.dirst,
            genre = "Weather",
            title = "전국 미세먼지 매우 나쁨, 초 미세먼지 매우 나쁨",
            srcicon = R.drawable.usaicon,
            src = "KR Today",
            agoicon = R.drawable.baseline_access_time_24,
            ago = "4h ago"
        )

    )

    Column(
        modifier = Modifier
            .padding(top = 24.dp, start = 24.dp, end = 24.dp, bottom = 58.dp)
            .fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.kaar),
                contentDescription = null,
                modifier = Modifier
                    .width(99.dp)
                    .height(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                text = "Latest",
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
            Text(
                text = "See all",
                fontSize = 14.sp
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        val categories = listOf(
            "All",
            "Sports",
            "Politics",
            "Business",
            "Health",
            "Travel",
            "Science",
            "weather"
        )
        LazyRow(
            modifier = Modifier
                .height(48.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(categories) { category ->
                Text(text = category, fontSize = 16.sp)
            }

        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(articleList) { article ->
                Row(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .height(112.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Image(
                        painter = painterResource(article.image),
                        contentDescription = null,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                       // modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = article.genre, fontSize = 13.sp)
                        Text(text = article.title, fontSize = 16.sp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(article.srcicon),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = article.src, fontSize = 13.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Image(
                                    painter = painterResource(article.agoicon),
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = article.ago, fontSize = 13.sp)
                            }
                            Text(text = "...", fontSize = 14.sp)
                        }
                    }
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun ArticleBoardPreview() {
    ArticleBoard()
}