package com.hindi.news07.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddressCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Email : 100newsluck@gmail.com", fontWeight = FontWeight.Normal,
                fontSize = 18.sp
            )
            Text(
                text = "Phone No : +91 94586 75505", fontWeight = FontWeight.Normal,
                fontSize = 18.sp
            )
            Text(
                text = "Address : ",
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = """
                    News 07 Hindi
                    2nd Floor, Media Tower,  New Delhi, India
                    Pin: 110001
                """.trimIndent(),
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp
            )
        }
    }
}
