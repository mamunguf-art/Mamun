package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.SoundEffectConstants
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        BDDailyAssistApp()
      }
    }
  }
}

@Composable
fun BDDailyAssistApp() {
  val context = LocalContext.current
  val view = LocalView.current
  val haptic = LocalHapticFeedback.current

  // Tasbih state
  var tallyCount by rememberSaveable { mutableStateOf(0) }
  var tallyTarget by rememberSaveable { mutableStateOf(33) }
  var enableSound by rememberSaveable { mutableStateOf(true) }
  var enableHaptics by rememberSaveable { mutableStateOf(true) }

  // Phone Call function
  fun dialNumber(number: String) {
    if (enableHaptics) {
      haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }
    if (enableSound) {
      view.playSoundEffect(SoundEffectConstants.CLICK)
    }
    try {
      val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
      context.startActivity(intent)
    } catch (e: Exception) {
      // Fallback if dialer intent fails
    }
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = Color(0xFF030304) // Dark minimalist aesthetic
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp)
        .padding(top = 16.dp, bottom = 32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
      
      // Header Component
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .drawBehind {
            // Draw an artistic subtle radial glow representing the national flag green
            drawCircle(
              brush = Brush.radialGradient(
                colors = listOf(Color(0x1800E676), Color.Transparent),
                center = Offset(size.width / 2, size.height / 3),
                radius = 300f
              ),
              radius = 300f
            )
          }
          .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Text(
          text = "BD Daily Assist",
          color = Color.White,
          fontSize = 28.sp,
          fontWeight = FontWeight.ExtraBold,
          style = LocalTextStyle.current.copy(
            shadow = Shadow(
              color = Color(0x7F00FF87),
              offset = Offset(0f, 4f),
              blurRadius = 12f
            )
          ),
          modifier = Modifier.testTag("title_text")
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
          text = "BY MD MAMUN SARDAR",
          color = Color(0xFF8E8E93),
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          letterSpacing = 1.5.sp,
          modifier = Modifier.testTag("creator_subtitle")
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // National Emblem Strip
        Row(
          modifier = Modifier.height(3.dp).width(80.dp),
          horizontalArrangement = Arrangement.Center
        ) {
          Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFF006A4E)))
          Box(modifier = Modifier.width(16.dp).fillMaxHeight().background(Color(0xFFF42A41)))
          Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFF006A4E)))
        }
      }

      // Feature Section: Emergency Hotline Dashboard
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Text(
            text = "জরুরী হটলাইনসমূহ (National Helplines)",
            color = Color(0xFFF5F5F7),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
          )
          
          Box(
            modifier = Modifier
              .background(Color(0x2200E676), RoundedCornerShape(12.dp))
              .padding(horizontal = 8.dp, vertical = 4.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(6.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF00E676))
              )
              Text(
                text = "টোল ফ্রি / 24X7",
                color = Color(0xFF00E676),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
              )
            }
          }
        }

        // Primary Large Buttons Row: 999 & 333
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          // 999 Emergency Button
          EmergencyButton(
            tag = "dial_button_999",
            number = "999",
            label = "জাতীয় জরুরী সেবা",
            subLabel = "পুলিশ • ফায়ার • অ্যাম্বুলেন্স",
            color = Color(0xFFFF3B30),
            icon = Icons.Default.Call,
            modifier = Modifier.weight(1f),
            onDial = { dialNumber("999") }
          )

          // 333 Assistance Button
          EmergencyButton(
            tag = "dial_button_333",
            number = "333",
            label = "জাতীয় তথ্য ও সেবা",
            subLabel = "সামাজিক সাহায্য • তথ্য",
            color = Color(0xFF007AFF),
            icon = Icons.Default.SupportAgent,
            modifier = Modifier.weight(1f),
            onDial = { dialNumber("333") }
          )
        }

        // Auxiliary Hotline Grid
        Card(
          colors = CardDefaults.cardColors(containerColor = Color(0xFF121215)),
          border = BorderStroke(1.dp, Color(0xFF222226)),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            Text(
              text = "অন্যান্য সরকারি সাহায্য কেন্দ্র",
              color = Color(0xFF8E8E93),
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
              AuxHotlineItem(
                number = "109",
                title = "নারী ও শিশু নির্যাতন",
                color = Color(0xFFE91E63),
                modifier = Modifier.weight(1f),
                onClick = { dialNumber("109") }
              )
              AuxHotlineItem(
                number = "1098",
                title = "শিশু সহায়তা ডেস্ক",
                color = Color(0xFFFF9800),
                modifier = Modifier.weight(1f),
                onClick = { dialNumber("1098") }
              )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
              AuxHotlineItem(
                number = "106",
                title = "দুদক হটলাইন (ACC)",
                color = Color(0xFF9C27B0),
                modifier = Modifier.weight(1f),
                onClick = { dialNumber("106") }
              )
              AuxHotlineItem(
                number = "105",
                title = "জাতীয় পরিচয়পত্র কেন্দ্র",
                color = Color(0xFF607D8B),
                modifier = Modifier.weight(1f),
                onClick = { dialNumber("105") }
              )
            }
          }
        }
      }

      // Feature Section: Digital Tasbih Tally Counter
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Text(
          text = "ডিজিটাল তসবিহ কাউন্টার (Digital Tasbih)",
          color = Color(0xFFF5F5F7),
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.align(Alignment.Start)
        )

        Card(
          colors = CardDefaults.cardColors(containerColor = Color(0xFF121215)),
          border = BorderStroke(1.dp, Color(0xFF222226)),
          shape = RoundedCornerShape(24.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
          ) {
            // Target selector and Stats
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              // Sound/Haptic toggles
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                  onClick = {
                    enableSound = !enableSound
                    if (enableHaptics) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                  },
                  colors = IconButtonDefaults.iconButtonColors(
                    containerColor = if (enableSound) Color(0x1F00E676) else Color(0x0FFFFFFF)
                  ),
                  modifier = Modifier.size(36.dp)
                ) {
                  Icon(
                    imageVector = if (enableSound) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                    contentDescription = "Sound Toggle",
                    tint = if (enableSound) Color(0xFF00E676) else Color(0xFF8E8E93),
                    modifier = Modifier.size(18.dp)
                  )
                }

                IconButton(
                  onClick = {
                    enableHaptics = !enableHaptics
                    if (enableHaptics) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                  },
                  colors = IconButtonDefaults.iconButtonColors(
                    containerColor = if (enableHaptics) Color(0x1F00E676) else Color(0x0FFFFFFF)
                  ),
                  modifier = Modifier.size(36.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Vibration,
                    contentDescription = "Haptic Toggle",
                    tint = if (enableHaptics) Color(0xFF00E676) else Color(0xFF8E8E93),
                    modifier = Modifier.size(18.dp)
                  )
                }
              }

              // Target Preset Row
              Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(text = "টার্গেট:", color = Color(0xFF8E8E93), fontSize = 11.sp)
                listOf(33, 100, 0).forEach { target ->
                  val isSelected = tallyTarget == target
                  Box(
                    modifier = Modifier
                      .clip(RoundedCornerShape(8.dp))
                      .background(if (isSelected) Color(0xFF006A4E) else Color(0x1FFFFFFF))
                      .clickable {
                        tallyTarget = target
                        if (enableHaptics) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        if (enableSound) view.playSoundEffect(SoundEffectConstants.CLICK)
                      }
                      .padding(horizontal = 8.dp, vertical = 4.dp)
                  ) {
                    Text(
                      text = if (target == 0) "∞" else target.toString(),
                      color = if (isSelected) Color.White else Color(0xFF8E8E93),
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold
                    )
                  }
                }
              }
            }

            // Central Score Number Board
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF070709))
                .border(BorderStroke(1.dp, Color(0xFF1E1E22)), RoundedCornerShape(16.dp)),
              contentAlignment = Alignment.Center
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                  text = String.format("%03d", tallyCount),
                  color = if (tallyTarget > 0 && tallyCount >= tallyTarget) Color(0xFF00E676) else Color.White,
                  fontSize = 54.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.testTag("tasbih_count_text")
                )
                if (tallyTarget > 0) {
                  Text(
                    text = "লক্ষ্য: $tallyTarget",
                    color = Color(0xFF8E8E93),
                    fontSize = 11.sp
                  )
                }
              }
            }

            // Tally Action Buttons Row
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              // Reset Button
              OutlinedButton(
                onClick = {
                  tallyCount = 0
                  if (enableHaptics) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                  if (enableSound) view.playSoundEffect(SoundEffectConstants.CLICK)
                },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0x3FFFFFFF)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF5252)),
                modifier = Modifier.weight(1.2f)
              ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset Counter", modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "রিসেট", fontSize = 13.sp, fontWeight = FontWeight.Bold)
              }

              // Incrementor Touch Pad Button
              Button(
                onClick = {
                  tallyCount++
                  
                  // Alert / special vibration on reaching multiples of target
                  if (tallyTarget > 0 && tallyCount % tallyTarget == 0) {
                    if (enableHaptics) {
                      haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    }
                    if (enableSound) {
                      view.playSoundEffect(SoundEffectConstants.NAVIGATION_RIGHT)
                    }
                  } else {
                    if (enableHaptics) {
                      haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    }
                    if (enableSound) {
                      view.playSoundEffect(SoundEffectConstants.CLICK)
                    }
                  }
                },
                modifier = Modifier
                  .weight(2f)
                  .height(56.dp)
                  .testTag("tasbih_increment_btn"),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676)),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.Center
                ) {
                  Icon(imageVector = Icons.Default.Add, contentDescription = "Add Count", tint = Color.Black)
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "গণনা করুন (TAP)",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                  )
                }
              }
            }
          }
        }
      }

      // Feature Section: Information Banner & Safety Guidelines
      Card(
        colors = CardDefaults.cardColors(containerColor = Color(0x1F222226)),
        border = BorderStroke(1.dp, Color(0x11FFFFFF)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Info,
              contentDescription = "Tips Icon",
              tint = Color(0xFFFFB300),
              modifier = Modifier.size(18.dp)
            )
            Text(
              text = "সতর্কতা ও সাহায্য নির্দেশিকা",
              color = Color(0xFFFFB300),
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold
            )
          }
          
          Text(
            text = "১. ৯৯৯ এবং ৩৩৩ সম্পূর্ণ ফ্রি এবং কোনো ব্যালেন্স ছাড়াই কল করা যায়।\n" +
                   "২. জরুরী সেবা ছাড়া ৯৯৯ নাম্বারে ভুয়া বা প্র্যাঙ্ক কল করা আইনত দন্ডনীয় অপরাধ।\n" +
                   "৩. আপনার ফোনের যেকোনো অ্যাক্টিভ ডায়ালারের মাধ্যমে সহজেই কলটি সম্পন্ন হবে।\n" +
                   "৪. ডিজিটাল তসবিহ কাউন্টারটিতে শব্দ এবং ভাইব্রেশন অন/অফ করতে পারবেন।",
            color = Color(0xFF8E8E93),
            fontSize = 11.sp,
            lineHeight = 18.sp
          )
        }
      }
    }
  }
}

