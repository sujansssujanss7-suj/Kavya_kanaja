package com.example.kavyakanaja

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavyakanaja.ui.theme.*

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundCream, ParchmentLight)))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "📜", fontSize = 48.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "ಕಾವ್ಯ-ಕಣಜ",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = InkBrown
        )
        Text(
            text = "Kavya-Kanaja",
            fontSize = 18.sp,
            fontStyle = FontStyle.Italic,
            color = RoyalPurple
        )
        Text(
            text = "Poetry Granary",
            fontSize = 14.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "v1.0",
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Mission Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "🎯 Our Mission",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkBrown
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Kavya-Kanaja is a Literary Revival app that makes Kannada poetry accessible and engaging for the younger generation. Like Duolingo for Kannada Literature, we help users appreciate the beauty and depth of one of the world's oldest living languages.",
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    color = Color.DarkGray
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Impact Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "🌟 Impact Goals",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalPurple
                )
                Spacer(modifier = Modifier.height(12.dp))
                ImpactItem("🏛️", "Cultural Renaissance", "Reconnecting youth with their linguistic roots")
                ImpactItem("📖", "Educational Enrichment", "Helping students with Kannada literature curriculum")
                ImpactItem("🌍", "Soft Power", "Preserving and promoting Kannada worldwide")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Features Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "✨ Features",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = SageGreen
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "📜  50+ curated Kannada poems", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "📅  Poem of the Day (auto-changes daily)", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "📖  Word Meanings for difficult words", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "💡  Bhavartha — deep philosophical explanations", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "🎧  Audio recitations", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "✍️  Poet's Corner with Jnanpith awardees", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "❤️  Favorites collection", fontSize = 14.sp, color = Color.DarkGray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Made with ❤️ for Karnataka",
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            color = RoyalPurple,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ImpactItem(emoji: String, title: String, desc: String) {
    Row(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = InkBrown)
            Text(text = desc, fontSize = 13.sp, color = Color.DarkGray)
        }
    }
}