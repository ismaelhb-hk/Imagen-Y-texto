package com.ismael.imagenytexto

import android.R.attr.x
import android.R.attr.y
import android.media.Image
import android.os.Bundle
import android.text.Layout
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ismael.imagenytexto.ui.theme.ImagenYtextoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppImagenTexto()



        }
    }
}

@Composable
fun AppImagenTexto() {
    var colorFondo by remember{ mutableStateOf(Color.Blue) }
    var posicionTexto by remember {mutableStateOf(Offset(200f,200f)) }
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(all = 20.dp)
        .background(colorFondo)) {
        Button(
            onClick = {colorFondo = colorAleatorio()},
            modifier = Modifier.align(Alignment.BottomEnd)

        ) {

            Text(
                text = "Cambiar",
                color = Color.Red,
                fontSize = 15.sp)
        }
        Image(
            painter = painterResource(id = R.drawable.moto),
            contentDescription = "Imagen de un Perro bien duro",
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()


        )
        //OffSet : clase que representa desplazamiento bidimensional
        //pointerInput Funcion de extension detecta eventos
        //DetectDragGestures
        Text(
            text = "oferta Movil",
            color = Color.Blue ,
            fontSize = 40.sp,
            modifier = Modifier
                .align (Alignment.Center)
                .offset {
                    IntOffset(posicionTexto.x.toInt(), posicionTexto.y.toInt())
                }
                .pointerInput(Unit){
                    detectDragGestures { change, dragAmount ->
                        change.consume()//Para que no se activen otros eventos
                        posicionTexto = Offset(
                            posicionTexto.x + dragAmount.x,
                            posicionTexto.y + dragAmount.y
                        )
                    }
                }

        )
    }
}
fun colorAleatorio(): Color{
val rojo = kotlin.random.Random.nextFloat()
val verde = kotlin.random.Random.nextFloat()
val azul = kotlin.random.Random.nextFloat()
return Color(rojo,verde,azul)
}

@Preview
@Composable
fun Preview() {
    AppImagenTexto()

}