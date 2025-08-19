package com.fixwale.app.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.GeoPoint

data class User(
    @DocumentId val id: String = "",
    val name: String = "",
    val role: String = "user", // user | provider
    val email: String? = null,
    val phone: String? = null,
    val pinCode: String? = null,
    val address: String? = null,
    val photoUrl: String? = null,
    val fcmToken: String? = null
)

data class Provider(
    @DocumentId val id: String = "",
    val userId: String = "",
    val trade: String = "",
    val serviceCategoryIds: List<String> = emptyList(),
    val servicePinCodes: List<String> = emptyList(),
    val verificationStatus: String = "pending",
    val portfolioUrls: List<String> = emptyList(),
    val badges: List<String> = emptyList(),
    val stats: ProviderStats? = null
)

data class ProviderStats(
    val completedJobs: Int = 0,
    val ratingSum: Int = 0,
    val ratingCount: Int = 0
)

data class ServiceRequest(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val categoryId: String = "",
    val urgent: Boolean = false,
    val location: GeoPoint? = null,
    val pinCode: String? = null,
    val photoUrls: List<String> = emptyList(),
    val createdAt: Timestamp = Timestamp.now()
)

data class Bid(
    @DocumentId val id: String = "",
    val requestId: String = "",
    val providerId: String = "",
    val amount: Double = 0.0,
    val message: String = "",
    val createdAt: Timestamp = Timestamp.now()
)

data class Booking(
    @DocumentId val id: String = "",
    val requestId: String = "",
    val userId: String = "",
    val providerId: String = "",
    val status: String = "pending" // pending | confirmed | completed | cancelled
)

data class Review(
    @DocumentId val id: String = "",
    val bookingId: String = "",
    val userId: String = "",
    val providerId: String = "",
    val rating: Int = 0,
    val comment: String = "",
    val createdAt: Timestamp = Timestamp.now()
)

data class ChatMessage(
    @DocumentId val id: String = "",
    val threadId: String = "",
    val senderId: String = "",
    val text: String = "",
    val participantIds: List<String> = emptyList(),
    val createdAt: Timestamp = Timestamp.now()
)

