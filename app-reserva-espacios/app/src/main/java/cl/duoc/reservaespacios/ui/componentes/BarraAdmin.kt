package cl.duoc.reservaespacios.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.reservaespacios.ui.theme.AmarilloDuoc
import cl.duoc.reservaespacios.ui.theme.NegroDuoc

// Franja negra superior con texto amarillo (solo visible para Administrativo / Administrador)
@Composable
fun BarraAdmin(titulo: String = "VISTA ADMINISTRATIVO") {
    Text(
        text = titulo.ifBlank { "VISTA ADMINISTRATIVO" },
        color = AmarilloDuoc,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.5.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .background(NegroDuoc)
            .padding(vertical = 4.dp)
    )
}
