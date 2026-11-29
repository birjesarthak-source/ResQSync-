package com.resqsync.app.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.resqsync.app.models.EmergencyLocation
import com.resqsync.app.models.EmergencyReport
import com.resqsync.app.models.IncidentType
import com.resqsync.app.models.NearbyPeer
import com.resqsync.app.models.RescueUpdate
import com.resqsync.app.models.UrgencyLevel
import com.resqsync.app.ui.screens.HomeScreen
import com.resqsync.app.ui.screens.NetworkScreen
import com.resqsync.app.ui.screens.ReportScreen
import com.resqsync.app.ui.screens.ReportsScreen
import com.resqsync.app.ui.screens.SettingsScreen
import com.resqsync.app.ui.screens.UpdatesScreen
import com.resqsync.app.ui.theme.ResQSyncBlueContainer
import com.resqsync.app.ui.theme.ResQSyncPrimaryBlue
import com.resqsync.app.ui.theme.ResQSyncTextDark
import com.resqsync.app.ui.theme.ResQSyncTextMuted

private enum class AppTab(
    val title: String,
    val symbol: String
) {
    HOME("Home", "⌂"),
    REPORTS("Reports", "▤"),
    NETWORK("Network", "⌁"),
    UPDATES("Updates", "♧"),
    SETTINGS("Settings", "⚙")
}

@Composable
fun AppNavigation(
    statusMessage: String,
    nearbyPeers: List<NearbyPeer>,
    reports: List<EmergencyReport>,
    rescueUpdates: List<RescueUpdate> = emptyList(),
    deviceId: String = "unknown-device",

    onStartNearby: () -> Unit,
    onStopNearby: () -> Unit,

    onConnectDevice: (String) -> Unit,
    onDisconnectDevice: (String) -> Unit,

    onManualSyncRequested: () -> Unit = {},
    onClearDataRequested: () -> Unit = {},

    onRequestNearbyLocation: ((endpointId: String) -> Unit)? = null,
    receivedNearbyLocation: EmergencyLocation? = null,

    onSubmitReport: (
        IncidentType,
        String,
        Int?,
        UrgencyLevel,
        EmergencyLocation,
        String?,
        List<String>
    ) -> Unit
) {
    var selectedTab by remember {
        mutableStateOf(AppTab.HOME)
    }

    var showReportForm by remember {
        mutableStateOf(false)
    }

    Scaffold(
        bottomBar = {
            if (!showReportForm) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    AppTab.entries.forEach { tab ->
                        val isSelected = selectedTab == tab
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                selectedTab = tab
                            },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (tab == AppTab.REPORTS && reports.isNotEmpty()) {
                                            Badge(
                                                containerColor = ResQSyncPrimaryBlue,
                                                contentColor = Color.White
                                            ) {
                                                Text(reports.size.toString())
                                            }
                                        } else if (tab == AppTab.NETWORK && nearbyPeers.any { it.isConnected }) {
                                            Badge(
                                                containerColor = Color(0xFF059669)
                                            )
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = when (tab) {
                                            AppTab.HOME -> Icons.Default.Home
                                            AppTab.REPORTS -> Icons.Default.Assessment
                                            AppTab.NETWORK -> Icons.Default.Hub
                                            AppTab.UPDATES -> Icons.Default.Campaign
                                            AppTab.SETTINGS -> Icons.Default.Settings
                                        },
                                        contentDescription = tab.title
                                    )
                                }
                            },
                            label = {
                                Text(
                                    text = tab.title,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = ResQSyncPrimaryBlue,
                                selectedTextColor = ResQSyncPrimaryBlue,
                                indicatorColor = ResQSyncBlueContainer,
                                unselectedIconColor = ResQSyncTextMuted,
                                unselectedTextColor = ResQSyncTextMuted
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (showReportForm) {
                ReportScreen(
                    onSubmit = {
                            incidentType,
                            description,
                            peopleAffected,
                            urgency,
                            emergencyLocation,
                            voiceBase64,
                            photoPaths ->

                        onSubmitReport(
                            incidentType,
                            description,
                            peopleAffected,
                            urgency,
                            emergencyLocation,
                            voiceBase64,
                            photoPaths
                        )

                        showReportForm = false
                        selectedTab = AppTab.HOME
                    },
                    onCancel = {
                        showReportForm = false
                    },
                    nearbyPeers = nearbyPeers,
                    onRequestNearbyLocation = onRequestNearbyLocation,
                    receivedNearbyLocation = receivedNearbyLocation
                )
            } else {
                when (selectedTab) {
                    // HOME
                    AppTab.HOME -> {
                        HomeScreen(
                            statusMessage = statusMessage,
                            discoveredDeviceNames = nearbyPeers.map { it.deviceName },
                            connectedCount = nearbyPeers.count { it.isConnected },
                            totalReportsCount = reports.size,
                            recentReports = reports.take(3),
                            rescueUpdates = rescueUpdates,
                            onStartNearby = onStartNearby,
                            onStopNearby = onStopNearby,
                            onReportEmergency = {
                                showReportForm = true
                            }
                        )
                    }

                    // REPORTS
                    AppTab.REPORTS -> {
                        ReportsScreen(
                            reports = reports
                        )
                    }

                    // NETWORK
                    AppTab.NETWORK -> {
                        NetworkScreen(
                            statusMessage = statusMessage,
                            nearbyPeers = nearbyPeers,
                            onStartNearby = onStartNearby,
                            onStopNearby = onStopNearby,
                            onConnectDevice = onConnectDevice,
                            onDisconnectDevice = onDisconnectDevice
                        )
                    }

                    // UPDATES
                    AppTab.UPDATES -> {
                        UpdatesScreen(
                            updates = rescueUpdates
                        )
                    }

                    // SETTINGS
                    AppTab.SETTINGS -> {
                        SettingsScreen(
                            deviceId = deviceId,
                            onManualSyncRequested = onManualSyncRequested,
                            onClearDataRequested = onClearDataRequested
                        )
                    }
                }
            }
        }
    }
}
