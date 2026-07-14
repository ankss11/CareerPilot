package com.ankita.careerpilot.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.ankita.careerpilot.model.User


class FirebaseAuthManager {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun signUp(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        firestore.collection("users")
            .whereEqualTo("phone", phone)
            .get()
            .addOnSuccessListener { documents ->

                if (!documents.isEmpty) {

                    onFailure("Phone number is already registered.")
                    return@addOnSuccessListener

                }

                auth.fetchSignInMethodsForEmail(email)
                    .addOnSuccessListener { result ->

                        if (!result.signInMethods.isNullOrEmpty()) {

                            onFailure("Email is already registered.")
                            return@addOnSuccessListener

                        }

                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnSuccessListener {

                                val firebaseUser = auth.currentUser!!

                                val user = User(
                                    uid = firebaseUser.uid,
                                    fullName = fullName,
                                    email = email,
                                    phone = phone
                                )

                                firestore.collection("users")
                                    .document(firebaseUser.uid)
                                    .set(user)
                                    .addOnSuccessListener {

                                        firebaseUser.sendEmailVerification()

                                        auth.signOut()

                                        onSuccess()

                                    }
                                    .addOnFailureListener {

                                        onFailure("Failed to save user data.")

                                    }

                            }
                            .addOnFailureListener {

                                onFailure(it.message ?: "Signup failed.")

                            }

                    }

            }
            .addOnFailureListener {

                onFailure("Something went wrong.")

            }

    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)

            .addOnSuccessListener {

                val user = auth.currentUser

                if (user == null) {

                    onFailure("Account not found.")
                    return@addOnSuccessListener

                }

                user.reload().addOnSuccessListener {

                    if (user.isEmailVerified) {

                        onSuccess()

                    } else {

                        auth.signOut()

                        onFailure("Please verify your email before logging in.")

                    }

                }

            }

            .addOnFailureListener {

                val message = when {

                    it.message?.contains("password", true) == true ->
                        "Incorrect password."

                    it.message?.contains("no user record", true) == true ->
                        "No account found."

                    it.message?.contains("badly formatted", true) == true ->
                        "Invalid email address."

                    else ->
                        "Login failed."

                }

                onFailure(message)

            }

    }

    fun logout() {

        auth.signOut()

    }

    fun resetPassword(

        email: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Something went wrong")

            }

    }
    fun updateProfile(
        college: String,
        graduationYear: String,
        branch: String,
        city: String,
        interestedRole: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        val user = auth.currentUser

        if (user == null) {
            onFailure("User not logged in.")
            return
        }

        val updates = hashMapOf<String, Any>(
            "college" to college,
            "graduationYear" to graduationYear,
            "branch" to branch,
            "city" to city,
            "interestedRole" to interestedRole,
            "profileCompleted" to true
        )

        firestore.collection("users")
            .document(user.uid)
            .update(updates)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Failed to update profile.")
            }

    }
    fun isProfileCompleted(
        onResult: (Boolean) -> Unit,
        onFailure: (String) -> Unit
    ) {

        val user = auth.currentUser

        if (user == null) {
            onFailure("User not logged in.")
            return
        }

        firestore.collection("users")
            .document(user.uid)
            .get()
            .addOnSuccessListener { document ->

                val completed =
                    document.getBoolean("profileCompleted") ?: false

                onResult(completed)

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to fetch profile.")

            }

    }
    fun getCurrentUser(
        onSuccess: (User) -> Unit,
        onFailure: (String) -> Unit
    ) {

        val firebaseUser = auth.currentUser

        if (firebaseUser == null) {
            onFailure("User not found")
            return
        }

        firestore.collection("users")
            .document(firebaseUser.uid)
            .get()
            .addOnSuccessListener { document ->

                val user = document.toObject(User::class.java)

                if (user != null) {
                    onSuccess(user)
                } else {
                    onFailure("User data not found")
                }

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Something went wrong")

            }

    }

}