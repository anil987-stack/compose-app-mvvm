package com.entrolabs.aphealthjetpackcompose.di

import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.entrolabs.aphealthjetpackcompose.R
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.FragmentComponent

/**
 * Created by Chakri on 22,June,2021
 * Copyright © 2021 Norm Android Developer. All rights reserved.
 */

@Module
@InstallIn(FragmentComponent::class)
class FragmentModule {

    @Provides
    fun providesAlertDialog(fragment: Fragment): AlertDialog {
        val alert = AlertDialog.Builder(fragment.requireContext()).apply {
            setTitle(context.getString(R.string.network_disconnected))
            setMessage(context.getString(R.string.please_check_the_network_and_retry))
            setPositiveButton(context.getString(R.string.retry)) { dialog, i ->

            }
        }
        return alert.create()
    }
}