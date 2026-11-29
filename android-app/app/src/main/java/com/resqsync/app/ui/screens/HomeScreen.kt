package com.resqsync.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.resqsync.app.models.EmergencyReport
import com.resqsync.app.models.RescueUpdate
import com.resqsync.app.models.UrgencyLevel
import com.resqsync.app.ui.theme.ResQSyncBlueContainer
import com.resqsync.app.ui.theme.ResQSyncEmergencyRed
import com.resqsync.app.ui.theme.ResQSyncPrimaryBlue
import com.resqsync.app.ui.theme.ResQSyncSuccessGreen
import com.resqsync.app.ui.theme.ResQSyncTextDark
import com.resqsync.app.ui.theme.ResQSyncTextMuted
import com.resqsync.app.ui.theme.ResQSyncWarningOrange
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    statusMessage: String,
    discoveredDeviceNames: List<String>,
    connectedCount: Int = 0,
    totalReportsCount: Int = 0,
    recentReports: List<EmergencyReport> = emptyList(),
    rescueUpdates: List<RescueUpdate> = emptyList(),
    onStartNearby: () -> Unit,
    onStopNearby: () -> Unit,
    onReportEmergency: () -> Unit
) {
    val dateFormat = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top App Header & Connectivity Badge
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ResQSync",
                    style = MaterialTheme.typography.headlineMedium,
                    color = ResQSyncTextDark
                )
                Text(
                    text = "Decentralized emergency mesh",
                    style = MaterialTheme.typography.bodySmall,
                    color = ResQSyncTextMuted
                )
            }

            Surface(
                shape = CircleShape,
                color = if (connectedCount > 0)
                    ResQSyncSuccessGreen.copy(alpha = 0.12f)
                else
                    MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(
                    1.dp,
                    if (connectedCount > 0) ResQSyncSuccessGreen.copy(alpha = 0.3f) else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (connectedCount > 0) Icons.Default.Wifi else Icons.Default.WifiOff,
                        contentDescription = null,
                        tint = if (connectedCount > 0) ResQSyncSuccessGreen else ResQSyncTextMuted,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = if (connectedCount > 0) "$connectedCount Connected" else "Offline Mesh",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (connectedCount > 0) ResQSyncSuccessGreen else ResQSyncTextMuted
                    )
                }
            }
        }

        // SOS Emergency Hero Trigger Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "EMERGENCY ASSISTANCE",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = ResQSyncEmergencyRed,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Broadcast SOS Alert",
                        style = MaterialTheme.typography.titleLarge,
                        color = ResQSyncTextDark
                    )
                }

                // High-impact Circular SOS Trigger Button
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    // Outer pulse ring
                    Box(
                        modifier = Modifier
                            .size(184.dp)
                            .background(
                                color = ResQSyncEmergencyRed.copy(alpha = 0.12f),
                                shape = CircleShape
                            )
                    )

                    Button(
                        onClick = onReportEmergency,
                        modifier = Modifier.size(160.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ResQSyncEmergencyRed,
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 14.dp
                        )
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "SOS",
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White,
                                letterSpacing = 1.5.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "SEND REPORT",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.9f),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = "Works without internet or cellular coverage",
                    style = MaterialTheme.typography.bodySmall,
                    color = ResQSyncTextMuted,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Network Status Overview Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatusRow(
                    icon = Icons.Default.Devices,
                    iconTint = ResQSyncPrimaryBlue,
                    title = "Nearby Mesh Devices",
                    value = if (discoveredDeviceNames.isEmpty())
                        "No nearby devices detected"
                    else
                        "${discoveredDeviceNames.size} discovered • $connectedCount connected"
                )

                StatusRow(
                    icon = Icons.Default.CloudDone,
                    iconTint = ResQSyncSuccessGreen,
                    title = "Cloud Synchronization",
                    value = if (statusMessage.isBlank()) "Ready for sync" else statusMessage
                )
            }
        }

        // Quick Controls Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onStartNearby,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ResQSyncPrimaryBlue)
            ) {
                Text(
                    text = "Start Network",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedButton(
                onClick = onStopNearby,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = ResQSyncTextDark),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Text(
                    text = "Stop",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        // Recent Reports Summary Section
        SectionCard(
            title = "Recent Emergency Reports",
            icon = Icons.Default.LocationOn,
            badgeText = if (totalReportsCount > 0) "$totalReportsCount Total" else null
        ) {
            if (recentReports.isEmpty()) {
                Text(
                    text = "No emergency reports recorded yet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ResQSyncTextMuted,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    recentReports.take(3).forEach { report ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = report.incidentType.name.replace('_', ' '),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = ResQSyncTextDark
                                    )
                                    Text(
                                        text = dateFormat.format(Date(report.createdAt)),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ResQSyncTextMuted
                                    )
                                }

                                UrgencyChip(urgency = report.urgency)
                            }
                        }
                    }
                }
            }
        }

        // Rescue Announcements Section
        SectionCard(
            title = "Rescue Broadcasts",
            icon = Icons.Default.Campaign,
            badgeText = if (rescueUpdates.isNotEmpty()) "${rescueUpdates.size} Updates" else null
        ) {
            if (rescueUpdates.isEmpty()) {
                Text(
                    text = "No rescue team broadcasts currently available.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ResQSyncTextMuted,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rescueUpdates.take(2).forEach { update ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = ResQSyncBlueContainer,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, ResQSyncPrimaryBlue.copy(alpha = 0.2f))
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = update.message,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = ResQSyncTextDark,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = dateFormat.format(Date(update.createdAt)),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ResQSyncPrimaryBlue
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun StatusRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(iconTint.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = ResQSyncTextDark
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                color = ResQSyncTextMuted
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    icon: ImageVector,
    badgeText: String? = null,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = ResQSyncPrimaryBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = ResQSyncTextDark
                    )
                }

                if (badgeText != null) {
                    Surface(
                        color = ResQSyncPrimaryBlue.copy(alpha = 0.1f),
                        shape = CircleShape
                    ) {
                        Text(
                            text = badgeText,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = ResQSyncPrimaryBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            content()
        }
    }
}

@Composable
private fun UrgencyChip(urgency: UrgencyLevel) {
    val (bgColor, textColor) = when (urgency) {
        UrgencyLevel.CRITICAL -> ResQSyncEmergencyRed.copy(alpha = 0.15f) to ResQSyncEmergencyRed
        UrgencyLevel.HIGH -> ResQSyncWarningOrange.copy(alpha = 0.15f) to ResQSyncWarningOrange
        UrgencyLevel.MEDIUM -> ResQSyncPrimaryBlue.copy(alpha = 0.15f) to ResQSyncPrimaryBlue
        UrgencyLevel.LOW -> ResQSyncSuccessGreen.copy(alpha = 0.15f) to ResQSyncSuccessGreen
        else -> ResQSyncPrimaryBlue.copy(alpha = 0.15f) to ResQSyncPrimaryBlue
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(6.dp)
    ) {
        Text(
            text = urgency.name,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }
}
