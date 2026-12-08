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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.components.PostPhotoViewerData
import com.example.ui.components.PostPhotoViewerModal
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.UdyapCrimson
import com.example.ui.theme.UdyapPeachSoft
import com.example.ui.theme.UdyapVerifiedOrange
import com.example.ui.viewmodel.EduLockerViewModel
import java.io.File

// =========================================================================
// SCREEN 42: School & College Profile (Refined Match of 10.png on Pure White)
// =========================================================================
@Composable
fun SchoolDetailScreen(
    viewModel: EduLockerViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableStateOf("Galary") }
    var showEnquiryDialog by remember { mutableStateOf(false) }
    var enquiryMessage by remember { mutableStateOf("") }
    val context = LocalContext.current
    val customAssets by viewModel.customProfileAssets.collectAsState()
    val customImages by viewModel.customPostImages.collectAsState()
    val institution by viewModel.selectedInstitution.collectAsState()

    var showPhotoDialog by remember { mutableStateOf(false) }
    var showBannerDialog by remember { mutableStateOf(false) }
    var activeViewerData by remember { mutableStateOf<PostPhotoViewerData?>(null) }

    val schoolKey = "school_${institution.id}"
    val schoolLogoUri = customAssets["avatar_$schoolKey"] ?: customAssets["avatar_school"]
    val schoolBannerUri = customAssets["banner_$schoolKey"] ?: customAssets["banner_school"]

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("avatar_$schoolKey", uri)
            Toast.makeText(context, "${institution.name} emblem updated!", Toast.LENGTH_SHORT).show()
        }
    }

    val bannerPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.uploadProfileAsset("banner_$schoolKey", uri)
            Toast.makeText(context, "${institution.name} campus banner updated!", Toast.LENGTH_SHORT).show()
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
            // 1. TOP HERO BANNER + OVERLAPPING CIRCULAR SCHOOL EMBLEM (10.png)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
            ) {
                if (!schoolBannerUri.isNullOrEmpty() && File(schoolBannerUri).exists()) {
                    AsyncImage(
                        model = File(schoolBannerUri),
                        contentDescription = "School Banner",
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true },
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(id = R.drawable.udyap_red_banner),
                        contentDescription = "Default UDYAP School Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showBannerDialog = true }
                    )
                }

                // Back Button on top left
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(top = 12.dp, start = 16.dp)
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(PureWhite.copy(alpha = 0.92f))
                        .testTag("school_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextDark,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Overlapping Circular School Emblem Badge on bottom-left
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
                        if (!schoolLogoUri.isNullOrEmpty() && File(schoolLogoUri).exists()) {
                            AsyncImage(
                                model = File(schoolLogoUri),
                                contentDescription = "School Emblem",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.udyap_red_banner),
                                contentDescription = "Default UDYAP School Emblem",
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

            // 2. SCHOOL HEADER & ACTIONS (10.png)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = institution.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextDark,
                        fontSize = 20.sp,
                        lineHeight = 25.sp,
                        modifier = Modifier.weight(1f, fill = false)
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
                            contentDescription = "Verified",
                            tint = PureWhite,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                    Text(
                        text = institution.code.split("•").first().trim().ifEmpty { "AOR 56" },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = TextMuted,
                        fontSize = 11.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Location Pin
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = UdyapCrimson,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = institution.location,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        fontSize = 12.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Concise Description
                Text(
                    text = institution.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF52525B),
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // School ID
                Text(
                    text = "School ID: ${institution.code}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = TextDark,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Action Row: Crimson "Get in Touch" + Soft Peach "Enquiry Now" + Soft Peach Share
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1.1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .testTag("school_get_in_touch_button")
                            .clickable {
                                viewModel.activeChatContact.value = institution.name
                                viewModel.navigateToPage(13)
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = UdyapCrimson
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("Get in Touch", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .weight(1.1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .testTag("school_enquiry_button")
                            .clickable { showEnquiryDialog = true },
                        shape = RoundedCornerShape(12.dp),
                        color = UdyapPeachSoft
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("Enquiry Now", color = TextDark, fontWeight = FontWeight.SemiBold, fontSize = 13.5.sp)
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(UdyapPeachSoft)
                            .clickable {
                                Toast.makeText(context, "${institution.name} profile link copied", Toast.LENGTH_SHORT).show()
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

                // Clean Social Circles Row (10.png — soft peach badges, no cluttered heading)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SocialCircleBadge("in")
                    SocialCircleBadge("🦉")
                    SocialCircleBadge("un")
                }

                Spacer(modifier = Modifier.height(20.dp))

                // 3. CLEAN UNDERLINE INDICATOR TABS: Galary | Highlights | Details (10.png)
                val tabs = listOf("Galary", "Highlights", "Details")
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

                // 4. TAB CONTENT
                when (selectedTab) {
                    "Galary" -> {
                        val galleryItems = listOf(
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_1",
                                    title = "Staff & Principal Council",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "Academic Year 2026",
                                    description = "Faculty assembly & annual planning session in the main council chamber.",
                                    defaultGradient = listOf(Color(0xFFFFF1F2), Color(0xFFFFE4E6))
                                ),
                                Color(0xFFFFF1F2)
                            ),
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_2",
                                    title = "Morning Assembly",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "Daily 09:30 AM",
                                    description = "Full student cohort morning assembly with prayer and state anthem.",
                                    defaultGradient = listOf(Color(0xFFFBCFE8), Color(0xFFFCE7F3))
                                ),
                                Color(0xFFFBCFE8)
                            ),
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_3",
                                    title = "NCC Cadet Parade",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "Youth Wing",
                                    description = "NCC Army & Naval wings annual drill training and awards ceremony.",
                                    defaultGradient = listOf(Color(0xFFFFE4CC), Color(0xFFFFEDD5))
                                ),
                                Color(0xFFFFE4CC)
                            ),
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_4",
                                    title = "Republic Day Ceremony",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "National Event",
                                    description = "Flag hoisting ceremony celebrating Odisha state excellence and student honors.",
                                    defaultGradient = listOf(Color(0xFFFDE6D4), Color(0xFFFFF7ED))
                                ),
                                Color(0xFFFDE6D4)
                            ),
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_5",
                                    title = "Main Campus Gate",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "Main Entrance",
                                    description = "Grand entrance archway welcoming students, staff, and state guests.",
                                    defaultGradient = listOf(Color(0xFFFEF3C7), Color(0xFFFEF9C3))
                                ),
                                Color(0xFFFEF3C7)
                            ),
                            Pair(
                                PostPhotoViewerData(
                                    id = "${institution.id}_photo_6",
                                    title = "Science & STEM Lab",
                                    author = institution.name,
                                    authorHandle = "@${institution.id}",
                                    timestamp = "STEM Lab",
                                    description = "Advanced physics, chemistry and computer science laboratories.",
                                    defaultGradient = listOf(Color(0xFFE0F2FE), Color(0xFFF0F9FF))
                                ),
                                Color(0xFFE0F2FE)
                            )
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            galleryItems.chunked(3).forEach { rowItems ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    rowItems.forEach { (item, pastelBg) ->
                                        val customImg = customImages[item.id]
                                        SchoolPhotoCard(
                                            title = item.title,
                                            pastelBg = pastelBg,
                                            label = item.title.split(" ").take(2).joinToString(" "),
                                            customImageUri = customImg,
                                            modifier = Modifier.weight(1f),
                                            onClick = { activeViewerData = item }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    "Highlights" -> {
                        val highlights = listOf(
                            Triple("98.4% CHSE Pass Rate", "2025-26 Academic Year • 42 State Merit Scholars", Color(0xFFFFF1F2)),
                            Triple("Smart STEM & Robotics Lab", "ATAL Tinkering & Odisha Digital Smart Classrooms", Color(0xFFE3FCEF)),
                            Triple("District Sports Champions", "Winner in Athletics, Kho-Kho & Inter-School Debate", Color(0xFFFDE6D4)),
                            Triple("100% Scholarship Desk", "Dedicated Post-Matric & e-Medhabruti verification cell", Color(0xFFE0F2FE))
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            highlights.forEach { (title, subtitle, bg) ->
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    color = bg
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(title, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 14.5.sp)
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(subtitle, color = Color(0xFF52525B), fontSize = 12.5.sp, lineHeight = 18.sp)
                                    }
                                }
                            }
                        }
                    }

                    "Details" -> {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFF6F6F6)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SchoolDetailInfoRow("Institution", institution.name)
                                SchoolDetailInfoRow("Type", institution.type)
                                SchoolDetailInfoRow("Institution Code", institution.code)
                                SchoolDetailInfoRow("Principal / Head", institution.principalName)
                                SchoolDetailInfoRow("Streams & Courses", institution.courses.joinToString(", "))
                                SchoolDetailInfoRow("Affiliation", "CHSE Odisha • Govt. Recognized")
                                SchoolDetailInfoRow("Location", institution.location)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }

        // Active Photo Post Viewer Modal (Enlarge + 3-Dot Photo Change)
        activeViewerData?.let { data ->
            PostPhotoViewerModal(
                viewModel = viewModel,
                data = data,
                onDismiss = { activeViewerData = null }
            )
        }

        // Enquiry Dialog Modal
        if (showEnquiryDialog) {
            Dialog(onDismissRequest = { showEnquiryDialog = false }) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Official School Enquiry", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                            IconButton(onClick = { showEnquiryDialog = false }) {
                                Icon(Icons.Filled.Close, contentDescription = "Close", tint = TextDark)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = enquiryMessage,
                            onValueChange = { enquiryMessage = it },
                            placeholder = { Text("Enter your message for ${institution.name}...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF6F7F9),
                                unfocusedContainerColor = Color(0xFFF6F7F9)
                            )
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(
                            onClick = {
                                Toast.makeText(context, "Enquiry submitted to ${institution.name}!", Toast.LENGTH_SHORT).show()
                                enquiryMessage = ""
                                showEnquiryDialog = false
                            },
                            modifier = Modifier.fillMaxWidth().height(46.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = UdyapCrimson)
                        ) {
                            Text("Submit", color = PureWhite, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Photo Dialog
        if (showPhotoDialog) {
            Dialog(onDismissRequest = { showPhotoDialog = false }) {
                Surface(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)),
                    shape = RoundedCornerShape(20.dp),
                    color = PureWhite
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("School Emblem / Logo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 17.sp)
                        Text("Upload or change school emblem from gallery", fontSize = 11.5.sp, color = TextMuted, modifier = Modifier.padding(top = 4.dp, bottom = 16.dp))

                        Button(
                            onClick = {
                                showPhotoDialog = false
                                photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = UdyapCrimson)
                        ) {
                            Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = PureWhite, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Upload Emblem from Gallery", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                        }

                        if (!schoolLogoUri.isNullOrEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = {
                                    viewModel.removeProfileAsset("avatar_$schoolKey")
                                    viewModel.removeProfileAsset("avatar_school")
                                    showPhotoDialog = false
                                },
                                modifier = Modifier.fillMaxWidth().height(44.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.Delete, contentDescription = null, tint = UdyapCrimson, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Remove Emblem", color = UdyapCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { showPhotoDialog = false },
                            modifier = Modifier.fillMaxWidth().height(44.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Cancel", color = TextDark, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        // Banner Dialog
        if (showBannerDialog) {
            Dialog(onDismissRequest = { showBannerDialog = false }) {
                Surface(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)),
                    shape = RoundedCornerShape(20.dp),
                    color = PureWhite
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("School Campus Banner", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 17.sp)
                        Text("Upload or change campus building cover from gallery", fontSize = 11.5.sp, color = TextMuted, modifier = Modifier.padding(top = 4.dp, bottom = 16.dp))

                        Button(
                            onClick = {
                                showBannerDialog = false
                                bannerPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = UdyapCrimson)
                        ) {
                            Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = PureWhite, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Upload Banner from Gallery", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
                        }

                        if (!schoolBannerUri.isNullOrEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = {
                                    viewModel.removeProfileAsset("banner_$schoolKey")
                                    viewModel.removeProfileAsset("banner_school")
                                    showBannerDialog = false
                                },
                                modifier = Modifier.fillMaxWidth().height(44.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.Delete, contentDescription = null, tint = UdyapCrimson, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Reset Banner to Default", color = UdyapCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { showBannerDialog = false },
                            modifier = Modifier.fillMaxWidth().height(44.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Cancel", color = TextDark, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SchoolDetailInfoRow(label: String, value: String) {
    Column {
        Text(text = label, color = TextMuted, fontSize = 11.5.sp, fontWeight = FontWeight.Medium)
        Text(text = value, color = TextDark, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
    }
}

// -----------------------------------------------------------
// SCHOOL CAMPUS BANNER CANVAS (Kept for reuse)
// -----------------------------------------------------------
@Composable
fun SchoolCampusBannerCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFBAE6FD), Color(0xFFE0F2FE), Color(0xFFF1F5F9))
            )
        )
        val buildingTop = h * 0.22f
        drawRect(color = Color(0xFF86EFAC), topLeft = Offset(0f, buildingTop), size = Size(w, h - buildingTop))
        drawRect(color = Color(0xFF4ADE80), topLeft = Offset(w * 0.32f, h * 0.08f), size = Size(w * 0.36f, h * 0.92f))
        val windowColor = Color(0xFF1E3A8A)
        drawRoundRect(color = windowColor, topLeft = Offset(w * 0.40f, h * 0.30f), size = Size(w * 0.20f, h * 0.22f), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
        drawRoundRect(color = windowColor, topLeft = Offset(w * 0.42f, h * 0.65f), size = Size(w * 0.16f, h * 0.35f), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    }
}

// -----------------------------------------------------------
// SCHOOL EMBLEM CREST
// -----------------------------------------------------------
@Composable
fun SchoolEmblemLogo(size: androidx.compose.ui.unit.Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val center = Offset(w / 2, h / 2)

        drawCircle(color = PureWhite, radius = w * 0.48f, center = center)
        drawCircle(color = Color(0xFFDC2626), radius = w * 0.46f, center = center, style = Stroke(width = 2.dp.toPx()))
        drawCircle(color = Color(0xFFDC2626), radius = w * 0.36f, center = center, style = Stroke(width = 1.5.dp.toPx()))
        drawArc(color = Color(0xFFFEF08A), startAngle = 180f, sweepAngle = 90f, useCenter = true, topLeft = Offset(w * 0.16f, h * 0.16f), size = Size(w * 0.68f, h * 0.68f))
        drawArc(color = Color(0xFF86EFAC), startAngle = 90f, sweepAngle = 90f, useCenter = true, topLeft = Offset(w * 0.16f, h * 0.16f), size = Size(w * 0.68f, h * 0.68f))
        drawArc(color = Color(0xFFFEF08A), startAngle = 0f, sweepAngle = 90f, useCenter = true, topLeft = Offset(w * 0.16f, h * 0.16f), size = Size(w * 0.68f, h * 0.68f))
        drawArc(color = Color(0xFF86EFAC), startAngle = 270f, sweepAngle = 90f, useCenter = true, topLeft = Offset(w * 0.16f, h * 0.16f), size = Size(w * 0.68f, h * 0.68f))
        drawCircle(color = Color(0xFFDC2626), radius = 2.5.dp.toPx(), center = center)
    }
}

// -----------------------------------------------------------
// GALLERY PHOTO CARD (Pastel Default or Custom Uploaded Image)
// -----------------------------------------------------------
@Composable
private fun SchoolPhotoCard(
    title: String,
    pastelBg: Color,
    label: String,
    customImageUri: String? = null,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .aspectRatio(0.95f)
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        color = pastelBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (!customImageUri.isNullOrEmpty() && File(customImageUri).exists()) {
                AsyncImage(
                    model = File(customImageUri),
                    contentDescription = title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    painter = painterResource(id = R.drawable.udyap_red_banner),
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = PureWhite,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
