package com.example.lab_1_mobile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import com.example.lab_1_mobile.R

@Composable
fun ProfileSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.avatar_size))
        )
        Text(
            text = stringResource(R.string.name),
            fontSize = dimensionResource(R.dimen.text_large).value.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.group),
            fontSize = dimensionResource(R.dimen.text_medium).value.sp
        )
    }
}