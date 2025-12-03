package com.example.diceroller.lemonada

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diceroller.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LemonadaApp(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            LemonadeTopBar()
        }
    ) { padding ->
        LemonadeBody(
            modifier.padding(padding)
        )
    }
}

@Composable
fun LemonadeBody(modifier: Modifier = Modifier) {

    val lemonadeSteps = listOf(
        LemonadeModel(R.string.lemon_tree, R.drawable.lemon_tree),
        LemonadeModel(R.string.lemon_squeeze, R.drawable.lemon_squeeze),
        LemonadeModel(R.string.lemon_drink, R.drawable.lemon_drink),
        LemonadeModel(R.string.lemon_restart, R.drawable.lemon_restart)
    )

    var currentStep by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(

            contentAlignment = Alignment.Center,
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .background(Color(0xffc3ecd2))
                .padding(16.dp)
                .clickable(onClick = {
                    currentStep = (currentStep + 1) % lemonadeSteps.size
                } )

        ) {
            Image(
                painter = painterResource(lemonadeSteps[currentStep].image),
                contentDescription = null,
            )

        }
        Spacer(Modifier.height(16.dp))
        Text(text =  stringResource(lemonadeSteps[currentStep].title) , fontSize = 18.sp)

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeTopBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(

        title = {
            Text(stringResource(R.string.lemonade), color = Color.Black)
        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Yellow,
            titleContentColor = Color.White,

            )
    )
}


data class LemonadeModel(val title: Int, val image: Int)

