package com.ankita.careerpilot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ankita.careerpilot.navigation.AppNavigation
import com.ankita.careerpilot.ui.theme.CareerPilotTheme
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        PDFBoxResourceLoader.init(applicationContext)

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            CareerPilotTheme {

                AppNavigation()

            }

        }

    }
}