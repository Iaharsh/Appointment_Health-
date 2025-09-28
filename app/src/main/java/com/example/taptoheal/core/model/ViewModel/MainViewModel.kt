package com.example.taptoheal.core.model.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.taptoheal.core.model.CategoryModel
import com.example.taptoheal.core.model.DoctorModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainViewModel : ViewModel() {
    private val db = FirebaseDatabase.getInstance()
    private val _Category = MutableLiveData<List<CategoryModel>>(emptyList())
    val Category: LiveData<List<CategoryModel>> = _Category
    private var CategoryLoaded = false
    private val _Doctors = MutableLiveData<List<DoctorModel>>(emptyList())
    val Doctors: LiveData<List<DoctorModel>> = _Doctors
    private var DoctorsLoaded = false

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadCategory(force: Boolean = false) {
        if (CategoryLoaded && !force) return

        CategoryLoaded = true
        _isLoading.value = true

        val ref = db.getReference("Category")

        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val items = mutableListOf<CategoryModel>()
                for (child in snapshot.children) {
                    child.getValue(CategoryModel::class.java)?.let { items.add(it) }
                }
                _Category.value = items
                _isLoading.value = false
            }

            override fun onCancelled(error: DatabaseError) {
                CategoryLoaded = false
                _isLoading.value = false
            }
        })
    }

    fun loadDoctors(force: Boolean = false) {
        if (DoctorsLoaded && !force) return

        DoctorsLoaded = true
        _isLoading.value = true

        val ref = db.getReference("Doctors")

        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val items = mutableListOf<DoctorModel>()
                for (child in snapshot.children) {
                    child.getValue(DoctorModel::class.java)?.let { items.add(it) }
                }
                _Doctors.value = items
                _isLoading.value = false
            }

            override fun onCancelled(error: DatabaseError) {
                DoctorsLoaded = false
                _isLoading.value = false
            }
        })
    }
}