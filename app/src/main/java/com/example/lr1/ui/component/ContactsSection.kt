package com.example.lr1.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lr1.R

@Preview
@Composable
fun ContactsPreview(){
    ContactsSection(
        mail = stringResource(R.string.gmail_name),
        tgName = stringResource(R.string.messenger_name),
        modifier = Modifier
    )

}

@Composable
fun ContactsSection(
    mail: String,
    tgName: String,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier,
        //horizontalAlignment =Alignment.CenterHorizontally
    )
    {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Image(
                painter = painterResource(R.drawable.ic_contacts_gmail),
                contentDescription = stringResource(R.string.gmail_icon)

            )
            Text(text = mail)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Image(
                painter = painterResource(R.drawable.ic_contacts_tg),
                contentDescription = stringResource(R.string.messenger_icon)

            )
            Text(text = tgName)
        }
    }
}
