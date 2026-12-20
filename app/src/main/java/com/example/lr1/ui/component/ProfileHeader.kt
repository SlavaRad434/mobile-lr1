package com.example.lr1.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.lr1.R

@Preview
@Composable
fun ProfileHeaderPreview()
{
    ProfileHeader(
        fullName = stringResource(R.string.full_name_label),
        group = stringResource(R.string.group_number),
        modifier = Modifier,
        photo = painterResource(R.drawable.ic_launcher_foreground)
    )}


@Composable
fun ProfileHeader(
    photo: Painter,
    fullName: String,
    group: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment =Alignment.CenterHorizontally
    ) {
        Image(
            painter = photo,
            contentDescription = stringResource(R.string.avatar_content_description)

        )

        Text(text = fullName)
        Row  {
            Text(text = "${stringResource(R.string.group_label)} ")
            Text(text = group)
        }

    }
}
