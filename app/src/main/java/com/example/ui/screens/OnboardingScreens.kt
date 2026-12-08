package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.UdyapCrimson

// =========================================================================
// SCREENS 2 & 3: Streamlined 2-Slide Intro Flow (Matching 2.png & 3.png)
// =========================================================================
@Composable
fun OnboardingScreen(
    pageIndex: Int, // 2: Welcome to UDYAP, 3: Pastel Ecosystem Cards + Let's Go
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (pageIndex == 2) {
        WelcomeIntroScreen(onNext = onNext, modifier = modifier)
    } else {
        EcosystemIntroScreen(onLetsGo = onNext, modifier = modifier)
    }
}

// =========================================================================
// SCREEN 2: Centered Welcome Screen (Exact Layout of 2.png)
// =========================================================================
@Composable
private fun WelcomeIntroScreen(
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .clickable { onNext() }
            .padding(horizontal = 32.dp)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .offset(y = (-16).dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ConnectedUsersNetworkGraphic(size = 128.dp)

            Spacer(modifier = Modifier.height(26.dp))

            Text(
                text = "Welcome to UDYAP",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                fontSize = 23.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "One platform to learn, grow, and\ndiscover opportunities.",
                style = MaterialTheme.typography.bodyLarge,
                color = TextMuted,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center
            )
        }

        // Bottom indicator + crisp Next pill
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(22.dp)
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(UdyapCrimson)
                )
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE5E7EB))
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                modifier = Modifier
                    .width(168.dp)
                    .height(48.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .testTag("onboarding_next_button")
                    .clickable { onNext() },
                shape = RoundedCornerShape(28.dp),
                color = UdyapCrimson
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "Get Started",
                        color = PureWhite,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

// =========================================================================
// SCREEN 3: Dual Pastel Cards + "Let's Go" (Exact Layout of 3.png)
// =========================================================================
@Composable
private fun EcosystemIntroScreen(
    onLetsGo: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .offset(y = (-24).dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // Card 1: Soft Peach Verified Documents Card + Chart & Blue Folder Accents
            Box(modifier = Modifier.fillMaxWidth()) {
                // Decorative mini chart card peeking top-right behind peach card
                MiniChartAccentGraphic(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = (-8).dp, y = (-26).dp)
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.88f)
                        .align(Alignment.CenterStart),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFFFDE6D4)
                ) {
                    Text(
                        text = "UDYAP enables secure digital access to verified documents, subject to applicable laws and regulations.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF1F2937),
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(
                            start = 22.dp,
                            end = 26.dp,
                            top = 24.dp,
                            bottom = 26.dp
                        )
                    )
                }

                // Blue Document Folder badge peeking bottom-right
                VerifiedFolderAccentGraphic(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-2).dp, y = 16.dp)
                )
            }

            // Card 2: Soft Mint Student Ecosystem Card + Pink Laptop & Growth Badge
            Box(modifier = Modifier.fillMaxWidth()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.88f)
                        .align(Alignment.CenterEnd),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFFE3FCEF)
                ) {
                    Text(
                        text = "UDYAP brings education, opportunities, career guidance, scholarships, and essential student services together in one digital ecosystem.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF1F2937),
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(
                            start = 26.dp,
                            end = 22.dp,
                            top = 24.dp,
                            bottom = 28.dp
                        )
                    )
                }

                // Pink Laptop + Mini Graph badge peeking bottom-left
                StudentLaptopAccentGraphic(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = 4.dp, y = 18.dp)
                )
            }
        }

        // Bottom indicator + Centered Crimson "Let's Go" Pill Button
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE5E7EB))
                )
                Box(
                    modifier = Modifier
                        .width(22.dp)
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(UdyapCrimson)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                modifier = Modifier
                    .width(184.dp)
                    .height(50.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .testTag("onboarding_lets_go_button")
                    .clickable { onLetsGo() },
                shape = RoundedCornerShape(28.dp),
                color = UdyapCrimson
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "Let's Go",
                        color = PureWhite,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.5.sp
                    )
                }
            }
        }
    }
}

// =========================================================================
// CRISP VECTOR GRAPHICS FOR SCREENS 2 & 3
// =========================================================================

