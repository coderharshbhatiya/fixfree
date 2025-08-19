package com.fixwale.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fixwale.app.model.ServiceRequest
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch

class AppViewModel : ViewModel() {
    private val db = Firebase.firestore

    fun submitRequest(request: ServiceRequest, onDone: (String?) -> Unit) {
        viewModelScope.launch {
            try {
                val ref = db.collection("requests").add(request).await()
                onDone(ref.id)
            } catch (e: Exception) {
                onDone(null)
            }
        }
    }
}

