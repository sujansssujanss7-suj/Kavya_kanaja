package com.example.kavyakanaja

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavyakanaja.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoemListScreen(onPoemClick: (Int) -> Unit = {}) {
    val context = LocalContext.current
    val allPoems = remember { PoemRepository.loadPoems(context) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredPoems = remember(searchQuery) {
        if (searchQuery.isBlank()) allPoems
        else allPoems.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.poet.contains(searchQuery, ignoreCase = true) ||
            it.poem.contains(searchQuery) ||
            it.category.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundCream, ParchmentLight)))
    ) {
        // Header
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "📚 All Poems",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = InkBrown
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${allPoems.size} poems from Karnataka's literary heritage",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search poems, poets...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = RoyalPurple,
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )
        }

        // Poem list
        LazyColumn(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(filteredPoems) { _, poem ->
                val originalIndex = allPoems.indexOf(poem)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPoemClick(originalIndex) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = poem.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif,
                                color = InkBrown,
                                modifier = Modifier.weight(1f)
                            )
                            if (poem.category.isNotEmpty()) {
                                AssistChip(
                                    onClick = {},
                                    label = {
                                        Text(poem.category, fontSize = 10.sp)
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = poem.poem.take(60) + if (poem.poem.length > 60) "..." else "",
                            fontSize = 16.sp,
                            fontFamily = FontFamily.Serif,
                            color = RoyalPurple,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "— ${poem.poet}",
                            fontSize = 13.sp,
                            fontStyle = FontStyle.Italic,
                            color = InkBrownLight
                        )
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}