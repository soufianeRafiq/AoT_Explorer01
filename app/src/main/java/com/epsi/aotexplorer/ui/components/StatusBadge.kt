package com.epsi.aotexplorer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.epsi.aotexplorer.ui.theme.AliveGreen
import com.epsi.aotexplorer.ui.theme.DeceasedRed
import com.epsi.aotexplorer.ui.theme.UnknownGray

/**
 * Pastille de statut : point coloré + libellé FR.
 * Alive -> En vie (vert), Deceased -> Décédé (rouge), sinon Inconnu (gris).
 */
@Composable
fun StatusBadge(
    status: String?,
    modifier: Modifier = Modifier
) {
    val (label, color) = statusToLabelAndColor(status)
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        Spacer(
            Modifier
                .size(9.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun statusToLabelAndColor(status: String?): Pair<String, Color> =
    when (status?.lowercase()) {
        "alive" -> "En vie" to AliveGreen
        "deceased" -> "Décédé" to DeceasedRed
        else -> "Inconnu" to UnknownGray
    }

/** Libellé FR seul (réutilisé dans l'écran détail). */
fun statusLabelFr(status: String?): String =
    when (status?.lowercase()) {
        "alive" -> "En vie"
        "deceased" -> "Décédé"
        "unknown" -> "Inconnu"
        null -> "Inconnu"
        else -> status
    }
