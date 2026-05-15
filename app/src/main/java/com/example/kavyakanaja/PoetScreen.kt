package com.example.kavyakanaja

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@Composable
fun PoetScreen() {
    val context = LocalContext.current
    val poets = remember { getPoets() }
    var expandedPoet by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundCream, ParchmentLight)))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "✍️ Poet's Corner",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = InkBrown
            )
            Text(
                text = "Jnanpith Awardees of Karnataka",
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                color = RoyalPurple
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(poets) { poet ->
            val isExpanded = expandedPoet == poet.name
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expandedPoet = if (isExpanded) null else poet.name
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(GoldAccent, RoyalPurple, GoldAccent)
                                )
                            )
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = poet.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif,
                            color = InkBrown
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row {
                            if (poet.era.isNotEmpty()) {
                                AssistChip(
                                    onClick = {},
                                    label = { Text(poet.era, fontSize = 11.sp) },
                                    shape = RoundedCornerShape(12.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            if (poet.awards.isNotEmpty()) {
                                AssistChip(
                                    onClick = {},
                                    label = { Text("🏆 ${poet.awards}", fontSize = 11.sp) },
                                    shape = RoundedCornerShape(12.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = poet.bio,
                            fontSize = 15.sp,
                            color = Color.DarkGray,
                            lineHeight = 22.sp
                        )

                        AnimatedVisibility(visible = isExpanded) {
                            Column {
                                Spacer(modifier = Modifier.height(12.dp))
                                Divider(color = GoldAccent.copy(alpha = 0.3f))
                                Spacer(modifier = Modifier.height(12.dp))
                                if (poet.fullBio.isNotEmpty()) {
                                    Text(
                                        text = poet.fullBio,
                                        fontSize = 14.sp,
                                        color = InkBrownLight,
                                        lineHeight = 22.sp,
                                        fontFamily = FontFamily.Serif
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                }
                                if (poet.famousWorks.isNotEmpty()) {
                                    Text(
                                        text = "📚 Famous Works:",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = RoyalPurple
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    poet.famousWorks.forEach { work ->
                                        Text(
                                            text = "  • $work",
                                            fontSize = 14.sp,
                                            color = InkBrownLight
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = {
                                        FavoriteManager.saveFavorite(context, poet.name)
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = RoyalPurple
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("❤️ Add to Favorites")
                                }
                            }
                        }

                        if (!isExpanded) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tap to read more →",
                                fontSize = 12.sp,
                                color = RoyalPurple,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

fun getPoets(): List<Poet> = listOf(
    Poet(
        name = "Kuvempu",
        bio = "Kuppali Venkatappa Puttappa (1904–1994), pen name Kuvempu, was the foremost Kannada poet and the first Jnanpith awardee from Karnataka.",
        era = "1904–1994",
        awards = "Jnanpith 1967",
        famousWorks = listOf("Sri Ramayana Darshanam", "Malegalalli Madumagalu", "Kanooru Heggadithi", "Shudra Tapaswi"),
        fullBio = "Kuvempu was born in Kuppali, Shimoga. He was conferred the title 'Rashtrakavi' (National Poet). He authored the Karnataka state anthem 'Jaya Bharata Jananiya Tanujate'. His magnum opus 'Sri Ramayana Darshanam' is an epic retelling of the Ramayana and won him the Jnanpith Award in 1967."
    ),
    Poet(
        name = "Da Ra Bendre",
        bio = "Dattatreya Ramachandra Bendre (1896–1981), known as 'Varakavi' (gifted poet), was a master of lyrical Kannada poetry.",
        era = "1896–1981",
        awards = "Jnanpith 1973",
        famousWorks = listOf("Naaku Tanti", "Sakhigeetha", "Garike Soppu", "Muduri", "Uttarayana"),
        fullBio = "Bendre was born in Dharwad. Known for his melodious verses, he could express deep philosophical ideas in simple, musical language. 'Naaku Tanti' (Four Strings) is considered his masterpiece. He received the Jnanpith Award in 1973 and remains one of the most beloved Kannada poets."
    ),
    Poet(
        name = "Masti Venkatesha Iyengar",
        bio = "Masti Venkatesha Iyengar (1891–1986), popularly called 'Masti', was a renowned Kannada writer, novelist, and short story pioneer.",
        era = "1891–1986",
        awards = "Jnanpith 1983",
        famousWorks = listOf("Chikkaveera Rajendra", "Subbanna", "Sheshamma", "Cheluvi"),
        fullBio = "Masti was born in Kolar. He served in the Indian Civil Service while writing prolifically. His novel 'Chikkaveera Rajendra' about the last king of Kodagu won him the Jnanpith Award in 1983. He is considered the father of the Kannada short story."
    ),
    Poet(
        name = "V. K. Gokak",
        bio = "Vinayaka Krishna Gokak (1909–1992) was a poet, novelist, and educator who championed the Kannada language movement.",
        era = "1909–1992",
        awards = "Jnanpith 1990",
        famousWorks = listOf("Bharatiya Sindhu Rashmi", "Dyava Prithvi", "Samudra Geethe"),
        fullBio = "Gokak was born in Savanur. He led the Gokak agitation for making Kannada the medium of instruction. His epic poem 'Bharatiya Sindhu Rashmi' tracing Indian civilization won him the Jnanpith Award in 1990. He was also an accomplished English-language writer."
    ),
    Poet(
        name = "U. R. Ananthamurthy",
        bio = "Udupi Rajagopalacharya Ananthamurthy (1932–2014) was a towering figure of Navya literary movement in Kannada.",
        era = "1932–2014",
        awards = "Jnanpith 1994",
        famousWorks = listOf("Samskara", "Bharathipura", "Avasthe", "Suryana Kudure"),
        fullBio = "Ananthamurthy was born in Melige, Shimoga. His novel 'Samskara' (1965) challenged orthodox Brahminical practices and became a landmark in Indian literature. He received the Jnanpith Award in 1994 and was nominated for the Nobel Prize in Literature."
    ),
    Poet(
        name = "Girish Karnad",
        bio = "Girish Raghunath Karnad (1938–2019) was a celebrated playwright, actor, and film director who modernized Indian theater.",
        era = "1938–2019",
        awards = "Jnanpith 1998",
        famousWorks = listOf("Yayati", "Tughlaq", "Hayavadana", "Nagamandala", "Taledanda"),
        fullBio = "Karnad was born in Matheran but grew up in Karnataka. His plays drew from mythology, history, and folklore to address contemporary social issues. 'Tughlaq' remains one of the most performed Indian plays. He received the Jnanpith Award in 1998 and the Padma Bhushan."
    ),
    Poet(
        name = "Chandrashekhara Kambara",
        bio = "Chandrashekhara Kambara (born 1937) is a poet, playwright, and folklorist known for his vivid use of North Karnataka dialect.",
        era = "Born 1937",
        awards = "Jnanpith 2010",
        famousWorks = listOf("Jokumaraswamy", "Karanth Siri Sampige", "Shiva Rale Siddharameshwara"),
        fullBio = "Kambara was born in Ghodageri, Belgaum. He founded the Kannada University at Hampi. His plays blend folk traditions with modern themes. 'Jokumaraswamy' is considered his masterwork. He received the Jnanpith Award in 2010 and has been a major force in preserving Karnataka's folk heritage."
    ),
    Poet(
        name = "Basavanna",
        bio = "Basavanna (1134–1196) was a 12th-century philosopher, statesman, and social reformer who pioneered the Vachana literary movement.",
        era = "1134–1196",
        awards = "Vachana Pioneer",
        famousWorks = listOf("Vachanas (prose-poems)", "Kayakave Kailasa", "Dasoha philosophy"),
        fullBio = "Basavanna served as the prime minister of the Kalachuri kingdom. He established the Anubhava Mantapa, one of the earliest parliaments, where people of all castes discussed philosophy. His Vachanas (free-verse prose-poems) challenged caste inequality and remain foundational texts of Kannada literature."
    )
)