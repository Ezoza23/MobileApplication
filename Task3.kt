package uz.ttpu.composearchlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeArchLabTheme {
                Scaffold() { innerPadding ->
                    NameScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NameField(name: String, onNameChange: (String)->Unit, modifier:Modifier=Modifier){
    OutlinedTextField(
        value=name,
        onValueChange={onNameChange(it)},
        label={Text("Name")},
        modifier=modifier
    )
}
@Composable
fun NameScreen(modifier:Modifier=Modifier){
    var name by rememberSaveable {mutableStateOf("")}
    Column(modifier.padding(24.dp)){
        NameField(name, onNameChange = {name=it})
        Text(text="Hello, $name")
    }
}
@Preview(showBackground = true)
@Composable
fun NameFieldPreview() {
    ComposeArchLabTheme {
        NameField(
            name = "Amin",
            onNameChange = {}
        )
    }
}



