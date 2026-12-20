package com.characterai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF0B0B0D)
private val Panel = Color(0xFF171719)
private val Gold = Color(0xFFD6AD55)
private val Muted = Color(0xFFAAA6A0)
private val White = Color(0xFFF7F3EA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CharacterAIApp() }
    }
}

data class Character(val name: String, val emoji: String, val description: String)

@Composable
fun CharacterAIApp() {
    val characters = listOf(
        Character("Dog", "🐶", "Playful"),
        Character("Cat", "🐱", "Cute"),
        Character("Panda", "🐼", "Funny"),
        Character("Fox", "🦊", "Wild"),
        Character("Lion", "🦁", "Bold"),
        Character("Rabbit", "🐰", "Sweet")
    )
    var selected by remember { mutableStateOf("Dog") }
    var videoName by remember { mutableStateOf<String?>(null) }
    var showInfo by remember { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        videoName = uri?.lastPathSegment?.substringAfterLast('/') ?: if (uri != null) "Video selected" else null
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Black,
            surface = Panel,
            primary = Gold,
            onPrimary = Black,
            onBackground = White,
            onSurface = White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Black) {
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).background(
                            Brush.linearGradient(listOf(Gold, Color(0xFF8E6725))),
                            RoundedCornerShape(14.dp)
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("C", color = Black, fontSize = 27.sp, fontWeight = FontWeight.Black)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("CHARACTER AI", color = White, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                        Text("TRANSFORM YOUR REALITY", color = Gold, fontSize = 9.sp, letterSpacing = 2.sp)
                    }
                    Spacer(Modifier.weight(1f))
                    Text("BETA", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.background(Color(0xFF302515), CircleShape).padding(horizontal = 12.dp, vertical = 7.dp))
                }

                Spacer(Modifier.height(28.dp))
                Text("Make every character", color = White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Text("come to life.", color = Gold, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Turn people into animals while keeping the original motion.", color = Muted, fontSize = 13.sp, lineHeight = 19.sp)

                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Gold, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("YOUR VIDEO", color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                }
                Spacer(Modifier.height(10.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth().height(142.dp).clickable { picker.launch("video/*") },
                    color = Panel,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, if (videoName == null) Color(0xFF4A3A20) else Gold)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Icon(Icons.Default.CloudUpload, contentDescription = null, tint = Gold, modifier = Modifier.size(32.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(videoName ?: "Upload a video", color = White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(if (videoName == null) "Tap to choose from your gallery · MP4 / MOV" else "Tap to change video", color = Muted, fontSize = 10.sp)
                    }
                }

                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Gold, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("CHOOSE YOUR CHARACTER", color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.height(174.dp),
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                    verticalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    items(characters) { character ->
                        val active = selected == character.name
                        Surface(
                            modifier = Modifier.fillMaxWidth().height(78.dp).clickable { selected = character.name },
                            shape = RoundedCornerShape(15.dp),
                            color = if (active) Color(0xFF302515) else Panel,
                            border = BorderStroke(1.dp, if (active) Gold else Color(0xFF29292C))
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                Text(character.emoji, fontSize = 25.sp)
                                Text(character.name, color = if (active) Gold else White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
                Button(
                    onClick = { showInfo = true },
                    enabled = videoName != null,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = Black,
                        disabledContainerColor = Color(0xFF39332A),
                        disabledContentColor = Color(0xFF8B8170)
                    )
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(7.dp))
                    Text("GENERATE VIDEO", fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    "AI generation will be connected in the next development phase.",
                    color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }

    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            containerColor = Panel,
            title = { Text("Coming in Phase 2", color = Gold) },
            text = { Text("Your video and character selection are ready. Next we will connect the AI video generation engine.", color = White) },
            confirmButton = {
                TextButton(onClick = { showInfo = false }) { Text("Got it", color = Gold) }
            }
        )
    }
}
