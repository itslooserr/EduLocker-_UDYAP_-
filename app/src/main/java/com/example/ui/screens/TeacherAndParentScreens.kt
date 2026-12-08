package com.example.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.OdishaMagenta
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.UdyapCrimson
import com.example.ui.theme.UdyapPeachSoft
import com.example.ui.theme.UdyapVerifiedOrange
import com.example.ui.viewmodel.EduLockerViewModel
import java.io.File

// =========================================================================
// SCREEN 40: Teacher Profile — Supports Unlocked (11.png) & Locked (12.png)
// =========================================================================
@Composable
fun TeacherProfileScreen(
    viewModel: EduLockerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val customAssets by viewModel.customProfileAssets.collectAsState()

    var showPhotoDialog by remember { mutableStateOf(false) }
    var showBannerDialog by remember { mutableStateOf(false) }
    // Toggle between Connected/Unlocked (11.png) and Locked (12.png) faculty view
    var isInTouch by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableStateOf("About") }

    val teacherName = if (isInTouch) "M. Satyanarayan Mendeli" else "Sushree Adyasha Mohanty"
    val teacherSubject = if (isInTouch) "PGT Logic" else "PGT Physics"
    val teacherUdyapId = if (isInTouch) "ODIST-KMDPLBM-MSN004" else "ODIST-KMDPLBM-SAB01"
    val teacherUserId = if (isInTouch) "01009912" else "445629881"

    val teacherPhotoUri = customAssets["avatar_teacher"]
    val teacherBannerUri = customAssets["banner_teacher"]

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("avatar_teacher", uri)
            Toast.makeText(context, "Teacher photo updated!", Toast.LENGTH_SHORT).show()
        }
    }

    val bannerPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("banner_teacher", uri)
            Toast.makeText(context, "Teacher banner updated!", Toast.LENGTH_SHORT).show()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // 1. TOP HERO BANNER + BACK BUTTON + OVERLAPPING CIRCULAR AVATAR (11.png & 12.png)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(206.dp)
            ) {
                if (!teacherBannerUri.isNullOrEmpty() && File(teacherBannerUri).exists()) {
                    AsyncImage(
                        model = File(teacherBannerUri),
                        contentDescription = "Teacher Banner",
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true },
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(id = R.drawable.udyap_red_banner),
                        contentDescription = "Default UDYAP Teacher Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true }
                    )
                }

                // Back Button top-left
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(top = 12.dp, start = 16.dp)
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(PureWhite.copy(alpha = 0.92f))
                        .testTag("teacher_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextDark,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Subtle Privacy View Switch pill top-right so user can preview both 11.png (Unlocked) & 12.png (Locked)
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(top = 14.dp, end = 16.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { isInTouch = !isInTouch },
                    shape = RoundedCornerShape(20.dp),
                    color = PureWhite.copy(alpha = 0.92f)
                ) {
                    Text(
                        text = if (isInTouch) "Switch Faculty" else "Unlock View",
                        color = TextDark,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                // Overlapping Circular Teacher Photo on bottom-left
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 20.dp)
                        .offset(y = 38.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(84.dp)
                            .clip(CircleShape)
                            .border(3.5.dp, PureWhite, CircleShape)
                            .background(UdyapPeachSoft)
                            .clickable { showPhotoDialog = true },
                        contentAlignment = Alignment.Center
                    ) {
                        if (!teacherPhotoUri.isNullOrEmpty() && File(teacherPhotoUri).exists()) {
                            AsyncImage(
                                model = File(teacherPhotoUri),
                                contentDescription = "Teacher Photo",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.udyap_red_banner),
                                contentDescription = "Default UDYAP Teacher Avatar",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // 2. TEACHER IDENTITY DETAILS (11.png & 12.png)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = teacherName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextDark,
                        fontSize = 20.sp
                    )
                    Icon(
                        imageVector = Icons.Filled.VerifiedUser,
                        contentDescription = "Verified",
                        tint = Color(0xFF4B4B4B),
                        modifier = Modifier.size(17.dp)
                    )
                    Text(
                        text = "Verified",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                // School Name & Orange Verified AOR Badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Govt. Higher Secondary School",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF3F3F46),
                        fontSize = 13.5.sp
                    )
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(UdyapVerifiedOrange),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = "School Verified",
                            tint = PureWhite,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                    Text(
                        text = "AOR 56",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                        fontSize = 11.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = teacherSubject,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "UDYAP ID: $teacherUdyapId",
                        fontWeight = FontWeight.Medium,
                        color = TextDark,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "User ID: $teacherUserId",
                        fontWeight = FontWeight.Medium,
                        color = TextDark,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Action Row: Crimson "Get in Touch" + Soft Peach Share Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .testTag("teacher_get_in_touch_button")
                            .clickable {
                                if (!isInTouch) {
                                    isInTouch = true
                                    Toast.makeText(context, "Connected with $teacherName!", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.activeChatContact.value = teacherName
                                    viewModel.navigateToPage(13)
                                }
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = UdyapCrimson
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Get in Touch",
                                color = PureWhite,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(UdyapPeachSoft)
                            .clickable {
                                Toast.makeText(context, "$teacherName profile link copied", Toast.LENGTH_SHORT).show()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Share",
                            tint = TextDark,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Clean Social Circles Row (11.png & 12.png — soft peach badges)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SocialCircleBadge("in")
                    SocialCircleBadge("🦉")
                }

                Spacer(modifier = Modifier.height(22.dp))

                if (isInTouch) {
                    // UNLOCKED STATE (11.png): Underline Tabs Galary | Portfolio | About
                    val tabs = listOf("Galary", "Portfolio", "About")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        tabs.forEach { tab ->
                            val isSelected = selectedTab == tab
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedTab = tab },
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = tab,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) TextDark else TextMuted,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(vertical = 10.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.7f)
                                        .height(2.5.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(if (isSelected) UdyapCrimson else Color.Transparent)
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)

                    Spacer(modifier = Modifier.height(14.dp))

                    when (selectedTab) {
                        "About" -> {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFF2EFE9)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    TeacherAboutLine("Name : $teacherName")
                                    TeacherAboutLine("Designation : $teacherSubject")
                                    TeacherAboutLine("Institution : Govt. Higher Secondary School")
                                    TeacherAboutLine("S/D. of : R. K. Mendeli")
                                    TeacherAboutLine("D.O.B : 18 . 05 . 1984")
                                    TeacherAboutLine("Blood Group : O +ve")
                                    TeacherAboutLine("Address : Phulbani, Kandhamal, Odisha")
                                    TeacherAboutLine("Pin Code : 762001")
                                    TeacherAboutLine("Experience : 12+ Years Teaching")
                                    TeacherAboutLine("eKYC Status : Verified")
                                }
                            }
                        }

                        "Galary" -> {
                            val tiles = listOf(
                                Color(0xFFFFF1F2) to "Logic Seminar",
                                Color(0xFFFBCFE8) to "Class 12 Batch",
                                Color(0xFFFFE4CC) to "Debate Panel",
                                Color(0xFFFDE6D4) to "Board Prep",
                                Color(0xFFFEF3C7) to "Faculty Meet",
                                Color(0xFFE0F2FE) to "Study Notes"
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                tiles.chunked(3).forEach { row ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        row.forEach { (bg, label) ->
                                            Surface(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .aspectRatio(0.95f),
                                                shape = RoundedCornerShape(10.dp),
                                                color = bg
                                            ) {
                                                Box(
                                                    modifier = Modifier.fillMaxSize().padding(8.dp),
                                                    contentAlignment = Alignment.BottomStart
                                                ) {
                                                    Text(label, fontSize = 10.5.sp, color = Color(0xFF52525B), fontWeight = FontWeight.Medium)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        "Portfolio" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                TeacherPortfolioCard(
                                    title = "Odisha State Best Educator Award",
                                    subtitle = "Recognized by Higher Secondary Education Dept • 2024",
                                    bg = Color(0xFFFFF1F2)
                                )
                                TeacherPortfolioCard(
                                    title = "Author: Foundations of Deductive Logic",
                                    subtitle = "CHSE Class 11 & 12 Reference Handbook",
                                    bg = Color(0xFFE3FCEF)
                                )
                                TeacherPortfolioCard(
                                    title = "District Olympiad Chief Mentor",
                                    subtitle = "Mentored 120+ state scholarship & merit rankers",
                                    bg = Color(0xFFFDE6D4)
                                )
                            }
                        }
                    }
                } else {
                    // LOCKED STATE (12.png)
                    Spacer(modifier = Modifier.height(36.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BigLockGraphic()
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Cant see any information until\nyoure in touch..",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted,
                            fontSize = 13.5.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }

        // Photo Dialog
        if (showPhotoDialog) {
            AssetChooserDialog(
                title = "Teacher Profile Photo",
                subtitle = "Upload or change teacher's photo from gallery",
                onUpload = {
                    showPhotoDialog = false
                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                onRemove = if (!teacherPhotoUri.isNullOrEmpty()) {
                    {
                        viewModel.removeProfileAsset("avatar_teacher")
                        showPhotoDialog = false
                    }
                } else null,
                onDismiss = { showPhotoDialog = false }
            )
        }

        // Banner Dialog
        if (showBannerDialog) {
            AssetChooserDialog(
                title = "Teacher Profile Banner",
                subtitle = "Upload or change cover banner from gallery",
                onUpload = {
                    showBannerDialog = false
                    bannerPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                onRemove = if (!teacherBannerUri.isNullOrEmpty()) {
                    {
                        viewModel.removeProfileAsset("banner_teacher")
                        showBannerDialog = false
                    }
                } else null,
                onDismiss = { showBannerDialog = false }
            )
        }
    }
}

@Composable
private fun TeacherAboutLine(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xFF475569),
        fontSize = 13.sp
    )
}

@Composable
private fun TeacherPortfolioCard(title: String, subtitle: String, bg: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = bg
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(3.dp))
            Text(subtitle, color = Color(0xFF52525B), fontSize = 12.5.sp)
        }
    }
}

// =========================================================================
// SCREEN 41: Parent Profile (Refined Match of 13.png on Pure White)
// =========================================================================
@Composable
fun ParentProfileScreen(
    viewModel: EduLockerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val customAssets by viewModel.customProfileAssets.collectAsState()

    var showPhotoDialog by remember { mutableStateOf(false) }
    var showBannerDialog by remember { mutableStateOf(false) }

    val parentPhotoUri = customAssets["avatar_parent"]
    val parentBannerUri = customAssets["banner_parent"]

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("avatar_parent", uri)
            Toast.makeText(context, "Parent photo updated!", Toast.LENGTH_SHORT).show()
        }
    }

    val bannerPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("banner_parent", uri)
            Toast.makeText(context, "Parent banner updated!", Toast.LENGTH_SHORT).show()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // 1. TOP HERO BANNER + BACK BUTTON + OVERLAPPING AVATAR (13.png)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(206.dp)
            ) {
                if (!parentBannerUri.isNullOrEmpty() && File(parentBannerUri).exists()) {
                    AsyncImage(
                        model = File(parentBannerUri),
                        contentDescription = "Parent Banner",
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true },
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(id = R.drawable.udyap_red_banner),
                        contentDescription = "Default UDYAP Parent Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true }
                    )
                }

                // Back Button top-left
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(top = 12.dp, start = 16.dp)
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(PureWhite.copy(alpha = 0.92f))
                        .testTag("parent_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextDark,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Overlapping Circular Parent Photo on bottom-left
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 20.dp)
                        .offset(y = 38.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(84.dp)
                            .clip(CircleShape)
                            .border(3.5.dp, PureWhite, CircleShape)
                            .background(UdyapPeachSoft)
                            .clickable { showPhotoDialog = true },
                        contentAlignment = Alignment.Center
                    ) {
                        if (!parentPhotoUri.isNullOrEmpty() && File(parentPhotoUri).exists()) {
                            AsyncImage(
                                model = File(parentPhotoUri),
                                contentDescription = "Parent Photo",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.udyap_red_banner),
                                contentDescription = "Default UDYAP Parent Avatar",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // 2. PARENT IDENTITY DETAILS (13.png)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Sachidananda Nayak",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextDark,
                        fontSize = 20.sp
                    )
                    Icon(
                        imageVector = Icons.Filled.VerifiedUser,
                        contentDescription = "Verified",
                        tint = Color(0xFF4B4B4B),
                        modifier = Modifier.size(17.dp)
                    )
                    Text(
                        text = "Verified",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Kasidevi Treding Co. | Accountant",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF52525B),
                    fontSize = 13.5.sp
                )
                Text(
                    text = "Ex- UltraTech | Sales manager",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted,
                    fontSize = 13.5.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "UDYAP ID: ODIST-KMDPLBM-SCHNO21",
                        fontWeight = FontWeight.Medium,
                        color = TextDark,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "User ID: 66756664",
                        fontWeight = FontWeight.Medium,
                        color = TextDark,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Action Row: Crimson "Get in Touch" + Soft Peach Share (13.png)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .testTag("parent_get_in_touch_button")
                            .clickable {
                                viewModel.activeChatContact.value = "Sachidananda Nayak"
                                viewModel.navigateToPage(13)
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = UdyapCrimson
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Get in Touch",
                                color = PureWhite,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(UdyapPeachSoft)
                            .clickable {
                                Toast.makeText(context, "Parent profile link copied", Toast.LENGTH_SHORT).show()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Share",
                            tint = TextDark,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Single soft peach "in" social circle (13.png)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SocialCircleBadge("in")
                }

                Spacer(modifier = Modifier.height(54.dp))

                // Centered Lock Graphic + Prompt (13.png)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BigLockGraphic()
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Cant see any information until\nyoure in touch..",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted,
                        fontSize = 13.5.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))
            }
        }

        // Photo Dialog
        if (showPhotoDialog) {
            AssetChooserDialog(
                title = "Parent Profile Photo",
                subtitle = "Upload or change parent's photo from gallery",
                onUpload = {
                    showPhotoDialog = false
                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                onRemove = if (!parentPhotoUri.isNullOrEmpty()) {
                    {
                        viewModel.removeProfileAsset("avatar_parent")
                        showPhotoDialog = false
                    }
                } else null,
                onDismiss = { showPhotoDialog = false }
            )
        }

        // Banner Dialog
        if (showBannerDialog) {
            AssetChooserDialog(
                title = "Parent Profile Banner",
                subtitle = "Upload or change cover banner from gallery",
                onUpload = {
                    showBannerDialog = false
                    bannerPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                onRemove = if (!parentBannerUri.isNullOrEmpty()) {
                    {
                        viewModel.removeProfileAsset("banner_parent")
                        showBannerDialog = false
                    }
                } else null,
                onDismiss = { showBannerDialog = false }
            )
        }
    }
}

