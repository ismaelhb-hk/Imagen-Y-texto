package com.ismael.imagenytexto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ismael.imagenytexto.ui.theme.ImagenYtextoTheme
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.ui.graphics.toArgb
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.graphics.graphicsLayer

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
   // var colorFondo by remember{ mutableStateOf(Color.Blue) }
    //var posicionTexto by remember {mutableStateOf(Offset(200f,200f)) }
    val ColorSaver = Saver<Color, Int>(
        save = {it.toArgb()},
        restore = { Color (it)}
    )
    val OffsetSaver = listSaver<Offset, Float>(
        save = { listOf(it.x,it.y) },
        restore = { Offset(it[0],it[1] ) }
    )
    var colorFondo by rememberSaveable (stateSaver = ColorSaver){mutableStateOf(Color.Blue)}
    var posicionTexto by rememberSaveable(stateSaver = OffsetSaver) {
        mutableStateOf(Offset(0f,0f))
    }
    var anchoTexto by remember{ mutableStateOf(0f) }
    var altoTexto by remember { mutableStateOf(0f) }
    var altoPantalla by remember { mutableStateOf(0f) }
    var anchoPantalla by remember { mutableStateOf(0f) }

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(all = 20.dp)
        .background(colorFondo)
        .onGloballyPositioned{coordinates ->
            anchoPantalla = coordinates.size.width.toFloat()
            altoPantalla = coordinates.size.height.toFloat()
        }
    ){
        ImagenInteractiva()
        Button(
            onClick = {colorFondo = colorAleatorio()},
            modifier = Modifier.align(Alignment.BottomEnd)

        ) {

            Text(
                text = "Cambiar",
                color = Color.Red,
                fontSize = 15.sp)
        }
        //Image(
          //  painter = painterResource(id = R.drawable.moto),
           // contentDescription = "Imagen de un Perro bien duro",
            //modifier = Modifier
              //  .align(Alignment.Center)
                //.fillMaxSize()


        //)

        //OffSet : clase que representa desplazamiento bidimensional
        //pointerInput Funcion de extension detecta eventos
        //DetectDragGestures
        Text(
            text = "oferta Movil",
            color = Color.Red ,
            fontSize = 40.sp,
            modifier = Modifier
                .align (Alignment.Center)
                .offset {
                    IntOffset(posicionTexto.x.toInt(), posicionTexto.y.toInt())
                }
                .onGloballyPositioned{ coordinates ->
                    anchoTexto = coordinates.size.width.toFloat()
                    altoTexto = coordinates.size.height.toFloat()

                    if (posicionTexto == Offset(0f,0f)){
                        posicionTexto = Offset((anchoPantalla - anchoTexto) / 2, (altoPantalla -altoTexto) / 2)
                    }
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

@Composable
fun ImagenInteractiva(){
    var escala by remember {mutableStateOf(1f) }
    var posicion by remember { mutableStateOf(Offset.Zero) }
    var rotacion by remember { mutableStateOf(0f) }
    Box(modifier = Modifier
        .fillMaxSize()
        .pointerInput(Unit){detectTransformGestures { _, desplazamiento, zoom, rotacionAngulo->
            escala *= zoom
            posicion += desplazamiento
            rotacion += rotacionAngulo
        }
        }
        , contentAlignment = Alignment.Center)
    {
        Image(
            painter = painterResource(id = R.drawable.moto),
            contentDescription = "Imagen de un Perro bien duro",
            modifier = Modifier
                .graphicsLayer(
                    scaleX = escala.coerceIn(0.5f,3f),
                    scaleY = escala.coerceIn(0.5f,3f),
                    translationX = posicion.x,
                    translationY = posicion.y
                )

        )
    }
}