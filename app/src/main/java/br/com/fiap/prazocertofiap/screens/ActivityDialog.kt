package br.com.fiap.prazocertofiap.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.fiap.prazocertofiap.model.Activity

@Composable
fun ActivityDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    activity: Activity = Activity(),
    operacao: String
) {

    // Definindo o estado dos campos
    var title by remember { mutableStateOf(activity.title) }
    var discipline by remember { mutableStateOf(activity.discipline) }
    var dataDelivered: String by remember { mutableStateOf(activity.dataDelivered.toString()) }
    var itDelivered by remember { mutableStateOf(activity.itDelivered) }

    // Criando o AlertDialog
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = operacao)
        },
        text = {
            Column(){
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                    },
                    label = {
                        Text(text = "Título da atividade")
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = discipline,
                    onValueChange = {
                        discipline = it
                    },
                    label = {
                        Text(text = "Disciplina")
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = dataDelivered.toString(),
                    onValueChange = {
                        dataDelivered = it
                    },
                    label = {
                        Text(text = "Data da entrega")
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = itDelivered,
                        onCheckedChange = {
                            itDelivered = it
                        }
                    )
                    Text(text = "Entregue")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val newActivity = Activity(
                        title = title,
                        discipline = discipline,
                        dataDelivered = dataDelivered,
                        itDelivered = itDelivered
                    )
                    onConfirm()
                }
            ) {
                Text(text = "Confirmar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismiss()
                }
            ) {
                Text(text = "Cancelar")
            }
        }
    )
}