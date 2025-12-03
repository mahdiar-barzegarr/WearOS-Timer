package ir.company.wearapp.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import ir.company.wearapp.presentation.services.triggerWearAlarm
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            MaterialTheme {

                var timerValue by remember {
                    mutableIntStateOf(15)
                }

                var timeLeft by remember {
                    mutableIntStateOf(timerValue)
                }

                var isRunning by remember {
                    mutableStateOf(false)
                }

                var showDialog by remember {
                    mutableStateOf(false)
                }

                LaunchedEffect(isRunning) {
                    while (isRunning && timeLeft > 0) {
                        delay(1000)
                        timeLeft--
                    }

                    if (isRunning && timeLeft == 0) {
                        isRunning = false
                        showDialog = true
                        timeLeft = timerValue
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colors.background),
                    contentAlignment = Alignment.Center
                )
                {
                    Column(
                        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier.size(60.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                progress = timeLeft / timerValue.toFloat(),
                                strokeWidth = 3.dp,
                                modifier = Modifier.fillMaxSize(),
                                indicatorColor = Color.Red
                            )
                            Text(
                                "$timeLeft",
                                style = MaterialTheme.typography.display2,
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(Modifier.height(12.dp))
                        Row {

                            Button(
                                onClick = {
                                    isRunning = !isRunning
                                    showDialog = false
                                },
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .size(40.dp)
                            ) {
                                Text(if (isRunning) "Stop" else "Start", fontSize = 12.sp)
                            }

                            Button(
                                onClick = {
                                    isRunning = false
                                    timeLeft = timerValue
                                },
                                modifier = Modifier.size(40.dp)
                            ) {
                                Text("Reset", fontSize = 12.sp)
                            }
                        }
                        Spacer(Modifier.height(12.dp))

                        Row {
                            Button(
                                onClick = {
                                    if (!isRunning && timerValue > 1) {
                                        timerValue--
                                        timeLeft = timerValue
                                    }
                                },
                                modifier = Modifier
                                    .padding(end = 10.dp)
                                    .size(30.dp)
                            ) {
                                Text("-")
                            }

                            Button(
                                onClick = {
                                    if (!isRunning) {
                                        timerValue++
                                        timeLeft = timerValue
                                    }
                                },
                                modifier = Modifier.size(30.dp)

                            ) {
                                Text("+")
                            }
                        }

                    }
                }

                if (showDialog)
                    triggerWearAlarm(this)
            }
        }
    }
}




