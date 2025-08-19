package com.fixwale.app.ui.screens

import android.Manifest
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapLibreMapOptions
import org.maplibre.android.maps.MapView

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen() {
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    SideEffect { if (!permissionState.status.isGranted) permissionState.launchPermissionRequest() }
    MapLibreMapView()
}

@Composable
private fun MapLibreMapView() {
    AndroidView(factory = { ctx ->
        val styleUrl = "https://api.maptiler.com/maps/streets/style.json?key=rFrQrkFAEYdYqRdZWLXa"
        val options = MapLibreMapOptions.createFromAttributes(ctx).camera(
            CameraPosition.Builder()
                .target(LatLng(28.6139, 77.2090))
                .zoom(11.0)
                .build()
        )
        MapView(ctx, options).apply {
            onCreate(null)
            getMapAsync { map ->
                map.setStyle(styleUrl) { }
            }
            onResume()
        }
    })
}

