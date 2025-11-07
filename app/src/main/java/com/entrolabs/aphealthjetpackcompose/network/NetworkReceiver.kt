package com.entrolabs.aphealthjetpackcompose.network

import android.content.Context
import android.net.*
import timber.log.Timber


class NetworkReceiver : ConnectivityManager.NetworkCallback() {
    val TAG = NetworkReceiver::class.java.simpleName
    var context: Context? = null
    val networkRequest = NetworkRequest.Builder().addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR).addTransportType(NetworkCapabilities.TRANSPORT_WIFI).build();

    fun enable(context: Context) {
        this.context = context
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        connectivityManager.registerNetworkCallback(networkRequest, this)
    }

    fun disable(context: Context) {
        this.context = context
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        connectivityManager.unregisterNetworkCallback(this)
    }

    override fun onBlockedStatusChanged(network: Network, blocked: Boolean) {
        super.onBlockedStatusChanged(network, blocked)
    }

    override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities)
    }

    override fun onLost(network: Network) {
        super.onLost(network)
      /*  val intent = Intent(context, NoNetworkActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context?.startActivity(intent)*/

    }

    override fun onLinkPropertiesChanged(network: Network, linkProperties: LinkProperties) {
        super.onLinkPropertiesChanged(network, linkProperties)
    }

    override fun onUnavailable() {
        super.onUnavailable()
    }

    override fun onLosing(network: Network, maxMsToLive: Int) {
        super.onLosing(network, maxMsToLive)
        Timber.tag(TAG).e("Connnection onLosing ${network.socketFactory}")

    }

    override fun onAvailable(network: Network) {
        super.onAvailable(network)
        Timber.tag(TAG).e("Connnection onAvailable ${network.socketFactory}")
//        context?.sendBroadcast(Intent("com.eMedPractice.eMedicalPractice.ACTION_Available"))
    }

    /* override fun onReceive(context: Context, intent: Intent) {
         val action = intent.action
         if (action == ConnectivityManager.CONNECTIVITY_ACTION) {
             if (checkNetwork(context)){
                 CLog.e("Harsha","Connnection Done")
               //  context.startActivity(Intent(context, NoNetworkActivity::class.java))
             }
             else{
                 CLog.e("Harsha","Connnection Failed")
             }

         }
     }*/

    fun checkNetwork(activity: Context): Boolean {
        var isConnected = false
        val cm = activity.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val n = cm.activeNetwork
        if (n != null) {
            val nc = cm.getNetworkCapabilities(n)
            isConnected = nc!!.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) || nc.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
        }

        return isConnected
    }
}
