package com.entrolabs.aphealthjetpackcompose.uiComponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.entrolabs.aphealthjetpackcompose.ui.theme.Lavender11
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral7
import com.entrolabs.aphealthjetpackcompose.ui.theme.Neutral8
import com.entrolabs.aphealthjetpackcompose.ui.theme.SmallHeadingStyle
import com.entrolabs.aphealthjetpackcompose.ui.theme.TitleBarStyle

@Preview
@Composable
fun ApHealthHeader(
        modifier: Modifier = Modifier,
        onDrawerClicked: () -> Unit = {}
) {
    Box(
            modifier.height(150.dp)
    ) {
        Row(modifier = Modifier.windowInsetsPadding(insets = WindowInsets.systemBars)) {
            Column(
                    modifier = Modifier.align(Alignment.CenterVertically).padding(start = 10.dp),
                    verticalArrangement = Arrangement.Top
            ) {
                Row{
                    Text(
                            ApiConstants.appName,
                            color = Lavender11,
                            modifier = Modifier
                                .wrapContentWidth()
                                .padding(
                                        start = 10.dp,
                                        top = 8.dp
                                ),
                            style = TitleBarStyle,
                            textAlign = TextAlign.Start
                    )

                    Icon(
                            modifier = Modifier
                                .size(40.dp)
                                .align(Alignment.CenterVertically)
                                .padding(start = 10.dp),
                            imageVector = Icons.Outlined.ArrowDropDown,
                            contentDescription = "Menu",
                            tint = Neutral7
                    )
                }

                Text(
                        ApiConstants.name,
                        color = Neutral8,
                        modifier = Modifier
                            .wrapContentWidth()
                            .padding(
                                    start = 10.dp,
                            ),
                        style = SmallHeadingStyle,
                        textAlign = TextAlign.Start
                )
            }


            Row(
                    modifier = Modifier
                        .weight(1f).align(Alignment.Top)
                        .padding(end = 10.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.End
            ) {
                IconButton(
                        modifier = Modifier.padding(
                                start = 5.dp,
                                top = 8.dp
                        ),
                        onClick = onDrawerClicked,
                ) {
                    Icon(
                            modifier = Modifier.size(25.dp),
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "Menu",
                            tint = Neutral7
                    )
                }
            }

            /*Column(modifier = Modifier.weight(1f).padding(end = 10.dp), horizontalAlignment = Alignment.End) {
                Text(
                        text = "Name",
                        modifier = Modifier.padding(
                                top = 10.dp,
                        ),
                        color = Neutral7,
                        fontSize = 20.sp
                )
                Text(
                        text = "Role",
                        modifier = Modifier.padding(
                                top = 4.dp,
                        ),
                        color = Neutral7,
                        fontSize = 16.sp
                )
                Text(
                        text = "Number",
                        modifier = Modifier.padding(
                                top = 4.dp,
                        ),
                        color = Neutral7,
                        fontSize = 16.sp
                )
            }*/
        }
    }
}
