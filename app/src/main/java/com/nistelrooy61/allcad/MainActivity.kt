package com.nistelrooy61.allcad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nistelrooy61.allcad.crs.Itrf96Converter
import com.nistelrooy61.allcad.crs.TurefZone

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val converter = Itrf96Converter(TurefZone.TM39)

        setContent {
            MaterialTheme {
                var selectedZone by remember { mutableStateOf(TurefZone.TM39) }
                // Örnek Trabzon/Akçaabat civarı test dönüşümü
                val sampleItrf = remember(selectedZone) {
                    converter.setZone(selectedZone)
                    converter.wgs84ToItrf(41.0205, 39.5702)
                }

                Scaffold(
                    topBar = {
                        @OptIn(ExperimentalMaterial3Api::class)
                        TopAppBar(title = { Text("AllCad - ITRF96 GIS/CAD") })
                    }
                ) { padding ->
                    Column(
                        modifier = Modifier
                            .padding(padding)
                            .padding(16.dp)
                            .fillMaxSize(),