@Composable
private fun ConnectedUsersNetworkGraphic(size: Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val crimson = Color(0xFFF21147)
        val softPink = Color(0xFFFDE2E9)
        val midPink = Color(0xFFFB7185)

        // Subtle connecting network ring
        drawCircle(
            color = softPink,
            radius = w * 0.42f,
            center = Offset(w * 0.5f, h * 0.52f),
            style = Stroke(width = 2.5.dp.toPx())
        )

        // Connecting lines between 3 nodes
        val topCenter = Offset(w * 0.50f, h * 0.25f)
        val leftCenter = Offset(w * 0.24f, h * 0.68f)
        val rightCenter = Offset(w * 0.76f, h * 0.68f)

        drawLine(
            color = midPink.copy(alpha = 0.55f),
            start = topCenter,
            end = leftCenter,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = midPink.copy(alpha = 0.55f),
            start = topCenter,
            end = rightCenter,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = midPink.copy(alpha = 0.55f),
            start = leftCenter,
            end = rightCenter,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )

        fun drawUserNode(center: Offset, radius: Float, badgeBg: Color, fg: Color) {
            drawCircle(color = badgeBg, radius = radius, center = center)
            // Head
            drawCircle(
                color = fg,
                radius = radius * 0.28f,
                center = Offset(center.x, center.y - radius * 0.20f)
            )
            // Shoulders arc
            val shoulders = Path().apply {
                moveTo(center.x - radius * 0.48f, center.y + radius * 0.46f)
                cubicTo(
                    center.x - radius * 0.42f, center.y + radius * 0.14f,
                    center.x + radius * 0.42f, center.y + radius * 0.14f,
                    center.x + radius * 0.48f, center.y + radius * 0.46f
                )
                close()
            }
            drawPath(shoulders, color = fg)
        }

        drawUserNode(topCenter, w * 0.20f, crimson, PureWhite)
        drawUserNode(leftCenter, w * 0.17f, softPink, crimson)
        drawUserNode(rightCenter, w * 0.17f, softPink, crimson)
    }
}

@Composable
private fun MiniChartAccentGraphic(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.size(width = 72.dp, height = 50.dp),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFFFF5F7),
        shadowElevation = 2.dp
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
            val w = size.width
            val h = size.height
            val bars = listOf(0.45f, 0.72f, 0.58f, 0.92f)
            val barWidth = w / (bars.size * 1.8f)
            bars.forEachIndexed { idx, ratio ->
                val x = idx * (barWidth * 1.75f) + 2f
                val barH = h * ratio
                drawRoundRect(
                    color = if (idx == 3) Color(0xFFF21147) else Color(0xFFFDA4AF),
                    topLeft = Offset(x, h - barH),
                    size = Size(barWidth, barH),
                    cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                )
            }
        }
    }
}

@Composable
private fun VerifiedFolderAccentGraphic(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.size(56.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFE0F2FE),
        shadowElevation = 3.dp
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            val w = size.width
            val h = size.height
            // Folder tab + body
            drawRoundRect(
                color = Color(0xFF0284C7),
                topLeft = Offset(0f, h * 0.10f),
                size = Size(w * 0.48f, h * 0.28f),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
            )
            drawRoundRect(
                color = Color(0xFF0EA5E9),
                topLeft = Offset(0f, h * 0.24f),
                size = Size(w, h * 0.68f),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            // White checkmark inside folder
            val check = Path().apply {
                moveTo(w * 0.30f, h * 0.58f)
                lineTo(w * 0.45f, h * 0.72f)
                lineTo(w * 0.72f, h * 0.44f)
            }
            drawPath(
                path = check,
                color = PureWhite,
                style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun StudentLaptopAccentGraphic(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.size(58.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFFCE7F3),
        shadowElevation = 3.dp
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(11.dp)) {
            val w = size.width
            val h = size.height
            // Laptop screen
            drawRoundRect(
                color = Color(0xFFF21147),
                topLeft = Offset(w * 0.10f, h * 0.14f),
                size = Size(w * 0.80f, h * 0.56f),
                cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx())
            )
            // Screen inner glow line (trend chart)
            val graph = Path().apply {
                moveTo(w * 0.24f, h * 0.52f)
                lineTo(w * 0.42f, h * 0.36f)
                lineTo(w * 0.58f, h * 0.46f)
                lineTo(w * 0.76f, h * 0.28f)
            }
            drawPath(
                path = graph,
                color = PureWhite,
                style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
            )
            // Laptop base
            drawRoundRect(
                color = Color(0xFFBE123C),
                topLeft = Offset(0f, h * 0.74f),
                size = Size(w, h * 0.14f),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
            )
        }
    }
}
