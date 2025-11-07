package com.example.testappfortren.ui.components


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testappfortren.ui.theme.Theme


@Composable
fun Chips(
    chipsInfo: ChipsInfo,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.height(24.dp),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp),
        colors = when (chipsInfo.isActive) {
            true -> ButtonDefaults.buttonColors(containerColor = Color(0xff2a3016))
            false -> ButtonDefaults.buttonColors(containerColor = Color(0xff323232))
        }
    ) {
        Text(
            text = chipsInfo.name, color = Theme.colors.whiteMain,
            style = Theme.typography.body1,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        if (chipsInfo.isActive) {
            Icon(
                imageVector = Icons.Default.Clear,
                contentDescription = null,
                tint = Color(0xffcbee74),
                modifier = Modifier
                    .size(15.dp)
                    .padding(top = 2.dp)
            )
        }
    }
}

data class ChipsInfo(
    val name: String,
    val isActive: Boolean
)

@Preview
@Composable
fun PreviewTap() {
    val chipsInfo = ChipsInfo(
        "For Home",
        isActive = true
    )
    Chips(
        chipsInfo,
        onClick = {}
    )
}