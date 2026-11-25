
package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import java.util.Locale
import kotlin.math.ceil

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        enableEdgeToEdge()


        setContent {
            CostOfElectricityTheme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // Näytetään sähkönkulutuslaskurin käyttöliittymä.

                    ElectricityCostScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ElectricityCostScreen(modifier: Modifier = Modifier) {

    // Eli remember säilyttää arvon käyttöliittymän päivittyessä.

    // consumption sisältää käyttäjän syöttämän kulutuksen tekstinä.
    var consumption by remember { mutableStateOf("") }


    // Alkuarvona käytetään 0,25 €/kWh
    var price by remember { mutableFloatStateOf(0.25f) }

    // reducedVat kertoo, onko alennettu 10 prosentin ALV valittu.
    // false tarkoittaa, että käytössä on normaali 24 prosentin ALV.
    var reducedVat by remember { mutableStateOf(false) }


    val roundedPrice = ceil(price * 100f) / 100f

    // Valitaan ALV-prosentti valintaruudun perusteella.
    // Valittuna 10 %, muuten 24 %.
    val vatPercent = if (reducedVat) 10 else 24

    // Muutetaan syöttökentän teksti numeroksi.

    val consumptionValue =
        consumption.replace(',', '.').toDoubleOrNull() ?: 0.0

    // Lasketaan sähkön hinta ilman ALV:tä:

    val electricityCost = consumptionValue * roundedPrice

    // Lasketaan ALV sähkön hinnasta.
    val vatCost = electricityCost * vatPercent / 100.0

    // Lasketaan lopullinen maksu lisäämällä ALV sähkön hintaan.
    val totalCost = electricityCost + vatCost


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Elikkäs näytetään sovelluksen otsikko.
        Text(text = "Cost of electricity")

        Spacer(modifier = Modifier.height(16.dp))

        // Kulutuksen syöttökenttä.

        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Näytetään sähkön hinta kahden desimaalin tarkkuudella.

        Text(
            text = "Price/kWh ${String.format(Locale.US, "%.2f", roundedPrice)}"
        )

        // Sliderilla käyttäjä voi muuttaa sähkön hintaa.

        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0.01f..1.00f
        )


        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )


            Text(text = "VAT 10%")
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Surface(
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                tonalElevation = 4.dp
            ) {
                // Näytetään lopullinen maksu pyöristettynä kokonaisiin euroihin.

                Text(
                    text = "${String.format(Locale.US, "%.0f", totalCost)}€",
                    modifier = Modifier.padding(
                        horizontal = 8.dp,
                        vertical = 12.dp
                    )
                )
            }
        }
    }
}
/*
 * Eli tämä sovellus laskee sähkön hinnan kulutuksen, sähkön yksikköhinnan
 * ja ALV-prosentin perusteella.
 *
 * Käyttäjä voi syöttää kulutuksen, säätää sähkön hintaa Sliderilla
 * ja valitsee, käytetäänkö 10 % vai 24 % ALV:tä. Vakiona on 24%
 *
 * Lopullinen maksu lasketaan lisäämällä sähkön hintaan ALV.
 * Tulos näytetään käyttöliittymän keskellä.
 */