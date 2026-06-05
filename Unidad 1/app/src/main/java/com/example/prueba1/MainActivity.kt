//package edu.pe.epis.duolingo
package com.example.prueba1

import kotlinx.coroutines.launch
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Preview(showSystemUi = true)
@Composable
fun BotonMagico() {
    var mostrar by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { mostrar = !mostrar }) {
            Text(if (mostrar) "Ocultar" else "Mostrar")
        }

        if (mostrar) {
            Text("¡Sorpresa!")
            Spacer(modifier = Modifier.height(8.dp))
            Text("¡Aquí estoy!")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MyBox() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.CenterEnd
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.Cyan)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun MyColumn() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Holamundo", fontSize = 20.sp)
        Text(text = "Hola", fontSize = 20.sp)
        Text(text = "Hola", fontSize = 20.sp)
    }
}

@Preview(showSystemUi = true)
@Composable
fun Actividad0() {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Black)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Cyan),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Leyder Omar", color = Color.Black)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Yellow),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Leyder Omar")
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Green),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Leyder Omar")
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Magenta),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Leyder Omar")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun Actividad1() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.spacedBy(50.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Cyan),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Leyder Omar", color = Color.Black)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Yellow),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Leyder Omar")
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Green),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Leyder Omar")
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Magenta),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Leyder Omar")
        }
    }
}



//@Preview(showSystemUi = true)
@Composable
fun MyTextField()
{
    var nombres by remember { mutableStateOf("") }
    var paterno by remember { mutableStateOf("") }
    var materno by remember { mutableStateOf("") }

    Column {
        Spacer(Modifier.height(50.dp))
        //Text(text="Ingresa tu nombre")
        OutlinedTextField(
            value = nombres,
            onValueChange = {
                nombres = if(it.contains("a"))
                    it.replace(oldValue = "a", newValue = "A")
                else
                    it

            },
//            enabled = false,
            isError = false,
            //placeholder = { Text("Ingrese su nombre")}
            label = { Text("Ingrese su nombre")}
        )
        OutlinedTextField(value = paterno, onValueChange = { paterno = it }, label = { Text("Ingrese su ap. paterno")})
        OutlinedTextField(value = materno, onValueChange = { materno = it }, label = { Text("Ingrese su ap. materno")})
    }

}


@Preview
@Composable
fun MyGame()
{
    var botonActivado by remember { mutableStateOf(true) }
    var veces = rememberSaveable {mutableStateOf(0)}
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        Column {
            Button(onClick = {
                veces.value = veces.value + 1
                if(veces.value>=5)
                    botonActivado = false
            }, enabled = botonActivado

            ) {Text("Pulsar")}
            Text("Haz pulsado ${veces.value} vece(s)")

        }

    }
}

@Preview(showSystemUi = true)
@Composable
fun TextExample() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hola Mundo",
            fontSize = 24.sp
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun TextFieldExample() {

    var texto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        TextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Ingrese su nombre") }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun OutlinedTextFieldExample() {

    var correo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ButtonExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {}
        ) {
            Text("Guardar")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun OutlinedButtonExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedButton(
            onClick = {}
        ) {
            Text("Cancelar")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun TextButtonExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextButton(
            onClick = {}
        ) {
            Text("Ver más")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ImageExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen",
            modifier = Modifier.size(150.dp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun IconExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Inicio",
            modifier = Modifier.size(80.dp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ProgressExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CircularProgressIndicator()
    }
}

@Preview(showSystemUi = true)
@Composable
fun ProgressAdvancedExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        LinearProgressIndicator(
            progress = { 0.7f },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun SwitchExample() {

    var estado by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Switch(
            checked = estado,
            onCheckedChange = {
                estado = it
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun CheckboxExample() {

    var check by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        Checkbox(
            checked = check,
            onCheckedChange = {
                check = it
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun CheckboxTextExample() {

    var check by remember {
        mutableStateOf(false)
    }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = check,
            onCheckedChange = {
                check = it
            }
        )

        Text("Acepto los términos")
    }
}

@Preview(showSystemUi = true)
@Composable
fun CardExample() {

    Card(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Producto")
            Text("$150")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun SurfaceExample() {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Text(
            text = "Contenido Surface",
            modifier = Modifier.padding(20.dp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun BadgeExample() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        BadgedBox(
            badge = {
                Badge {
                    Text("5")
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = null,
                modifier = Modifier.size(60.dp)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun DividerExample() {

    Column(
        modifier = Modifier.padding(20.dp)
    ) {

        Text("Sección 1")

        HorizontalDivider()

        Text("Sección 2")
    }
}

@Preview(showSystemUi = true)
@Composable
fun DropdownExample() {

    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {

        Button(
            onClick = { expanded = true }
        ) {
            Text("Mostrar menú")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            DropdownMenuItem(
                text = { Text("Opción 1") },
                onClick = { expanded = false }
            )

            DropdownMenuItem(
                text = { Text("Opción 2") },
                onClick = { expanded = false }
            )

            DropdownMenuItem(
                text = { Text("Opción 3") },
                onClick = { expanded = false }
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun SliderExample() {

    var valor by remember {
        mutableFloatStateOf(50f)
    }

    Column(
        modifier = Modifier.padding(20.dp)
    ) {

        Slider(
            value = valor,
            onValueChange = {
                valor = it
            },
            valueRange = 0f..100f
        )

        Text("Valor: ${valor.toInt()}")
    }
}

@Preview(showSystemUi = true)
@Composable
fun AlertDialogExample() {

    AlertDialog(
        onDismissRequest = {},
        title = {
            Text("Confirmación")
        },
        text = {
            Text("¿Desea continuar?")
        },
        confirmButton = {
            Button(onClick = {}) {
                Text("Aceptar")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showSystemUi = true)
@Composable
fun NavigationComponentsExample() {

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Text(
                    text = "Menú Principal",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 20.sp
                )

                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Inicio") },
                    selected = false,
                    onClick = {}
                )

                NavigationDrawerItem(
                    label = { Text("Perfil") },
                    selected = false,
                    onClick = {}
                )

                NavigationDrawerItem(
                    label = { Text("Configuración") },
                    selected = false,
                    onClick = {}
                )
            }
        }
    ) {

        Scaffold(

            topBar = {

                TopAppBar(
                    title = {
                        Text("Mi Aplicación")
                    },

                    navigationIcon = {

                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {

                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menú"
                            )
                        }
                    }
                )
            },

            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState
                )
            },

            floatingActionButton = {

                FloatingActionButton(
                    onClick = {

                        scope.launch {

                            snackbarHostState.showSnackbar(
                                message = "FAB presionado"
                            )
                        }
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Agregar"
                    )
                }
            },

            bottomBar = {

                NavigationBar {

                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = {
                            Icon(
                                Icons.Default.Home,
                                contentDescription = "Inicio"
                            )
                        },
                        label = {
                            Text("Inicio")
                        }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = "Perfil"
                            )
                        },
                        label = {
                            Text("Perfil")
                        }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = {
                            Icon(
                                Icons.Default.Settings,
                                contentDescription = "Configuración"
                            )
                        },
                        label = {
                            Text("Ajustes")
                        }
                    )
                }
            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Demostración de Scaffold",
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "TopAppBar + Drawer + BottomBar + FAB + Snackbar"
                )
            }
        }
    }
}