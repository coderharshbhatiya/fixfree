package com.fixwale.app.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapScreen() {
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    SideEffect { if (!permissionState.status.isGranted) permissionState.launchPermissionRequest() }
    GoogleMapView()
}

@SuppressLint("MissingPermission")
@Composable
private fun GoogleMapView() {
    AndroidView(factory = { ctx ->
        MapView(ctx).apply {
            onCreate(null)
            getMapAsync(OnMapReadyCallback { map ->
                val delhi = LatLng(28.6139, 77.2090)
                map.moveCamera(CameraUpdateFactory.newLatLngZoom(delhi, 12f))
                map.addMarker(MarkerOptions().position(delhi).title("Delhi"))
                try { map.isMyLocationEnabled = true } catch (_: SecurityException) { }
            })
            onResume()
        }
    })
}

