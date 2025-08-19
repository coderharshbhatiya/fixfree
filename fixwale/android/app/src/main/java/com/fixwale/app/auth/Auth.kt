package com.fixwale.app.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

object Auth {
    val auth: FirebaseAuth by lazy { Firebase.auth }
}

