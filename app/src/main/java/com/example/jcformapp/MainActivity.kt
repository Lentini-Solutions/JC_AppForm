package com.example.jcformapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.jcformapp.components.CustomDialog
import com.example.jcformapp.model.User
import com.example.jcformapp.screens.MainPreview
import com.example.jcformapp.screens.MainView
import com.example.jcformapp.ui.theme.JCFormAppTheme
import com.example.jcformapp.utils.userFormatter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCFormAppTheme {
                var openDialog by remember { mutableStateOf(false) }
                var cleanForm by remember { mutableStateOf(false) }
                var userFilled = User(name = "", surname = "", height = 0)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        onSave = { user ->
                            userFilled = User(
                                name = user.name,
                                surname = user.surname,
                                height = user.height,
                                birthdate = user.birthdate,
                                occupation = user.occupation,
                                notes = user.notes
                            )
                            openDialog = true
                        },
                        isClean = cleanForm,
                        onCleaned = { cleanForm = false }
                    )

                    if(openDialog){
                        CustomDialog(
                            info = userFormatter(userFilled),
                            title = R.string.dialog_title,
                            confirmRes = R.string.clean){ clean ->
                            cleanForm = clean
                            openDialog = false
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JCFormAppTheme {
        MainPreview()
    }
}