package com.ipdm.registroempleados.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ipdm.registroempleados.data.Employee

@Composable
fun EmployeeRegistrationScreen(modifier: Modifier = Modifier) {
    var employees by remember { mutableStateOf(listOf<Employee>()) }

    var nombre by remember { mutableStateOf("") }
    var cargo by remember { mutableStateOf("") }
    var departamento by remember { mutableStateOf("") }
    var salario by remember { mutableStateOf("") }
    var fechaContratacion by remember { mutableStateOf("") }

    // Box centra el contenido y limita el ancho máximo, así se ve bien
    // tanto en celulares angostos como en tablets/pantallas grandes.
    Box(modifier = modifier.fillMaxSize()) {

        // Un único LazyColumn para TODA la pantalla (formulario + lista).
        // Esto es clave: si el formulario y la lista fueran un Column normal
        // (sin scroll propio), en landscape o con el teclado abierto el
        // contenido no entra y no hay forma de bajar para ver el resto.
        // Al poner todo dentro de un solo LazyColumn, la pantalla entera
        // scrollea como una unidad sin importar el tamaño de pantalla.
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // --- Ítem 1: Tarjeta del formulario ---
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Nuevo empleado",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        OutlinedTextField(
                            value = nombre,
                            onValueChange = { nombre = it },
                            label = { Text("Nombre completo") },
                            leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = cargo,
                            onValueChange = { cargo = it },
                            label = { Text("Cargo") },
                            leadingIcon = { Icon(Icons.Filled.Info, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = departamento,
                            onValueChange = { departamento = it },
                            label = { Text("Departamento") },
                            leadingIcon = { Icon(Icons.Filled.List, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Fila responsiva: en una pantalla angosta ocupan el ancho completo
                        // dividido entre los dos; siguen alineados prolijamente.
                        Row(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = salario,
                                onValueChange = { salario = it },
                                label = { Text("Salario") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.padding(4.dp))
                            OutlinedTextField(
                                value = fechaContratacion,
                                onValueChange = { fechaContratacion = it },
                                label = { Text("Fecha (dd/mm/aaaa)") },
                                leadingIcon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
                                singleLine = true,
                                modifier = Modifier.weight(1.2f)
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                if (nombre.isNotBlank()) {
                                    employees = employees + Employee(
                                        nombreCompleto = nombre,
                                        cargo = cargo,
                                        departamento = departamento,
                                        salario = salario,
                                        fechaContratacion = fechaContratacion
                                    )
                                    nombre = ""
                                    cargo = ""
                                    departamento = ""
                                    salario = ""
                                    fechaContratacion = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text("Registrar Empleado")
                        }
                    }
                }
            }

            // --- Ítem 2: encabezado "Empleados registrados (N)" ---
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Empleados registrados",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${employees.size}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // --- Ítem 3: estado vacío (solo si no hay empleados) ---
            if (employees.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        )
                    ) {
                        Text(
                            text = "Todavía no hay empleados registrados. Completá el formulario de arriba para agregar el primero.",
                            modifier = Modifier.padding(20.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                // --- Ítems siguientes: uno por cada empleado ---
                items(employees, key = { it.id }) { employee ->
                    EmployeeItem(
                        employee = employee,
                        onDelete = {
                            employees = employees.filter { it.id != employee.id }
                        }
                    )
                }
            }

            // Espacio final para que el último ítem no quede pegado al borde
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
fun EmployeeItem(employee: Employee, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Nombre destacado en la parte superior
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.padding(4.dp))
                Text(
                    text = employee.nombreCompleto.ifBlank { "(Sin nombre)" },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))

            // LazyRow con el resto de los datos, como chips deslizables
            val detalles = listOf(
                "Cargo: ${employee.cargo.ifBlank { "-" }}",
                "Depto: ${employee.departamento.ifBlank { "-" }}",
                "Salario: ${employee.salario.ifBlank { "-" }}",
                "Contratado: ${employee.fechaContratacion.ifBlank { "-" }}"
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(detalles) { dato ->
                    AssistChip(
                        onClick = {},
                        label = { Text(dato) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            labelColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Botón de eliminación en la parte inferior
            Button(
                onClick = onDelete,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                ),
                modifier = Modifier.align(Alignment.End)
            ) {
                Icon(Icons.Filled.Delete, contentDescription = null)
                Spacer(modifier = Modifier.padding(3.dp))
                Text("Eliminar")
            }
        }
    }
}
