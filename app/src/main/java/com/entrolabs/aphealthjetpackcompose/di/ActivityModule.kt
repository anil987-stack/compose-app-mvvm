package com.entrolabs.aphealthjetpackcompose.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent

/*@Module
@InstallIn(ActivityComponent::class)
class ActivityStatic{

    @Provides
    @Named("ActivityAlert")
    fun providesDialog(activity: Activity): AlertDialog {
        val alert = AlertDialog.Builder(activity).apply {
            setTitle("Network Disconnected")
            setMessage("Please check the network and Retry. ")
            setPositiveButton("Retry") { dialog, i ->

            }
        }
        return alert.create()
    }

     fun iTelePresenter(teleMainPresenter: TeleMainPresenter): ITeleMainPresenter {
         return teleMainPresenter
     }
}*/

@Module
@InstallIn(ActivityComponent::class)
abstract class ActivityModule {

    /*@Binds
    abstract fun iTelePresenter(teleMainPresenter: TeleMainPresenter): ITeleMainPresenter*/
}
