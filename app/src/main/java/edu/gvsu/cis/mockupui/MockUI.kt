package edu.gvsu.cis.mockupui

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    val options = listOf("Today", "Archive", "Profile")
    var selectedOption by remember { mutableStateOf(options[0]) }
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier
        .fillMaxSize()) {
        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth(0.95f)
            .padding(top = 25.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Text("Today's Theme", modifier = Modifier, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Image(
                modifier = Modifier.size(30.dp),
                painter = painterResource(id = R.drawable.img_6),
                contentDescription = null

            )
            Text("0")
        }
        Row() {
        Text(theme, modifier = Modifier.padding(
            vertical = 15.dp), fontSize = 30.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
            }
        Row(modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(.4f)
            .padding(15.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.fillMaxWidth(0.5f)) {
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonColors(
                        Color.Green,
                        contentColor = Color.Black,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = Color.White
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    )
                ) {
                    Column() {
                        Box(
                            modifier = Modifier,
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                modifier = Modifier.size(170.dp),
                                painter = painterResource(id = R.drawable.img_4),
                                contentDescription = null

                            )
                        }
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Text(
                                text = "This or That",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier.padding(bottom = 15.dp)
                            )
                            Text("Pick a side", color = Color.Gray)
                        }
                    }
                }
            }
            Column(modifier = Modifier.fillMaxWidth(1f)) {
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonColors(
                        Color.Yellow,
                        contentColor = Color.Black,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = Color.White
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    )
                ) {
                    Column() {
                        Box(
                            modifier = Modifier,
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                modifier = Modifier.size(170.dp),
                                painter = painterResource(id = R.drawable.img_5),
                                contentDescription = null

                            )
                        }
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Text(
                                text = "Chrono",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier.padding(bottom = 15.dp)
                            )
                            Text("Order events", color = Color.Gray)
                        }
                    }
                }
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(0.6f)
            .padding(start = 15.dp, end = 15.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.fillMaxWidth(0.5f)) {
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonColors(
                        Color.Blue,
                        contentColor = Color.Black,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = Color.White
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    )
                ) {
                    Column() {
                        Box(
                            modifier = Modifier,
                            contentAlignment = Alignment.Center
                        ) {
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
            }
            Column(modifier = Modifier.fillMaxWidth(1f)) {
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonColors(
                        Color.White,
                        contentColor = Color.Black,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = Color.White
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    )
                ) {
                    Column() {
                        Box(
                            modifier = Modifier,
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                modifier = Modifier.size(170.dp),
                                painter = painterResource(id = R.drawable.img_3),
                                contentDescription = null

                            )
                        }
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            options.forEach { option ->
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    RadioButton(
                        selected = (option == selectedOption),
                        onClick = { selectedOption = option }
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(option)
                }
            }
        }
        Row(modifier = Modifier.fillMaxHeight(1f)) {
            Text("Designed by Synjin Shanley")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MockUIPreview() {
    MockupUITheme() {
        MockUI()
    }
}