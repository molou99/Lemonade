package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MaLemonade(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MaLemonade( modifier: Modifier = Modifier) {
    //Etape de preparation de la citronnade
    var currentStep by remember { mutableStateOf("select") }

    //compteur de pressions pour l'etape squeeze
    var squeezeCount by remember {mutableStateOf(0)}
    val requiredSqueeze = 3 //nombre de pressions necessaire pour etre à l etape suivante

    //choix des images selon les etapes
    val imageRes = when (currentStep){
        "select" -> R.drawable.lemon_tree   //arbre
        "squeeze" -> R.drawable.lemon_squeeze //citron
        "drink" -> R.drawable.lemon_drink // citronnade
        "restart" -> R.drawable.lemon_restart //verre vide
        else -> R.drawable.lemon_tree

    }

    //affichage de texte pour chaque etape
    val textRes = when (currentStep){
        "select" -> R.string.lemon_select
        "squeeze" -> R.string.lemon_squeeze
        "drink" -> R.string.lemon_drink
        "restart" -> R.string.lemon_restart
        else -> R.string.lemon_select
    }
    //description pour l accessibilité
    val descriptionRes = when (currentStep) {
        "select" -> R.string.lemon_tree
        "squeeze" -> R.string.lemon
        "drink" -> R.string.glass_of_lemonade
        "restart" -> R.string.empty_glass
        else -> R.string.lemon_tree
    }

    //mise en page centré
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFEF9E4)) //couleur de la page
            .padding(16.dp)

    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .background(Color(0xFFEFD807)) // Jaune or
                .border(2.dp, Color(0xFFE6B400)) // Bordure dorée
                .padding(vertical = 20.dp), // Espacement vertical
            contentAlignment = Alignment.Center
        ){
            // pour le header en haut de la page
            Text(
                text = "Ma Lemonade ",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color.Black,

            )
        }

       //contenu centré
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = imageRes ),
                contentDescription = stringResource(id = descriptionRes),
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(30.dp)) //bordure arrondie
                    .background (Color(0xFFF6CCE6C)) // couleur de l image
                    .clickable{
                        //reaction des click par etape
                        when (currentStep){
                            "select" -> currentStep ="squeeze"
                            "squeeze" ->{
                                squeezeCount++
                                if (squeezeCount >= requiredSqueeze){
                                    squeezeCount = 0
                                    currentStep = "drink"
                                }

                            }
                            "drink" -> currentStep = "restart"
                            "restart" -> currentStep = "select"
                        }

                    }
                    .padding(16.dp)
            )
            //pour les textes de l appli
            Text(
                text = stringResource(id = textRes),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 16.dp) //espace entre l image et le texte

            )
        }

    }

}

@Preview(showBackground = true)
@Composable
fun MaLemonadePreview() {
    LemonadeTheme {
        MaLemonade()
    }
}