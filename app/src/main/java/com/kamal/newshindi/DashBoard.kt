package com.kamal.newshindi

import android.util.Log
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//@Composable
//fun DashBoard(){
//
//}
@Composable
fun DashBoard(
    onLiveYoutube: () -> Unit,
    onLiveClick: () -> Unit,
    onYoutubeClick: () -> Unit,
    onWebsiteClick: () -> Unit,
    onContactClick: () -> Unit
) {



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF2563EB),
                        Color(0xFF1E40AF)
                    )
                )
            ),
        contentAlignment = Alignment.Center // ✅ CENTER EVERYTHING
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // 🖼 LOGO
            Image(
                painter = painterResource(R.drawable.app_logo_trans),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(160.dp)
                    .clickable {
                        Log.d("onLive", "AppNavGraph: 1111111")
                        onLiveClick()
                    }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 🔘 BUTTON GRID
            // 🔘 BUTTON GRID
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    GlassButton(
                        title = "Live",
                        icon = R.drawable.ic_youtubelive,
                        onClick = { onLiveClick() }
//                                onLiveYoutube
                    )

                    GlassButton(
                        title = "YouTube Channel",
                        icon = R.drawable.ic_youtube,
                        onClick = onYoutubeClick
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    GlassButton(
                        title = "Website",
                        icon = R.drawable.ic_website,
                        onClick = onWebsiteClick
                    )

                    GlassButton(
                        title = "Contact Us",
                        icon = R.drawable.ic_contactus,
                        onClick = onContactClick
                    )
                }
            }

        }
    }
}



@Composable
fun GlassButton(
    title: String,
    icon: Int,
    onClick: () -> Unit
) {
    val glassGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1A73E8), // light blue
            Color(0xFF003399)  // dark blue
        )
    )

    ElevatedCard(
        modifier = Modifier
            .size(100.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(glassGradient)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                // 🔹 Icon (Drawable)
                Image(
                    painter = painterResource(id = icon),
                    contentDescription = title,
                    modifier = Modifier.size(45.dp),

                )
                Spacer(modifier = Modifier.height(10.dp))

                // 🔹 Title
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    lineHeight = 12.sp
                )
            }
        }
    }
}


