package com.example.fitapp.presentation.screens

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.fitapp.R
import com.example.fitapp.presentation.components.textfield.CustomTextField
import com.example.fitapp.presentation.components.textfield.FieldType
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    isEmailError: Boolean = false,
    isPasswordError: Boolean = false,
    isSignInClicked: (email: String, password: String) -> Unit,
    isSignUpClicked: (email: String, password: String) -> Unit
) {
    val focusManager = LocalFocusManager.current

    val pagerState = rememberPagerState(
        pageCount = { 2 }
    )

    val coroutineScope = rememberCoroutineScope()
    fun scrollTo(page: Int) {
        coroutineScope.launch {
            pagerState.animateScrollToPage(
                page = page,
                animationSpec = tween(
                    durationMillis = 300
                )
            )
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        focusManager.clearFocus()
    }

    val email = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                onClick = {
                    focusManager.clearFocus()
                },
                interactionSource = null,
                indication = null
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth()
        ) {
            val tabWidth = maxWidth / 2

            val startPadding by animateDpAsState(
                targetValue = (tabWidth * pagerState.currentPage) + 15.dp,
                animationSpec = tween(
                    durationMillis = 200
                ),
                label = "IndicatorOffset"
            )

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        modifier = Modifier
                            .padding(vertical = 10.dp)
                            .clickable(
                                onClick = {
                                    scrollTo(0)
                                },
                                interactionSource = null,
                                indication = null
                            )
                            .weight(1f),
                        textAlign = TextAlign.Center,
                        text = stringResource(R.string.sign_in_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (pagerState.currentPage == 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        modifier = Modifier
                            .padding(vertical = 10.dp)
                            .clickable(
                                onClick = {
                                    scrollTo(1)
                                },
                                interactionSource = null,
                                indication = null
                            )
                            .weight(1f),
                        textAlign = TextAlign.Center,
                        text = stringResource(R.string.sign_up_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (pagerState.currentPage == 1) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Box(
                    modifier = Modifier
                        .padding(start = startPadding)
                        .size(
                            width = (tabWidth - 30.dp),
                            height = 4.dp
                        )
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(4.dp)
                        )
                )
            }
        }

        HorizontalPager(
            modifier = Modifier.fillMaxSize(),
            state = pagerState,
            pageSpacing = 50.dp
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 450.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .imePadding()
                        .padding(horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (pagerState.currentPage == 0) stringResource(R.string.sign_in_label) else stringResource(
                            R.string.sign_up_label
                        ),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.size(20.dp))

                    Text(
                        text = if (pagerState.currentPage == 0) {
                            stringResource(R.string.sign_in_hint)
                        } else {
                            stringResource(R.string.sign_up_hint)
                        },
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.size(20.dp))

                    CustomTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = email.value,
                        onValueChange = {
                            email.value = it
                        },
                        hint = stringResource(R.string.email_hint),
                        fieldType = FieldType.EMAIL,
                        isError = isEmailError,
                    )

                    Spacer(modifier = Modifier.size(20.dp))

                    CustomTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = password.value,
                        onValueChange = {
                            password.value = it
                        },
                        hint = stringResource(R.string.password_hint),
                        fieldType = FieldType.PASSWORD,
                        isError = isPasswordError,
                    )

                    Spacer(modifier = Modifier.size(20.dp))

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            if (pagerState.currentPage == 0) {
                                isSignInClicked(email.value, password.value)
                            } else {
                                isSignUpClicked(email.value, password.value)
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        enabled = email.value.isNotEmpty() && password.value.isNotEmpty(),
                        colors = ButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            disabledContainerColor = MaterialTheme.colorScheme.secondary,
                            disabledContentColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            modifier = Modifier.padding(
                                horizontal = 20.dp,
                                vertical = 18.dp
                            ),
                            text = stringResource(R.string.continue_button),
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
    }
}