package edu.gvsu.cis.mockupui

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.gvsu.cis.mockupui.ui.theme.MockupUITheme



@Composable
fun MockUI(modifier: Modifier = Modifier) {
    val theme: String = "Big Wigs"
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier
        .fillMaxSize()) {
        Row(horizontalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxWidth(0.65f)) {
            Text("Today's Theme", modifier = Modifier.padding(
                top = 25.dp
            )
                , fontWeight = FontWeight.Bold, color = Color.Gray)
        }
        Text(theme, modifier = Modifier.padding(
            vertical = 15.dp
        )
            , fontSize = 30.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
        Row(modifier = Modifier
            .fillMaxWidth(0.95f)
            .padding(15.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = {},
                    modifier = Modifier.size(160.dp, 250.dp),
                    shape = RoundedCornerShape (12.dp),
                    colors = ButtonColors(
                        Color.Green,
                        contentColor = Color.Black,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = Color.White
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    )) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "This or That",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 15.dp)
                    )
                    Text("Pick a side", color = Color.Gray)
                }
            }
            OutlinedButton(onClick = {},
                modifier = Modifier.size(260.dp, 250.dp),
                shape = RoundedCornerShape (12.dp),
                colors = ButtonColors(
                    Color.Yellow,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.White
                ),
                contentPadding = PaddingValues(
                    horizontal = 24.dp,
                    vertical = 12.dp
                )) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Chrono",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 15.dp)
                    )
                    Text("Order events", color = Color.Gray)
                }
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth(0.95f)
            .padding(start = 15.dp, end = 15.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = {},
                modifier = Modifier.size(160.dp, 250.dp),
                shape = RoundedCornerShape (12.dp),
                colors = ButtonColors(
                    Color.Blue,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.White
                ),
                contentPadding = PaddingValues(
                    horizontal = 24.dp,
                    vertical = 12.dp
                )) {
                Column() {
                    Box(modifier = Modifier,
                        contentAlignment = Alignment.Center) {
                        Image(
                            modifier = Modifier.size(170.dp),
                            painter = painterResource(id = R.drawable.img_2),
                            contentDescription = null

                        )
                    }
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Text(
                            text = "Links",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            modifier = Modifier.padding(bottom = 15.dp)
                        )
                        Text("Connect Cards", color = Color.Gray)
                    }
                }
            }
            OutlinedButton(onClick = {},
                modifier = Modifier.size(260.dp, 250.dp),
                shape = RoundedCornerShape (12.dp),
                colors = ButtonColors(
                    Color.White,
                    contentColor = Color.Black,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.White
                ),
                contentPadding = PaddingValues(
                    horizontal = 24.dp,
                    vertical = 12.dp
                )) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = "Knockout",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(bottom = 15.dp)
                    )
                    Text("Choose a winner", color = Color.Gray)
                }
            }
        }

        Row(modifier = Modifier.padding(top = 20.dp)) {
            OutlinedButton(onClick = {}, colors = ButtonColors(
                Color.White,
                contentColor = Color.Black,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.White
            ),) {
                Image(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(id = R.drawable.img_1),
                    contentDescription = null

                )
                Text(text = "Invite friends")
            }
        }

        Spacer(modifier = modifier.weight(1f))
        Text("Designed by Synjin Shanley", modifier = modifier.padding(bottom = 1.dp))


    }
}

@Preview(showBackground = true)
@Composable
fun MockUIPreview() {
    MockupUITheme() {
        MockUI()
    }
}