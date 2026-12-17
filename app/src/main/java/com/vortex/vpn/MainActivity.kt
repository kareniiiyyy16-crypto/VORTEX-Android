package com.vortex.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF08090D)
private val SurfaceDark = Color(0xFF11131B)
private val Purple = Color(0xFF9B5CFF)
private val Blue = Color(0xFF42C8FF)
private val Orange = Color(0xFFFF783D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VortexApp() }
    }
}

@Composable
fun VortexApp() {
    var page by remember { mutableStateOf("HOME") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            secondary = Blue,
            background = Background,
            surface = SurfaceDark
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    val pages = listOf(
                        "HOME", "CONFIGS", "SUBS", "STATS", "SETTINGS"
                    )
                    val symbols = listOf("⌂", "◇", "⇄", "▥", "⚙")
                    pages.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = { Text(symbols[index], fontSize = 21.sp) },
                            label = { Text(item, fontSize = 9.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Blue,
                                selectedTextColor = Blue,
                                indicatorColor = Color(0xFF292039),
                                unselectedTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (page) {
                    "HOME" -> HomeScreen()
                    "CONFIGS" -> PlaceholderPage("CONFIGURATIONS", "Your imported servers will appear here.")
                    "SUBS" -> PlaceholderPage("SUBSCRIPTIONS", "Manage your subscription links here.")
                    "STATS" -> PlaceholderPage("STATISTICS", "Traffic statistics will appear here.")
                    else -> PlaceholderPage("SETTINGS", "VORTEX application settings.")
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF171025), Background, Background)
                )
            )
            .padding(horizontal = 22.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))
        Text(
            "VORTEX",
            fontSize = 30.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 7.sp,
            color = Color.White
        )
        Text(
            "NEXT GENERATION VPN",
            fontSize = 10.sp,
            letterSpacing = 3.sp,
            color = Purple
        )

        Spacer(Modifier.height(28.dp))
        VortexOrb()
        Spacer(Modifier.height(18.dp))

        Text(
            "DISCONNECTED",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Orange
        )
        Text(
            "No VPN engine connected",
            fontSize = 12.sp,
            color = Color.LightGray
        )

        Spacer(Modifier.height(30.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(SurfaceDark)
                .padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Metric("DOWNLOAD", "—")
            Metric("UPLOAD", "—")
            Metric("LATENCY", "—")
        }

        Spacer(Modifier.height(18.dp))
        Text("No server selected", color = Color.Gray, fontSize = 13.sp)
        Spacer(Modifier.weight(1f))
        Text(
            "VORTEX  •  VERSION 1.0",
            color = Color.DarkGray,
            fontSize = 10.sp,
            letterSpacing = 2.sp
        )
    }
}

@Composable
fun VortexOrb() {
    val transition = rememberInfiniteTransition(label = "vortex")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    Canvas(Modifier.size(224.dp)) {
        val c = center
        val r = size.minDimension * 0.34f

        drawCircle(
            brush = Brush.radialGradient(
                listOf(
                    Purple.copy(alpha = 0.65f),
                    Color(0xFF252044),
                    Background
                ),
                center = c,
                radius = r * 2.1f
            ),
            radius = r * 2.1f,
            center = c
        )

        drawCircle(
            color = Blue.copy(alpha = 0.55f),
            radius = r * 1.35f,
            center = c,
            style = Stroke(width = 2.dp.toPx())
        )

        rotate(rotation, c) {
            drawArc(
                brush = Brush.sweepGradient(
                    listOf(Purple, Blue, Orange, Purple)
                ),
                startAngle = 15f,
                sweepAngle = 290f,
                useCenter = false,
                topLeft = Offset(c.x - r, c.y - r),
                size = androidx.compose.ui.geometry.Size(r * 2, r * 2),
                style = Stroke(width = 9.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color.White.copy(alpha = 0.48f), Purple.copy(alpha = 0.12f), Color.Transparent),
                center = Offset(c.x - r * 0.35f, c.y - r * 0.4f),
                radius = r * 1.3f
            ),
            radius = r,
            center = c
        )
    }
}

@Composable
fun Metric(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.Gray, fontSize = 9.sp)
        Spacer(Modifier.height(6.dp))
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun PlaceholderPage(title: String, description: String) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Blue, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(description, color = Color.LightGray, fontSize = 13.sp)
    }
}
