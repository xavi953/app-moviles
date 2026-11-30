package cl.duoc.reservaespacios.ui.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBusiness
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import cl.duoc.reservaespacios.model.Reserva
import cl.duoc.reservaespacios.ui.viewmodel.ReservasViewModel
import cl.duoc.reservaespacios.utils.numeroFecha

@Composable
fun AdminSolicitudesScreen(
    reservasViewModel: ReservasViewModel,
    modifier: Modifier = Modifier,
    onIrANuevoEspacio: () -> Unit = {},
    onIrACargarHorario: () -> Unit = {}
) {
    val context = LocalContext.current
    var ordenAscendente by remember { mutableStateOf(true) }

    val pendientesBase = reservasViewModel.reservas.filter { it.estado == "Pendiente" }
    val pendientes = if (ordenAscendente) {
        pendientesBase.sortedBy { numeroFecha(it.fecha) }
    } else {
        pendientesBase.sortedByDescending { numeroFecha(it.fecha) }
    }
    val revisadas = reservasViewModel.reservas.count { it.estado == "Aprobada" || it.estado == "Rechazada" }

    Column(modifier.fillMaxSize()) {
        Surface(color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
            Text(
                "Solicitudes",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    CuadroNumero(pendientes.size, "Pendientes", Modifier.weight(1f))
                    CuadroNumero(revisadas, "Revisadas hoy", Modifier.weight(1f))
                    CuadroNumero(reservasViewModel.espacios.size, "Espacios", Modifier.weight(1f))
                }
            }

            // Accesos rápidos exclusivos para vista administrativo / administrador
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onIrANuevoEspacio,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.AddBusiness,
                            contentDescription = "Nuevo espacio",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Nuevo espacio", style = MaterialTheme.typography.labelLarge)
                    }

                    FilledTonalButton(
                        onClick = onIrACargarHorario,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.UploadFile,
                            contentDescription = "Cargar horario",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Cargar horario", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Solicitudes pendientes",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = if (ordenAscendente) "Ordenar (Próximas)" else "Ordenar (Lejanas)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable { ordenAscendente = !ordenAscendente }
                    )
                }
            }

            if (pendientes.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "No hay solicitudes pendientes por revisar.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            items(pendientes, key = { it.id }) { reserva ->
                TarjetaSolicitud(
                    reserva = reserva,
                    reservasViewModel = reservasViewModel,
                    onAprobar = {
                        reservasViewModel.aprobar(reserva)
                        Toast.makeText(context, "Reserva aprobada", Toast.LENGTH_SHORT).show()
                    },
                    onRechazar = {
                        reservasViewModel.rechazar(reserva)
                        Toast.makeText(context, "Reserva rechazada", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }
}

@Composable
private fun CuadroNumero(numero: Int, texto: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text("$numero", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(texto, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun TarjetaSolicitud(
    reserva: Reserva,
    reservasViewModel: ReservasViewModel,
    onAprobar: () -> Unit,
    onRechazar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val usuario = reservasViewModel.usuarioPorCorreo(reserva.correoUsuario)
    val nombre = if (usuario != null) "${usuario.nombre} ${usuario.apellido}" else "Sin solicitante"
    val iniciales = if (usuario != null) (usuario.nombre.take(1) + usuario.apellido.take(1)).uppercase() else "?"
    val enEspera = reservasViewModel.listaDeEspera(reserva)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(iniciales, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(nombre, style = MaterialTheme.typography.titleSmall)
                    Text(
                        usuario?.rol ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (enEspera > 0) {
                    Surface(color = Color(0xFFF4C8BB), shape = RoundedCornerShape(50)) {
                        Text(
                            "Lista de espera: $enEspera",
                            color = Color(0xFF802F1A),
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            Text(reserva.espacio, style = MaterialTheme.typography.titleMedium)
            Text(
                "${reserva.fecha} · ${reserva.horario}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                reserva.motivo,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onAprobar, modifier = Modifier.weight(1f)) {
                    Text("APROBAR")
                }
                OutlinedButton(onClick = onRechazar, modifier = Modifier.weight(1f)) {
                    Text("RECHAZAR")
                }
            }
        }
    }
}
