package uz.ttpu.composearchlab.ui.theme.signin


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TastePickerBottomBar(
    likedCount: Int,
    required: Int,
    canContinue: Boolean,
    onContinueClick: () -> Unit,
    onSkipClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(
            topStart = 24.dp,
            topEnd = 24.dp
        ),
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = {
                        (likedCount.toFloat() / required).coerceIn(0f, 1f)
                    },
                    modifier = Modifier.size(52.dp)
                )

                Text(text = "$likedCount/$required")
            }

            Text(
                text = "Pick $required artists you like",
                modifier = Modifier.weight(1f)
            )

            TextButton(
                onClick = onSkipClick
            ) {
                Text("Later")
            }

            Button(
                onClick = onContinueClick,
                enabled = canContinue
            ) {
                Text("Continue")
            }
        }
    }
}
