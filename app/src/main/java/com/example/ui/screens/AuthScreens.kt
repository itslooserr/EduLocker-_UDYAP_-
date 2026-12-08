package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.UdyapCrimson
import com.example.ui.viewmodel.EduLockerViewModel

// =========================================================================
// SCREEN 8: Login Options Screen (Refined Match of 4.png on Pure White)
// =========================================================================
@Composable
fun LoginOptionsScreen(
    onLoginWithAadhaar: () -> Unit,
    onLoginWithPhone: () -> Unit,
    onLoginWithEduLockerId: () -> Unit,
    onDontHaveAccount: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val linkBlue = Color(0xFF0088FF)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 28.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Dual overlapping circles brand mark (Soft Peach + Crimson Dot)
            UdyapLoginDotsMark()

            Spacer(modifier = Modifier.height(14.dp))

            // "UDYAP" wordmark with crimson "D"
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = TextDark, fontWeight = FontWeight.ExtraBold)) {
                        append("U")
                    }
                    withStyle(SpanStyle(color = UdyapCrimson, fontWeight = FontWeight.ExtraBold)) {
                        append("D")
                    }
                    withStyle(SpanStyle(color = TextDark, fontWeight = FontWeight.ExtraBold)) {
                        append("YAP")
                    }
                },
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 27.sp,
                letterSpacing = 0.6.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Sign in to continue your journey.",
                style = MaterialTheme.typography.bodyLarge,
                color = TextMuted,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Policy agreement with blue highlights (4.png)
            Text(
                text = buildAnnotatedString {
                    append("By clicking Agree & Join or Continue, you agree to the UDYAP ")
                    withStyle(SpanStyle(color = linkBlue, fontWeight = FontWeight.Medium)) {
                        append("User Agreement")
                    }
                    append(", ")
                    withStyle(SpanStyle(color = linkBlue, fontWeight = FontWeight.Medium)) {
                        append("Privacy Policy")
                    }
                    append(", and ")
                    withStyle(SpanStyle(color = linkBlue, fontWeight = FontWeight.Medium)) {
                        append("Cookie Policy")
                    }
                    append(".")
                },
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
                fontSize = 12.sp,
                lineHeight = 17.sp,
                modifier = Modifier.clickable {
                    Toast.makeText(context, "UDYAP User Agreement & Privacy Policy", Toast.LENGTH_SHORT).show()
                }
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Primary Crimson Button 1: Login with Aadhar
            EduLockerPillButton(
                text = "Login with Aadhar",
                onClick = onLoginWithAadhaar,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_aadhaar_button")
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Primary Crimson Button 2: Login with DigiLocker
            EduLockerPillButton(
                text = "Login with DigiLocker",
                onClick = onLoginWithEduLockerId,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_digilocker_button")
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Centered Footer: Report an Issue + Don't have account? Join now
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Report an Issue",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            Toast.makeText(context, "Support desk: helpdesk@udyap.odisha.gov.in", Toast.LENGTH_SHORT).show()
                        }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onDontHaveAccount() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Don't have account? ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted,
                        fontSize = 13.5.sp
                    )
                    Text(
                        text = "Join now",
                        style = MaterialTheme.typography.bodyMedium,
                        color = linkBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.5.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun UdyapLoginDotsMark() {
    Box(
        modifier = Modifier.size(width = 56.dp, height = 44.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(Color(0xFFFCE3D2))
        )
        Box(
            modifier = Modifier
                .offset(x = 27.dp, y = 8.dp)
                .size(18.dp)
                .clip(CircleShape)
                .background(UdyapCrimson)
        )
    }
}

// =========================================================================
// SCREEN 9: Verify your Aadhaar Identity (Clean PureWhite Bottom Aligned)
// =========================================================================
@Composable
fun AadhaarVerificationScreen(
    viewModel: EduLockerViewModel,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { viewModel.navigateToPage(8) }

    val aadhaar by viewModel.enteredAadhaar.collectAsState()
    val fullName by viewModel.enteredFullName.collectAsState()
    val otp by viewModel.enteredOtp.collectAsState()
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.Start
        ) {
            UdyapLoginDotsMark()

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Verify your Aadhaar Identity",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Verify your identity securely with Aadhaar to\naccess your UDYAP account.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Field 1: Enter Aadhar Number
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF6F7F9)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    OutlinedTextField(
                        value = aadhaar,
                        onValueChange = { viewModel.enteredAadhaar.value = it },
                        placeholder = { Text("Enter Aadhaar Number", color = TextMuted, fontSize = 14.sp) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Field 2: Enter full name as per Aadhar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF6F7F9)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { viewModel.enteredFullName.value = it },
                        placeholder = { Text("Enter your full name as per Aadhaar", color = TextMuted, fontSize = 14.sp) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Field 3: Enter OTP with Resend link
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF6F7F9)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = otp,
                            onValueChange = { viewModel.enteredOtp.value = it },
                            placeholder = { Text("Enter OTP", color = TextMuted, fontSize = 14.sp) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                    }

                    Text(
                        text = "Resend",
                        color = UdyapCrimson,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .clickable {
                                Toast.makeText(context, "OTP resent to registered mobile", Toast.LENGTH_SHORT).show()
                            }
                            .padding(end = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                EduLockerPillButton(
                    text = "Continue",
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("aadhaar_continue_button")
                )
            }
        }
    }
}

// =========================================================================
// SCREEN 10: PIN Confirmation Screen (Clean PureWhite Bottom Aligned)
// =========================================================================
@Composable
fun PinConfirmationScreen(
    viewModel: EduLockerViewModel,
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { viewModel.navigateToPage(8) }

    val pin by viewModel.enteredPin.collectAsState()
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.Start
        ) {
            UdyapLoginDotsMark()

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Confirm your login",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Enter your 4-digit security PIN to securely verify your identity and continue.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(26.dp))

            // PIN Field
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF6F7F9)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = pin,
                            onValueChange = { viewModel.enteredPin.value = it },
                            placeholder = { Text("Enter Pin", color = TextMuted, fontSize = 14.sp) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
                        )
                    }

                    Text(
                        text = "Verify",
                        color = UdyapCrimson,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .clickable {
                                if (pin == "1418" || pin.length == 4) {
                                    Toast.makeText(context, "PIN Verified Successfully ✓", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "Please enter 4 digit PIN (e.g. 1418)", Toast.LENGTH_SHORT).show()
                                }
                            }
                            .padding(end = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = "Forgot Pin?",
                    color = TextMuted,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable {
                        Toast.makeText(context, "Default security PIN is 1418", Toast.LENGTH_LONG).show()
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            EduLockerPillButton(
                text = "Continue",
                onClick = {
                    viewModel.isLoggedIn.value = true
                    onLoginSuccess()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pin_continue_button")
            )
        }
    }
}

// -----------------------------------------------------------
// Reusable Dual Dots / Full Logo
// -----------------------------------------------------------
@Composable
fun EduLockerDualDotsLogo(size: Dp = 44.dp, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.udyap_logo_full),
        contentDescription = "UDYAP Logo",
        contentScale = ContentScale.Fit,
        modifier = modifier
            .height(size)
            .width(size * 2.65f)
    )
}

@Composable
fun EduLockerPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(50.dp)
            .clip(RoundedCornerShape(28.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(28.dp),
        color = UdyapCrimson
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = PureWhite,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
