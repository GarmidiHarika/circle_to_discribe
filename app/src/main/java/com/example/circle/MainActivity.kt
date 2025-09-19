package com.example.circle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource // **Import this**
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.ui.theme.CircleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CircleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DraggableCircleScreen()
                }
            }
        }
    }
}

@Composable
fun DraggableCircleScreen() {
    // State to hold the circle's center and the size of the container Box
    var circleCenter by remember { mutableStateOf(Offset.Zero) }
    var containerSize by remember { mutableStateOf(IntSize.Zero) }
    val circleRadius = 150f

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- INFO TEXT ---
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Circle-to-Describe",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Display the current coordinates and radius
            Text(
                "Center: (${circleCenter.x.toInt()}, ${circleCenter.y.toInt()})",
                fontSize = 16.sp
            )
            Text(
                "Radius: ${circleRadius.toInt()}px",
                fontSize = 16.sp
            )
        }

        // --- IMAGE AND CANVAS BOX ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp)
                .background(Color.LightGray)
                .onSizeChanged { newSize ->
                    containerSize = newSize
                    if (circleCenter == Offset.Zero) {
                        circleCenter = Offset(
                            x = newSize.width / 2f,
                            y = newSize.height / 2f
                        )
                    }
                }
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        val newCenter = circleCenter + dragAmount
                        val clampedX = newCenter.x.coerceIn(0f, containerSize.width.toFloat())
                        val clampedY = newCenter.y.coerceIn(0f, containerSize.height.toFloat())
                        circleCenter = Offset(clampedX, clampedY)
                    }
                }
        ) {
            // **CODE CHANGE IS HERE**
            // Background Image from the drawable folder
            Image(
                painter = painterResource(id = R.drawable.my_background), // Changed from URL
                contentDescription = "Background Landscape",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Drawing Canvas on top of the Image
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = Color.Blue.copy(alpha = 0.3f),
                    center = circleCenter,
                    radius = circleRadius
                )
                drawCircle(
                    color = Color.White,
                    center = circleCenter,
                    radius = circleRadius,
                    style = Stroke(width = 4.dp.toPx())
                )
            }
        }
    }
}