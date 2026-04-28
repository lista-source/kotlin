package com.example.hospitalmanagementsystem.data


import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.hospitalmanagementsystem.models.PatientModel
import com.example.hospitalmanagementsystem.navigation.ROUTE_DASHBOARD
import com.example.hospitalmanagementsystem.navigation.ROUTE_VIEW_PATIENT

import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class PatientViewModel:ViewModel() {
    val cloudinaryUrl = "https://api.cloudinary.com/v1_1/dmpezyizc/image/upload"
    val uploadPreset = "image_folder"

    fun uploadPatient(
        imageUri: Uri?,
        name: String,
        age: String,
        phone: String,
        illness: String,
        date_of_visit: String,
        gender: String,
        context: Context,
        navController: NavController
    ) {

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }
                val ref = FirebaseDatabase.getInstance().getReference("Patients").push()
                val patientData = mapOf(
                    "id" to ref.key,
                    "name" to name,
                    "age" to age,
                    "phone" to phone,
                    "illness" to illness,
                    "imageUrl" to imageUrl,
                    "date_of_visit" to date_of_visit,
                    "gender" to gender

                )
                ref.setValue(patientData).await()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Patient saved Successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEW_PATIENT)
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Patient not saved", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun uploadToCloudinary(context: Context, uri: Uri): String {
        val contentResolver = context.contentResolver
        val inputStream: InputStream? = contentResolver.openInputStream(uri)
        val fileBytes = inputStream?.readBytes() ?: throw Exception("Image read failed")
        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart(
                "file", "image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(), fileBytes)
            )
            .addFormDataPart("upload_preset", uploadPreset).build()
        val request = Request.Builder().url(cloudinaryUrl).post(requestBody).build()
        val response = OkHttpClient().newCall(request).execute()
        if (!response.isSuccessful) throw Exception("Upload failed")
        val responseBody = response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?: "")?.groupValues?.get(1)
        return secureUrl ?: throw Exception("Failed to get image URL")
    }

    private val _patients = mutableStateListOf<PatientModel>()
    val patients: List<PatientModel> = _patients
    fun fetchPatient(context: Context) {


        val ref = FirebaseDatabase.getInstance().getReference("Patients")
        ref.get().addOnSuccessListener { snapshot ->
            _patients.clear()
            for (child in snapshot.children) {
                val patient = child.getValue(PatientModel::class.java)
                patient?.let {
                    it.id = child.key
                    _patients.add(it)
                }
            }

        }.addOnFailureListener {
            Toast.makeText(context, "Failed to load patients", Toast.LENGTH_LONG).show()
        }
    }

    fun deletePatient(context: Context, patientId: String) {
        val ref = FirebaseDatabase.getInstance().getReference("Patients").child(patientId)
        ref.removeValue().addOnSuccessListener {
            _patients.removeAll { it.id == patientId }
            Toast.makeText(context, "Patient deleted successfully", Toast.LENGTH_LONG).show()
            fetchPatient(context)
        }.addOnFailureListener {
            Toast.makeText(context, "Failed to delete patient", Toast.LENGTH_LONG).show()
        }
    }

    fun updatePatient(

        patientId: String,
        imageUrl: Uri?,
        name: String,
        age: String,
        phone: String,
        illness: String,
        date_of_visit: String,
        gender: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUrl?.let { uploadToCloudinary(context, it) }
                val updatedPatientData = mapOf(
                    "id" to patientId,
                    "name" to name,
                    "age" to age,
                    "phone" to phone,
                    "illness" to illness,
                    "imageUrl" to imageUrl,
                    "date_of_visit" to date_of_visit,
                    "gender" to gender
                )
                val ref = FirebaseDatabase.getInstance().getReference("Patients").child(patientId)
                ref.updateChildren(updatedPatientData).await()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Patient updated successfully", Toast.LENGTH_LONG)
                        .show()
                    navController.navigate(ROUTE_VIEW_PATIENT)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Failed to update patient", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}







