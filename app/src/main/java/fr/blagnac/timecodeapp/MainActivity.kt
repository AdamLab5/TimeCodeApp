package fr.blagnac.timecodeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.time.LocalTime
import fr.blagnac.timecodeapp.ui.theme.TimeCodeAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = TimeCodeDatabase
            .getDatabase(this)
            .timeCodeDao()

        setContent {
            TimeCodeAppTheme {
                HomeScreen(dao)
            }
        }
    }
}

@Composable
fun HomeScreen(dao: TimeCodeDao) {

    val sessions by dao.getAll().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "TimeCode",
                style = MaterialTheme.typography.headlineMedium
            )

            Button(
                onClick = {
                    scope.launch {
                        dao.insert(
                            TimeCode(
                                time = LocalTime.now().toString()
                            )
                        )
                    }
                }
            ) {
                Text("Ajouter un TimeCode")
            }

            sessions.forEach { session ->
                var noteText by remember(session.id) {
                    mutableStateOf(session.note)
                }

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        BasicTextField(
                            value = noteText,
                            onValueChange = { newText ->
                                noteText = newText
                            },
                            modifier = Modifier
                                .width(200.dp)
                                .height(30.dp),
                            textStyle = TextStyle(
                                fontSize = 16.sp,
                                color = Color.Black
                            ),
                            singleLine = true
                        )

                        Text("Début : ${session.time}")

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(onClick = {
                                scope.launch {
                                    dao.update(session.copy(note = noteText))
                                }
                            }) {
                                Text("Enregistrer")
                            }

                            Button(
                                onClick = {
                                    scope.launch {
                                        dao.delete(session)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Red
                                )
                            ) {
                                Text("Supprimer")
                            }
                        }
                    }
                }
            }
        }
    }
}
