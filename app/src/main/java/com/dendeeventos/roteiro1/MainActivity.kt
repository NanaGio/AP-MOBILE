package com.dendeeventos.roteiro1

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@SuppressLint("DefaultLocale")
@Composable
fun ItemPrato() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Image(
            painter = painterResource(id = R.drawable.macarrao),
            contentDescription = "Imagem do Prato",
            modifier = Modifier
                .padding(start = 30.dp)
                .size(100.dp)
        )

        Column(
            modifier = Modifier
                .padding(start = 20.dp, top = 10.dp)
                .weight(1f) // Faz a coluna ocupar o espaço central disponível
        ) {
            Text(
                text = "Macarrão",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            Text(
                text = "Macarrão com camarão. Leva também pedaços de carne de porco.",
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        }

        Column(
            modifier = Modifier
                .padding(start = 30.dp, top = 10.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "R$ ${String.format("%.2f", 29.90)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))


            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                ControleBotao(icone = R.drawable.reduzir)

                Text(
                    text = "1",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
                ControleBotao(icone = R.drawable.somar)
            }
        }
    }
}

@Composable
fun ControleBotao(icone: Int) {
    Button(
        onClick = { /* Ação */ },
        modifier = Modifier.size(24.dp),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
    ) {
        Image(
            painter = painterResource(id = icone),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewItemPrato() {
    ItemPrato()
}
