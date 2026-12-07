package com.example.fitapp.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.fitapp.R

const val COUNTER_DEFAULT_VALUE = 120

@Composable
fun EmailVerificationScreen(
    modifier: Modifier = Modifier,
    userEmail: String,
    onLinkResendClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val counter by remember { mutableIntStateOf(COUNTER_DEFAULT_VALUE) }

    Column(
        modifier = modifier
            .widthIn(400.dp)
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier
                    .size(30.dp)
                    .clickable(
                        onClick = {
                            onReturnClick()
                        },
                        interactionSource = null,
                        indication = null
                    ),
                painter = painterResource(R.drawable.back_arrow),
                tint = MaterialTheme.colorScheme.onBackground,
                contentDescription = null
            )

        }

        Spacer(modifier = Modifier.size(20.dp))

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.check_email_label),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.size(20.dp))

            Text(
                text = buildAnnotatedString {
                    append("${stringResource(R.string.email_verification_hint)} ")

                    withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold)) {
                        append(userEmail)
                    }
                },
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.size(80.dp))

            Text(
                modifier = Modifier
                    .clickable(
                        onClick = {
                            onLinkResendClick()
                        },
                        interactionSource = null,
                        indication = null
                    ),
                text = if (counter == 0) {
                    stringResource(R.string.resend_first_part)
                } else {
                    "${stringResource(R.string.resend_first_part)} ${stringResource(R.string.resend_second_part)} $counter"
                },
                style = MaterialTheme.typography.titleSmall,
                color = if (counter != 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary
            )
        }
    }
}