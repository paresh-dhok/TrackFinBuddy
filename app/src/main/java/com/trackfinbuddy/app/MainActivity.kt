package com.trackfinbuddy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.trackfinbuddy.app.ui.TrackFinApp
import com.trackfinbuddy.app.ui.theme.TrackFinBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrackFinBuddyTheme {
                TrackFinApp()
            }
        }
    }
}
