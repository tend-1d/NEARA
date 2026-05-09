package com.salvah.neara.services

import android.content.Context
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.salvah.neara.R
import com.salvah.neara.models.NearaUser

class AuthService(private val context: Context? = null) {
    private val auth = FirebaseAuth.getInstance()
    private val repo = RealtimeRepository()

    fun registerEmail(name: String, email: String, password: String, county: String, town: String, role: String, onDone: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password).addOnSuccessListener {
            val uid = it.user?.uid ?: return@addOnSuccessListener onDone(false, "No user ID returned")
            repo.saveUser(NearaUser(uid, name, email, role, county, town, "$town, $county"), onDone)
        }.addOnFailureListener { onDone(false, it.message) }
    }

    fun loginEmail(email: String, password: String, onDone: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun googleSignInIntent() = context?.let {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(it.getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        GoogleSignIn.getClient(it, gso).signInIntent
    }

    fun signInWithGoogleIdToken(idToken: String, onDone: (Boolean, String?) -> Unit) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun resetPassword(email: String, onDone: (Boolean, String?) -> Unit) {
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener { onDone(true, null) }
            .addOnFailureListener { onDone(false, it.message) }
    }

    fun logout() = auth.signOut()
}