// -----------------------------------------------------------
// SHARED CANVASES & BADGES FOR TEACHER AND PARENT PROFILES
// -----------------------------------------------------------

@Composable
fun BlackboardCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawRect(color = Color(0xFF1E293B))
        val chalkColor = Color.White.copy(alpha = 0.50f)
        val chalkStroke = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
        drawArc(
            color = chalkColor.copy(alpha = 0.3f),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.45f, h * 0.10f),
            size = Size(w * 0.35f, h * 0.55f),
            style = chalkStroke
        )
        drawLine(
            color = chalkColor.copy(alpha = 0.35f),
            start = Offset(0f, h * 0.65f),
            end = Offset(w, h * 0.65f),
            strokeWidth = 1.2.dp.toPx()
        )
    }
}

@Composable
fun SandDunesBannerCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF5D4037), Color(0xFF8D6E63), Color(0xFFD7CCC8))
            )
        )
        val dunePath = Path().apply {
            moveTo(0f, h * 0.2f)
            cubicTo(w * 0.4f, h * 0.5f, w * 0.7f, h * 0.1f, w, h * 0.35f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(path = dunePath, color = Color(0xFF4E342E).copy(alpha = 0.35f))
    }
}

@Composable
fun TeacherAvatarCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawRect(color = Color(0xFF1E293B))
        drawCircle(color = Color(0xFF0F172A), radius = w * 0.28f, center = Offset(w * 0.5f, h * 0.38f))
        drawCircle(color = Color(0xFFF1F5F9), radius = w * 0.22f, center = Offset(w * 0.5f, h * 0.42f))
    }
}

