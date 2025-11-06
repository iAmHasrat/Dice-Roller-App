package com.example.diceroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diceroller.ui.theme.DiceRollerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent()
        {
            DiceRollerTheme {
                DiceRollerApp( )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DiceRollerApp()
{
    DiceWithButtonAndImage()
}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier=Modifier)
{
    var result by remember { mutableStateOf(1) };
    val imageResult = when(result){
        1-> R.drawable.dice_1;
        2-> R.drawable.dice_2;
        3-> R.drawable.dice_3;
        4-> R.drawable.dice_4;
        5-> R.drawable.dice_5;
        else-> R.drawable.dice_6;
    }
    val borelFont= FontFamily(Font(R.font.borel_regular ))
    Column(modifier=Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = "Dice App by Hasrat :)", style = TextStyle( fontSize = 16.sp, fontFamily = borelFont))

        Image(painter = painterResource(id = imageResult), contentDescription =result.toString() )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "You got ${if(result==6) " 6Hurray!!" else result}")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { result=(1..6).random() }) {
            Text(text = "Roll")
        }

    }
}

