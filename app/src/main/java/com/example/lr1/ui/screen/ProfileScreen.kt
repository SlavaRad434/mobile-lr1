package com.example.lr1.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lr1.ui.component.ContactsSection
import com.example.lr1.ui.component.ProfileHeader
import com.example.lr1.ui.screen.ProfileScreen
import com.example.lr1.R

@Preview
@Composable
fun ProfileWithContactsPreview(){
    ProfileScreen(
        fullName = stringResource(R.string.full_name_label),
        group = stringResource(R.string.group_number),
        photo = painterResource(R.drawable.ic_launcher_foreground),
        mail = stringResource(R.string.gmail_name),
        tgName = stringResource(R.string.messenger_name),
        modifier = Modifier
    )
}
fun adaptivePadding(screenHeightDp: Int): Dp {
    val height = screenHeightDp.dp
    return (height * 0.05f).coerceIn(8.dp, 32.dp)
}

@Composable
fun ProfileScreen(
    photo: Painter,
    fullName: String,
    group: String,
    mail: String,
    tgName: String,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    if (isLandscape) {
        // Горизонтальная ориентация
        Row(
            modifier = modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileHeader(
                photo = photo,
                fullName = fullName,
                group = group
                // modifier = Modifier.align(Alignment.Center) // Фиксируем вверху центра (будет смещён вниз из‑за контактов)
            )
            ContactsSection(
                mail = mail,
                tgName = tgName,
                modifier = Modifier
            )
        }

    }else{
        Box(
            modifier = modifier
                .fillMaxSize(), // Занимает весь экран
            contentAlignment = Alignment.Center // Центрирует содержимое по вертикали/горизонтали
        ) {
            // Профиль — по центру
            ProfileHeader(
                photo = photo,
                fullName = fullName,
                group = group
                // modifier = Modifier.align(Alignment.Center) // Фиксируем вверху центра (будет смещён вниз из‑за контактов)
            )
            val configuration = LocalConfiguration.current
            val padding = adaptivePadding(configuration.screenHeightDp)
            // Контакты — внизу экрана
            ContactsSection(
                mail = mail,
                tgName = tgName,
                modifier = Modifier.align(Alignment.BottomCenter).
                padding(bottom = padding)
            )
        }

    }
}
