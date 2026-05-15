package com.example.kavyakanaja

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavyakanaja.ui.theme.*

@Composable
fun HomeScreen(onPoemClick: (Int) -> Unit = {}) {
    val context = LocalContext.current
    val poems = remember { PoemRepository.loadPoems(context) }
    val todayPoem = remember { getPoemOfDay(poems) }
    val todayIndex = remember { poems.indexOf(todayPoem) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(BackgroundCream, ParchmentLight)
                )
            )
            .padding(16.dp)
    ) {
        // Header
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "ಕಾವ್ಯ-ಕಣಜ",
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = InkBrown
            )
            Text(
                text = "Poetry Granary",
                fontSize = 16.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                color = InkBrownLight
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Reviving Kannada Literature",
                fontSize = 18.sp,
                color = RoyalPurple,
                fontFamily = FontFamily.Serif
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Poem of the Day Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPoemClick(todayIndex) },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Box {
                    // Gold accent strip at top
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(GoldAccent, GoldDark, GoldAccent)
                                )
                            )
                    )
                    Column(modifier = Modifier.padding(20.dp).padding(top = 6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "📜",
                                fontSize = 24.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Poem of the Day",
                                style = MaterialTheme.typography.headlineMedium,
                                color = InkBrown
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = todayPoem.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            fontStyle = FontStyle.Italic,
                            color = RoyalPurple
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = todayPoem.poem,
                            fontSize = 22.sp,
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF4A148C),
                            lineHeight = 32.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Divider(color = GoldAccent.copy(alpha = 0.4f))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = todayPoem.meaning,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Italic,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "— ${todayPoem.poet}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = InkBrownLight
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = "Tap to read more →",
                                fontSize = 12.sp,
                                color = RoyalPurple
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Daily Inspiration Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF3E5F5)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "✨ Daily Inspiration",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoyalPurple
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "\"Kannada literature is the soul of Karnataka — a bridge between ancient wisdom and modern thought.\"",
                        fontSize = 16.sp,
                        fontStyle = FontStyle.Italic,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF4A148C),
                        lineHeight = 24.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Feature Cards Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureCard(
                    title = "50+ Poems",
                    emoji = "📚",
                    color = Color(0xFFE8F5E9),
                    modifier = Modifier.weight(1f)
                )
                FeatureCard(
                    title = "Audio",
                    emoji = "🎧",
                    color = Color(0xFFE3F2FD),
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureCard(
                    title = "Bhavartha",
                    emoji = "💡",
                    color = Color(0xFFFFF3E0),
                    modifier = Modifier.weight(1f)
                )
                FeatureCard(
                    title = "Poet Corner",
                    emoji = "✍️",
                    color = Color(0xFFFCE4EC),
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun FeatureCard(title: String, emoji: String = "", color: Color = Color.White, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = emoji, fontSize = 28.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = InkBrown
                )
            }
        }
    }
}