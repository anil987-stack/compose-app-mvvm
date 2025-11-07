package com.entrolabs.aphealthjetpackcompose.anm.rbsk

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RbskViewModel : ViewModel() {

    private val _selectedStudent = MutableStateFlow<RbskList?>(null)
    val selectedStudent: StateFlow<RbskList?> = _selectedStudent

    fun setSelectedStudent(item: RbskList) {
        _selectedStudent.value = item
    }

}