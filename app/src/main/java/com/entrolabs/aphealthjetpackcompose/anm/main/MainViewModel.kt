package com.entrolabs.aphealthjetpackcompose.anm.main

import androidx.lifecycle.ViewModel
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

/**
 * Created by Chakri on 19,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

@HiltViewModel
class MainViewModel @Inject constructor(val dataStore: PreferenceStore): ViewModel()