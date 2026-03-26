package com.example.kuit7.news

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kuit7.R

@Composable
fun NewsScreen(modifier: Modifier = Modifier) {
    val news = listOf<News>(
        News(
            image = R.drawable.bbc_image,
            name = "BBC News"
        ),
        News(
            image = R.drawable.cnn_image,
            name = "CNN News"
        ),
        News(
            image = R.drawable.usatoday_imge,
            name = "USA Today"
        )
    )

    val articles = listOf<Article>(
        Article(
            image = R.drawable.image4,
            category = "Europe",
            description = "Ukraine's President Zelensky to BBC: Blood money being paid...",
            news = news[0],
            createdAt = "14m ago"
        ),
        Article(
            image = R.drawable.image5,
            category = "Travel",
            description = "Her train broke down. Her phone died. And then she met her..",
            news = news[1],
            createdAt = "1h ago"
        ),
        Article(
            image = R.drawable.image6,
            category = "Europe",
            description = "Russian warship: Moskva sinks in Black Sea",
            news = news[0],
            createdAt = "4h ago"
        ),
        Article(
            image = R.drawable.image7,
            category = "Money",
            description = "Wind power produced more electricity than coal and nucle...",
            news = news[2],
            createdAt = "4h ago"
        ),
        Article(
            image = R.drawable.image8,
            category = "Life",
            description = "'We keep rising to new challenges:' For churches hit by",
            news = news[2],
            createdAt = "4h ago"
        ),
        Article(
            image = R.drawable.image4,
            category = "Europe",
            description = "Ukraine's President Zelensky to BBC: Blood money being paid...",
            news = news[0],
            createdAt = "14m ago"
        ),
        Article(
            image = R.drawable.image5,
            category = "Travel",
            description = "Her train broke down. Her phone died. And then she met her..",
            news = news[1],
            createdAt = "1h ago"
        ),
        Article(
            image = R.drawable.image6,
            category = "Europe",
            description = "Russian warship: Moskva sinks in Black Sea",
            news = news[0],
            createdAt = "4h ago"
        ),
        Article(
            image = R.drawable.image7,
            category = "Money",
            description = "Wind power produced more electricity than coal and nucle...",
            news = news[2],
            createdAt = "4h ago"
        ),
        Article(
            image = R.drawable.image8,
            category = "Life",
            description = "'We keep rising to new challenges:' For churches hit by",
            news = news[2],
            createdAt = "4h ago"
        )
    )

    val categories = listOf<String>(
        "All", "Sports", "Politics", "Business", "Health", "Travel", "Science", "Europe", "Money"
    )

    Column(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(24.dp)
            .fillMaxSize()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.news_main_image),
                contentDescription = null,
                modifier = Modifier
                    .size(width = 99.dp, height = 30.dp)
            )
        }

        Spacer(modifier = Modifier.height(42.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Latest",
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.5f),
                        offset = Offset(5f, 5f),
                        blurRadius = 8f
                    )
                )
            )

            Text("See all", color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow() {
            items(categories) { category ->
                Text(
                    category,
                    fontSize = 16.sp,
                    color = if (category == "All") Color.Black else Color.Gray
                )
                Spacer(modifier = Modifier.width(10.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
        ) {
            items(articles) { article ->
                Row(
                    modifier = Modifier.height(96.dp)
                ) {
                    Image(
                        painter = painterResource(article.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                    Column(
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(article.category, fontSize = 13.sp, color = Color.Gray)

                        Text(article.description, fontSize = 16.sp)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(article.news.image),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )

                                Spacer(modifier = Modifier.width(4.dp))

                                Text(
                                    article.news.name,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Image(
                                    painter = painterResource(R.drawable.baseline_access_time_24),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))

                                Text(article.createdAt, fontSize = 13.sp, color = Color.Gray)
                            }

                            Text("···")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

}

@Preview
@Composable
fun NewsScreenPreview(modifier: Modifier = Modifier) {
    NewsScreen()
}