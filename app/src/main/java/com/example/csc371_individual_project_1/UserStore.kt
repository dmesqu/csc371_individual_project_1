package com.example.csc371_individual_project_1

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("user_prefs")

object UserKeys {
    val FIRST = stringPreferencesKey("first")
    val LAST = stringPreferencesKey("last")
    val DOB = stringPreferencesKey("dob")
    val EMAIL = stringPreferencesKey("email")
    val PASS = stringPreferencesKey("pass")
}

suspend fun saveUser(
    ctx: Context, first: String, last: String, dob: String, email: String, pass: String
) {
    ctx.dataStore.edit {
        it[UserKeys.FIRST] = first
        it[UserKeys.LAST] = last
        it[UserKeys.DOB] = dob
        it[UserKeys.EMAIL] = email
        it[UserKeys.PASS] = pass
    }
}

suspend fun loadUser(ctx: Context): Map<String,String> {
    val prefs = ctx.dataStore.data.first()
    return mapOf(
        "first" to (prefs[UserKeys.FIRST] ?: ""),
        "last"  to (prefs[UserKeys.LAST] ?: ""),
        "dob"   to (prefs[UserKeys.DOB] ?: ""),
        "email" to (prefs[UserKeys.EMAIL] ?: ""),
        "pass"  to (prefs[UserKeys.PASS] ?: "")
    )
}