@Composable
fun ParentAvatarCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawRect(color = Color(0xFF3E2723))
        drawCircle(color = Color(0xFF212121), radius = w * 0.26f, center = Offset(w * 0.5f, h * 0.38f))
        drawCircle(color = Color(0xFFFFCCBC), radius = w * 0.22f, center = Offset(w * 0.5f, h * 0.42f))
    }
}

@Composable
fun SchoolMiniCrest(size: androidx.compose.ui.unit.Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(UdyapPeachSoft)
            .border(1.dp, OdishaMagenta, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("🏛️", fontSize = 11.sp)
    }
}

@Composable
fun SocialCircleBadge(label: String) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(UdyapPeachSoft),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.5.sp,
            color = TextDark
        )
    }
}

@Composable
fun BigLockGraphic() {
    Canvas(modifier = Modifier.size(64.dp)) {
        val darkColor = Color(0xFF64748B)
        val w = size.width
        val h = size.height

        drawArc(
            color = darkColor,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.26f, h * 0.10f),
            size = Size(w * 0.48f, h * 0.48f),
            style = Stroke(width = 4.5.dp.toPx())
        )
        drawRoundRect(
            color = darkColor,
            topLeft = Offset(w * 0.16f, h * 0.40f),
            size = Size(w * 0.68f, h * 0.52f),
            cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
        )
        drawCircle(
            color = PureWhite,
            radius = 3.8.dp.toPx(),
            center = Offset(w * 0.50f, h * 0.60f)
        )
        val keyholePath = Path().apply {
            moveTo(w * 0.46f, h * 0.60f)
            lineTo(w * 0.54f, h * 0.60f)
            lineTo(w * 0.52f, h * 0.76f)
            lineTo(w * 0.48f, h * 0.76f)
            close()
        }
        drawPath(keyholePath, color = PureWhite)
    }
}

@Composable
private fun AssetChooserDialog(
    title: String,
    subtitle: String,
    onUpload: () -> Unit,
    onRemove: (() -> Unit)? = null,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 17.sp)
                Text(subtitle, fontSize = 11.5.sp, color = TextMuted, modifier = Modifier.padding(top = 4.dp, bottom = 16.dp))

                Button(
                    onClick = onUpload,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = UdyapCrimson)
                ) {
                    Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = PureWhite, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Upload from Photos / Gallery", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                }

                if (onRemove != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onRemove,
                        modifier = Modifier.fillMaxWidth().height(44.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Delete, contentDescription = null, tint = UdyapCrimson, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Remove Custom Image", color = UdyapCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(44.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Cancel", color = TextDark, fontSize = 13.sp)
                }
            }
        }
    }
}
