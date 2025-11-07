package com.entrolabs.aphealthjetpackcompose.login.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Numbers
import androidx.compose.material.icons.outlined.Password
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.ui.theme.FunctionalRed
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender9
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral0
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral6
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.TransparentGray
import com.entrolabs.aphealthjetpackcompose.uiComponents.ApHealthButton

/**
 * Created by Chakri on 10,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordBottomSheet(
        showBottomSheet: Boolean,
        getOtp: (String) -> Unit,
        submitOtp: (Int, String, String) -> Unit,
        onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(showBottomSheet) }
    var userName by rememberSaveable { mutableStateOf("") }
    var otp by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    var isSubmitVisible by remember { mutableStateOf(false) }

    if (showBottomSheet) {
        ModalBottomSheet(
                onDismissRequest = {
                    onDismiss.invoke()
                    showBottomSheet = false
                },
                sheetState = sheetState,
                containerColor = Neutral0,
                contentColor = Neutral7,
                scrimColor = TransparentGray
        ) {
            if (isSubmitVisible.not()){
                OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                    start = 20.dp,
                                    end = 20.dp
                            ),
                        value = userName,
                        label = { Text(stringResource(R.string.username)) },
                        onValueChange = {
                            userName = it
                        },
                        singleLine = true,
                        maxLines = 1,
                        shape = RoundedCornerShape(20.dp),
                        keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text,
                                imeAction = ImeAction.Done
                        ),
                        trailingIcon = {
                            Icon(
                                    Icons.Outlined.Person,
                                    contentDescription = stringResource(R.string.username),
                                    modifier = Modifier
                                        .requiredSize(50.dp)
                                        .padding(16.dp),
                                    tint = Lavender11
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Lavender11,
                                focusedBorderColor = Lavender11,
                                unfocusedTextColor = Neutral8,
                                focusedTextColor = Neutral8,
                                cursorColor = Lavender9,
                                unfocusedLabelColor = Neutral6,
                                focusedLabelColor = Lavender11,
                                errorBorderColor = FunctionalRed,
                                errorLabelColor = FunctionalRed,
                                errorCursorColor = FunctionalRed,
                        )
                )
            }


            if (isSubmitVisible) {
                Column {
                    OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                        start = 20.dp,
                                        end = 20.dp
                                ),
                            value = otp,
                            label = { Text(stringResource(R.string.otp)) },
                            onValueChange = {
                                otp = it
                            },
                            singleLine = true,
                            maxLines = 1,
                            shape = RoundedCornerShape(20.dp),
                            keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                            ),
                            trailingIcon = {
                                Icon(
                                        Icons.Outlined.Numbers,
                                        contentDescription = stringResource(R.string.otp),
                                        modifier = Modifier
                                            .requiredSize(50.dp)
                                            .padding(16.dp),
                                        tint = Lavender11
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = Lavender11,
                                    focusedBorderColor = Lavender11,
                                    unfocusedTextColor = Neutral8,
                                    focusedTextColor = Neutral8,
                                    cursorColor = Lavender9,
                                    unfocusedLabelColor = Neutral6,
                                    focusedLabelColor = Lavender11,
                                    errorBorderColor = FunctionalRed,
                                    errorLabelColor = FunctionalRed,
                                    errorCursorColor = FunctionalRed,
                            )
                    )

                    OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                        start = 20.dp,
                                        end = 20.dp
                                ),
                            value = password,
                            label = { Text(stringResource(R.string.password)) },
                            onValueChange = {
                                password = it
                            },
                            singleLine = true,
                            maxLines = 1,
                            shape = RoundedCornerShape(20.dp),
                            keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                            ),
                            trailingIcon = {
                                Icon(
                                        Icons.Outlined.Password,
                                        contentDescription = stringResource(R.string.password),
                                        modifier = Modifier
                                            .requiredSize(50.dp)
                                            .padding(16.dp),
                                        tint = Lavender11
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = Lavender11,
                                    focusedBorderColor = Lavender11,
                                    unfocusedTextColor = Neutral8,
                                    focusedTextColor = Neutral8,
                                    cursorColor = Lavender9,
                                    unfocusedLabelColor = Neutral6,
                                    focusedLabelColor = Lavender11,
                                    errorBorderColor = FunctionalRed,
                                    errorLabelColor = FunctionalRed,
                                    errorCursorColor = FunctionalRed,
                            )
                    )

                    OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                        start = 20.dp,
                                        end = 20.dp
                                ),
                            value = confirmPassword,
                            label = { Text(stringResource(R.string.confirmPassword)) },
                            onValueChange = {
                                confirmPassword = it
                            },
                            singleLine = true,
                            maxLines = 1,
                            shape = RoundedCornerShape(20.dp),
                            keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                            ),
                            trailingIcon = {
                                Icon(
                                        Icons.Outlined.Password,
                                        contentDescription = stringResource(R.string.confirmPassword),
                                        modifier = Modifier
                                            .requiredSize(50.dp)
                                            .padding(16.dp),
                                        tint = Lavender11
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = Lavender11,
                                    focusedBorderColor = Lavender11,
                                    unfocusedTextColor = Neutral8,
                                    focusedTextColor = Neutral8,
                                    cursorColor = Lavender9,
                                    unfocusedLabelColor = Neutral6,
                                    focusedLabelColor = Lavender11,
                                    errorBorderColor = FunctionalRed,
                                    errorLabelColor = FunctionalRed,
                                    errorCursorColor = FunctionalRed,
                            )
                    )
                }
            }

            ApHealthButton(
                    modifier = Modifier
                        .padding(10.dp)
                        .align(Alignment.CenterHorizontally),
                    onClick = {
                        isSubmitVisible = !isSubmitVisible
                    }) {
                Text(if (isSubmitVisible) stringResource(R.string.submit) else stringResource(R.string.get_otp))
            }
        }
    }
}