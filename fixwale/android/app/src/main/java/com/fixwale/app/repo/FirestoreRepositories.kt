package com.fixwale.app.repo

import com.fixwale.app.model.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

class UserRepository(private val db: FirebaseFirestore) {
    suspend fun getCurrentUser(uid: String): User? =
        db.collection("users").document(uid).get().await().toObject(User::class.java)
    suspend fun upsertUser(user: User) {
        db.collection("users").document(user.id).set(user).await()
    }
}

class ProviderRepository(private val db: FirebaseFirestore) {
    suspend fun getProvider(providerId: String): Provider? =
        db.collection("providers").document(providerId).get().await().toObject(Provider::class.java)
}

class RequestsRepository(private val db: FirebaseFirestore) {
    suspend fun createRequest(request: ServiceRequest): String {
        val ref = db.collection("requests").add(request).await()
        return ref.id
    }
    fun bidsQuery(requestId: String): Query =
        db.collection("bids").whereEqualTo("requestId", requestId).orderBy("amount")
}

