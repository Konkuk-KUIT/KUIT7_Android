package com.example.myapplication

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

@Composable
fun NewsScreen(modifier: Modifier = Modifier) {
    val newsList = listOf(
        News(R.drawable.news1, "Europe", "Ukraine's President Zelensky to BBC: Blood money being paid...", R.drawable.bbc, "BBC News", "14m ago"),
        News(R.drawable.news2, "Travel", "Her train broke down. Her phone died. And then she met her..", R.drawable.cnn, "CNN", "1h ago"),
        News(R.drawable.news3, "Europe", "Russian warship: Moskva sinks in Black Sea", R.drawable.bbc, "BBC News", "4h ago"),
        News(R.drawable.news4, "Money", "Wind power produced more electricity than coal and nucle...", R.drawable.use, "USA Today", "4h ago"),
        News(R.drawable.news5, category="life", "'We keep rising to new challenges:'For churches hit by", authorLogo=R.drawable.use, authorName="USA Today", time="4h ago"),
        News(R.drawable.news1, "Europe", "Ukraine's President Zelensky to BBC: Blood money being paid...", R.drawable.bbc, "BBC News", "14m ago"),
        News(R.drawable.news2, "Travel", "Her train broke down. Her phone died. And then she met her..", R.drawable.cnn, "CNN", "1h ago"),
        News(R.drawable.news3, "Europe", "Russian warship: Moskva sinks in Black Sea", R.drawable.bbc, "BBC News", "4h ago"),
        News(R.drawable.news4, "Money", "Wind power produced more electricity than coal and nucle...", R.drawable.use, "USA Today", "4h ago"),
        News(R.drawable.news5, category="life", "'We keep rising to new challenges:'For churches hit by", authorLogo=R.drawable.use, authorName="USA Today", time="4h ago")
    )

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        // 1. Header Logo (Kabar)
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = "Kabar", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1877F2))
        }

        // 2. Latest Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Latest", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = "See all", fontSize = 14.sp, color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Category Tabs
        LazyRow (
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val categories = listOf("All", "Sports", "Politics", "Business", "Health","Travel","Science")
            items(categories) { category ->
                Text(text = category, fontWeight = if (category == "All") FontWeight.Bold else FontWeight.Normal)
                Spacer(modifier = Modifier.width(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 4. News List (LazyColumn)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(newsList) { news ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // News Image
                    Image(
                        painter = painterResource(id = news.image),
                        contentDescription = null,
                        modifier = Modifier.size(96.dp).padding(end = 12.dp)
                    )

                    // News Info
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = news.category, fontSize = 13.sp, color = Color.Gray)
                        Text(
                            text = news.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = news.authorLogo),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                                    .clip(shape = RoundedCornerShape(10.dp))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = news.authorName, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Image(
                                painter = painterResource(id = R.drawable.time),
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(text = "• ${news.time}", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsScreenPreview() {
    MyApplicationTheme {
        NewsScreen()
    }
}
