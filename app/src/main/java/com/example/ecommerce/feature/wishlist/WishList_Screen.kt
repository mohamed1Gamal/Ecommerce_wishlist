package com.example.ecommerce.feature.wishlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecommerce.R

@Composable
fun WishListScreen() {
    val primary: Color = Color(0xff004182)
    val black: Color = Color(0xff06004F)
    val orange: Color = Color(0xffF89209)
    val gold: Color = Color(0xffFBE1C8)
    var fieldValue by remember {
        mutableStateOf("")
    }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Image(painter = painterResource(R.drawable.lgog_route), contentDescription = null)
            Spacer(modifier = Modifier.height(18.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    modifier = Modifier
                        .weight(1F)
                        .border(
                            width = 1.dp,
                            color = primary,
                            shape = RoundedCornerShape(25.dp)
                        ),
                    prefix = {
                        Icon(painterResource(R.drawable.icon_search),contentDescription = null)
                    },
                    placeholder = {
                        Text("what do you search for?", style = TextStyle(
                            color = primary.copy(alpha = 0.6F),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W300
                        ))
                    },
                    value = fieldValue,
                    onValueChange = {textValue->
                        fieldValue = textValue
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    )
                )
                Spacer(modifier = Modifier.width(24.dp))
                Image(painter = painterResource(R.drawable.cart), contentDescription = null,)
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,

                modifier = Modifier.
                        height(123.dp).
                        border(
                            width = 1.dp,
                            color = primary.copy(alpha = 0.3F),
                            shape = RoundedCornerShape(16.dp))

            ) {
                Box(
                    modifier = Modifier
                        .width(110.dp)
                        .height(123.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(

                        painter = painterResource(R.drawable.shoes), contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                        )
                }
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Nike Air Jordon",style = TextStyle(
                            color = black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.W500
                        ))
                        Icon(painterResource(R.drawable.favourite),contentDescription = null, tint = primary)
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(painterResource(R.drawable.dot),contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Black color",style = TextStyle(
                            color = black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W400
                        ))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("EGP 1,200",style = TextStyle(
                                color = black,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.W500
                            ))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("EGP 1,500",style = TextStyle(
                                color = black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.W400,
                                textDecoration = TextDecoration.LineThrough
                            ))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 1.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primary, contentColor = Color.White),
                            onClick = {}
                        ) {
                            Text(text = "Add to Cart",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.W400,
                                maxLines = 1,
                                softWrap = false)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,

                modifier = Modifier.
                height(123.dp).
                border(
                    width = 1.dp,
                    color = primary.copy(alpha = 0.3F),
                    shape = RoundedCornerShape(16.dp))

            ) {
                Box(
                    modifier = Modifier
                        .width(110.dp)
                        .height(123.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(

                        painter = painterResource(R.drawable.dress), contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Tall Cotton Dress",style = TextStyle(
                            color = black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.W500
                        ))
                        Icon(painterResource(R.drawable.favourite),contentDescription = null, tint = primary)
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(painterResource(R.drawable.dot),contentDescription = null, tint = orange)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Orange color",style = TextStyle(
                            color = black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W400
                        ))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("EGP 600",style = TextStyle(
                                color = black,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.W500
                            ))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("EGP 750",style = TextStyle(
                                color = black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.W400,
                                textDecoration = TextDecoration.LineThrough
                            ))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 1.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primary, contentColor = Color.White),
                            onClick = {}
                        ) {
                            Text(text = "Add to Cart",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.W400,
                                maxLines = 1,
                                softWrap = false)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,

                modifier = Modifier.
                height(123.dp).
                border(
                    width = 1.dp,
                    color = primary.copy(alpha = 0.3F),
                    shape = RoundedCornerShape(16.dp))

            ) {
                Box(
                    modifier = Modifier
                        .width(110.dp)
                        .height(123.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(

                        painter = painterResource(R.drawable.watch), contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("GUESS Women’s",style = TextStyle(
                            color = black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.W500
                        ))
                        Icon(painterResource(R.drawable.favourite),contentDescription = null, tint = primary)
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(painterResource(R.drawable.dot),contentDescription = null, tint = gold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Gold Watch",style = TextStyle(
                            color = black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.W400
                        ))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("EGP 1,200",style = TextStyle(
                                color = black,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.W500
                            ))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("EGP 1,500",style = TextStyle(
                                color = black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.W400,
                                textDecoration = TextDecoration.LineThrough
                            ))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 1.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = primary, contentColor = Color.White),
                            onClick = {}
                        ) {
                            Text(text = "Add to Cart",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.W400,
                                maxLines = 1,
                                softWrap = false)
                        }
                    }
                }
            }
        }


}