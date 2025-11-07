package com.example.testappfortren.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.util.DebugLogger
import com.example.testappfortren.R
import com.example.testappfortren.feature_programs.presentation.CardInfo
import com.example.testappfortren.ui.theme.Theme


@Composable
fun BaseCard(
    cardInfo: List<CardInfo>
) {
    cardInfo.forEach { cardInfo ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xff1f1f1f))
        ) {
            Column(modifier = Modifier
                .padding(5.dp)
                .fillMaxWidth(),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    cardInfo.chips.forEach {chipsInfo ->
                        Chips(
                            chipsInfo = chipsInfo,
                            onClick = {}
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                val context = LocalContext.current
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(cardInfo.imageUrl)   // та же строка URL
                        .crossfade(true)
                        .build(),
                    contentDescription = cardInfo.name, // или programName, если у тебя так называется
                    placeholder = painterResource(R.drawable.ic_launcher_background), // добавь ресурс
                    error = painterResource(R.drawable.ic_launcher_foreground),       // добавь ресурс
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .height(100.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = cardInfo.name,
                    style = Theme.typography.head1,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }
    }

}

