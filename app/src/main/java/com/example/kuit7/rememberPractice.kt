package com.example.kuit7

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


/*@Composable
fun CounterWithRememberSaveable(){
    var counterValue by rememberSaveable { mutableStateOf(0) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = {
                counterValue++
            }
        ) {
            Text(text = "Click Me!", fontSize = 20.sp)
        }
        Text("${counterValue}", fontSize = 30.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
private fun CounterWithRememberPreview(){
    CounterWithRememberSaveable()
}*/

@Composable
fun SampleTextField(){
    var text = ""
    TextField(
        value = text,
        onValueChange = { text = it},
        label = { Text("Sample TextField")}
    )
}

@Preview(showBackground = true)
@Composable
private fun CounterWithRememberPreview(){
    SampleTextField()
}