@Composable
fun EmergencyButton(
  tag: String,
  number: String,
  label: String,
  subLabel: String,
  color: Color,
  icon: ImageVector,
  modifier: Modifier = Modifier,
  onDial: () -> Unit
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = Color(0xFF121215)),
    border = BorderStroke(1.dp, color.copy(alpha = 0.35f)),
    shape = RoundedCornerShape(24.dp),
    modifier = modifier
      .height(130.dp)
      .clip(RoundedCornerShape(24.dp))
      .clickable(onClick = onDial)
      .testTag(tag)
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween
    ) {
      Box(
        modifier = Modifier
          .size(44.dp)
          .clip(CircleShape)
          .background(color.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = "Dial $number",
          tint = color,
          modifier = Modifier.size(24.dp)
        )
      }

      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = number,
          color = Color.White,
          fontSize = 24.sp,
          fontWeight = FontWeight.ExtraBold,
          textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = label,
          color = color,
          fontSize = 11.sp,
          fontWeight = FontWeight.Bold,
          textAlign = TextAlign.Center
        )
        Text(
          text = subLabel,
          color = Color(0xFF8E8E93),
          fontSize = 9.sp,
          textAlign = TextAlign.Center
        )
      }
    }
  }
}

@Composable
fun AuxHotlineItem(
  number: String,
  title: String,
  color: Color,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  Row(
    modifier = modifier
      .clip(RoundedCornerShape(12.dp))
      .background(Color(0xFF09090B))
      .border(BorderStroke(1.dp, Color(0xFF1A1A1D)), RoundedCornerShape(12.dp))
      .clickable(onClick = onClick)
      .padding(horizontal = 12.dp, vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    Box(
      modifier = Modifier
        .size(32.dp)
        .clip(CircleShape)
        .background(color.copy(alpha = 0.12f)),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = number,
        color = color,
        fontSize = 11.sp,
        fontWeight = FontWeight.ExtraBold
      )
    }

    Column {
      Text(
        text = title,
        color = Color.White,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold
      )
      Text(
        text = "ট্যাপ করুন ডায়াল করতে",
        color = Color(0xFF636366),
        fontSize = 9.sp
      )
    }
  }
}

@Preview(showBackground = true)
@Composable
fun BDAppPreview() {
  MyApplicationTheme {
    BDDailyAssistApp()
  }
}

