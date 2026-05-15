package com.example.kavyakanaja

import android.media.MediaPlayer
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavyakanaja.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoemDetailScreen(poemIndex: Int, onBack: () -> Unit) {
    val context = LocalContext.current
    val poems = remember { PoemRepository.loadPoems(context) }
    val poem = poems.getOrElse(poemIndex) { poems.first() }
    var isPlaying by remember { mutableStateOf(false) }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var showBhavartha by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<String?>(null) }
    var selectedMeaning by remember { mutableStateOf<String?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        poem.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBrown
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        FavoriteManager.saveFavorite(context, poem.title)
                    }) {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = "Favorite",
                            tint = DeepMaroon
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundCream
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(BackgroundCream, ParchmentLight)
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Poet & Era info
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "✍️", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = poem.poet,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = RoyalPurple
                        )
                        if (poem.era.isNotEmpty()) {
                            Text(
                                text = poem.era,
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    if (poem.category.isNotEmpty()) {
                        AssistChip(
                            onClick = {},
                            label = { Text(poem.category, fontSize = 11.sp) },
                            shape = RoundedCornerShape(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Poem Text Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column {
                    // Gold top accent
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(GoldAccent, GoldDark, GoldAccent)
                                )
                            )
                    )
                    Column(modifier = Modifier.padding(20.dp)) {
                        // Poem text with clickable words
                        val words = poem.poem.split(" ", "\n")
                        val annotatedText = buildAnnotatedString {
                            words.forEachIndexed { i, word ->
                                val cleanWord = word.replace(",", "").replace(".", "")
                                    .replace("!", "").replace("?", "").replace("।", "")
                                    .replace("|", "").trim()
                                val hasMeaning = poem.wordMeanings.containsKey(cleanWord)
                                if (hasMeaning) {
                                    pushStringAnnotation(tag = "WORD", annotation = cleanWord)
                                    withStyle(
                                        SpanStyle(
                                            color = RoyalPurple,
                                            fontWeight = FontWeight.Bold,
                                            textDecoration = TextDecoration.Underline
                                        )
                                    ) {
                                        append(word)
                                    }
                                    pop()
                                } else {
                                    withStyle(SpanStyle(color = Color(0xFF4A148C))) {
                                        append(word)
                                    }
                                }
                                if (i < words.size - 1) append(" ")
                            }
                        }

                        val layoutResult = remember { mutableStateOf<androidx.compose.ui.text.TextLayoutResult?>(null) }
                        Text(
                            text = annotatedText,
                            fontSize = 22.sp,
                            fontFamily = FontFamily.Serif,
                            lineHeight = 36.sp,
                            onTextLayout = { layoutResult.value = it }
                        )

                        if (poem.wordMeanings.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "💡 Tap underlined words to see meanings",
                                fontSize = 12.sp,
                                fontStyle = FontStyle.Italic,
                                color = Color.Gray
                            )
                        }
                    }

                    // Word meanings section (tap any word)
                    if (poem.wordMeanings.isNotEmpty()) {
                        Divider(
                            color = GoldAccent.copy(alpha = 0.3f),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "📖 Word Meanings",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = InkBrown
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            poem.wordMeanings.forEach { (word, meaning) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFF3E5F5))
                                        .clickable {
                                            selectedWord = word
                                            selectedMeaning = meaning
                                        }
                                        .padding(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Text(
                                        text = word,
                                        fontWeight = FontWeight.Bold,
                                        color = RoyalPurple,
                                        fontSize = 16.sp,
                                        modifier = Modifier.width(120.dp)
                                    )
                                    Text(
                                        text = "→  $meaning",
                                        color = InkBrownLight,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Audio Playback
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "🎧", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Listen & Learn",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = SageGreen
                        )
                        Text(
                            text = "Audio recitation",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                    FilledIconButton(
                        onClick = {
                            if (isPlaying) {
                                mediaPlayer?.pause()
                                isPlaying = false
                            } else {
                                try {
                                    if (mediaPlayer == null) {
                                        val resId = context.resources.getIdentifier(
                                            poem.audio.removeSuffix(".mp3"),
                                            "raw",
                                            context.packageName
                                        )
                                        if (resId != 0) {
                                            mediaPlayer = MediaPlayer.create(context, resId)
                                            mediaPlayer?.setOnCompletionListener {
                                                isPlaying = false
                                            }
                                        }
                                    }
                                    mediaPlayer?.start()
                                    isPlaying = true
                                } catch (e: Exception) {
                                    // Audio not available
                                }
                            }
                        },
                        shape = CircleShape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = SageGreen
                        )
                    ) {
                        Icon(
                            Icons.Default.PlayArrow,
                            contentDescription = if (isPlaying) "Pause" else "Play",
                            tint = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // English Translation
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🌐 Translation",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SlateBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = poem.meaning,
                        fontSize = 15.sp,
                        fontStyle = FontStyle.Italic,
                        color = Color(0xFF1A237E),
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bhavartha (Philosophical Explanation)
            if (poem.bhavartha.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showBhavartha = !showBhavartha },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "💡", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Bhavartha (भावार्थ)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = GoldDark
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = if (showBhavartha) "▲" else "▼",
                                fontSize = 14.sp,
                                color = GoldDark
                            )
                        }
                        AnimatedVisibility(visible = showBhavartha) {
                            Column {
                                Spacer(modifier = Modifier.height(10.dp))
                                Divider(color = GoldAccent.copy(alpha = 0.3f))
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = poem.bhavartha,
                                    fontSize = 15.sp,
                                    color = Color(0xFF4E342E),
                                    lineHeight = 24.sp,
                                    fontFamily = FontFamily.Serif
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Word Meaning Popup Dialog
    if (selectedWord != null && selectedMeaning != null) {
        AlertDialog(
            onDismissRequest = {
                selectedWord = null
                selectedMeaning = null
            },
            title = {
                Text(
                    text = selectedWord!!,
                    fontWeight = FontWeight.Bold,
                    color = RoyalPurple,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Serif
                )
            },
            text = {
                Text(
                    text = selectedMeaning!!,
                    fontSize = 16.sp,
                    color = InkBrown
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    selectedWord = null
                    selectedMeaning = null
                }) {
                    Text("Close")
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
    }
}
