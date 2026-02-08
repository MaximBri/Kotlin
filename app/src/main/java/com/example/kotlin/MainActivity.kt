package com.example.kotlin

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.example.kotlin.ui.theme.BackgroundLight
import com.example.kotlin.ui.theme.DarkBlue
import com.example.kotlin.ui.theme.KotlinTheme
import com.example.kotlin.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinTheme(dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundLight
                ) {
                    BusinessCardScreen()
                }
            }
        }
    }
}

@Composable
fun BusinessCardScreen() {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isTablet = configuration.screenWidthDp >= 600

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(dimensionResource(R.dimen.padding_medium))
    ) {
        if (isLandscape) {
            LandscapeLayout(isTablet = isTablet)
        } else {
            PortraitLayout(isTablet = isTablet)
        }
    }
}

@Composable
fun PortraitLayout(isTablet: Boolean) {
    val logoSize = if (isTablet) {
        dimensionResource(R.dimen.logo_size_tablet)
    } else {
        dimensionResource(R.dimen.logo_size)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))
        ProfileSection(logoSize = logoSize)
        Spacer(modifier = Modifier.weight(1f))
        ContactSection()
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))
    }
}

@Composable
fun LandscapeLayout(isTablet: Boolean) {
    val logoSize = if (isTablet) {
        dimensionResource(R.dimen.logo_size_tablet)
    } else {
        dimensionResource(R.dimen.logo_size)
    }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ProfileSection(logoSize = logoSize)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = dimensionResource(R.dimen.padding_large)),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            ContactSection()
        }
    }
}

@Composable
fun ProfileSection(logoSize: Dp) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(logoSize)
                .background(DarkBlue),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = stringResource(R.string.logo_description),
                modifier = Modifier.size(logoSize * 0.7f)
            )
        }

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

        Text(
            text = stringResource(R.string.full_name),
            fontSize = dimensionResource(R.dimen.text_size_name).value.sp,
            fontWeight = FontWeight.Light,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_medium)))

        Text(
            text = stringResource(R.string.job_title),
            fontSize = dimensionResource(R.dimen.text_size_title).value.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

        Text(
            text = stringResource(R.string.group_info),
            fontSize = dimensionResource(R.dimen.text_size_contact).value.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun ContactSection() {
    Column(
        horizontalAlignment = Alignment.Start
    ) {
        ContactItem(
            icon = Icons.Default.Phone,
            text = stringResource(R.string.phone_number),
            contentDescription = stringResource(R.string.phone_icon_description)
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_large)))

        ContactItem(
            icon = Icons.Default.Share,
            text = stringResource(R.string.telegram_handle),
            contentDescription = stringResource(R.string.telegram_icon_description)
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_large)))

        ContactItem(
            icon = Icons.Default.Email,
            text = stringResource(R.string.email_address),
            contentDescription = stringResource(R.string.email_icon_description)
        )
    }
}

@Composable
fun ContactItem(
    icon: ImageVector,
    text: String,
    contentDescription: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = TextSecondary,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size_medium))
        )
        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_medium)))
        Text(
            text = text,
            fontSize = dimensionResource(R.dimen.text_size_contact).value.sp,
            color = Color.Black
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BusinessCardPreviewPortrait() {
    KotlinTheme(dynamicColor = false) {
        Surface(modifier = Modifier.fillMaxSize(), color = BackgroundLight) {
            BusinessCardScreen()
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=891dp,height=411dp,orientation=landscape"
)
@Composable
fun BusinessCardPreviewLandscape() {
    KotlinTheme(dynamicColor = false) {
        Surface(modifier = Modifier.fillMaxSize(), color = BackgroundLight) {
            BusinessCardScreen()
        }
    }
}
