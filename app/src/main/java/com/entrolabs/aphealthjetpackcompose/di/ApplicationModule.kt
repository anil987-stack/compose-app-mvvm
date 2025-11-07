package com.entrolabs.aphealthjetpackcompose.di

import android.content.Context
import com.entrolabs.aphealthjetpackcompose.dataStore.PreferenceStore
import com.entrolabs.aphealthjetpackcompose.network.RestApi
import com.entrolabs.aphealthjetpackcompose.BuildConfig
import com.entrolabs.aphealthjetpackcompose.anm.ncdCd.NcdCdApiServices
import com.entrolabs.aphealthjetpackcompose.login.LoginApiServices
import com.entrolabs.aphealthjetpackcompose.network.ApiConstants
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.cert.CertificateException
import java.util.Collections
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

@Module
@InstallIn(SingletonComponent::class)
class ApplicationModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
       /* val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
            @Throws(CertificateException::class)
            override fun checkClientTrusted(chain: Array<java.security.cert.X509Certificate>, authType: String) {
            }

            @Throws(CertificateException::class)
            override fun checkServerTrusted(chain: Array<java.security.cert.X509Certificate>, authType: String) {
            }

            override fun getAcceptedIssuers(): Array<java.security.cert.X509Certificate> {
                return arrayOf()
            }
        })

        val sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, trustAllCerts, java.security.SecureRandom())
        val sslSocketFactory = sslContext.socketFactory*/


        return if (BuildConfig.DEBUG) {

          val builder =   OkHttpClient.Builder()
                .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
                .callTimeout(1, TimeUnit.MINUTES)
                .connectTimeout(1, TimeUnit.MINUTES)
                .readTimeout(1, TimeUnit.MINUTES)
                .writeTimeout(1, TimeUnit.MINUTES)
                .protocols( Collections.singletonList(Protocol.HTTP_1_1) )
                /*.sslSocketFactory(sslSocketFactory, trustAllCerts[0] as X509TrustManager)
                .hostnameVerifier { hostname, session -> true }*/


                builder.addInterceptor { chain ->
                    val requestBuilder = chain.request().newBuilder()
                    requestBuilder.addHeader("Ver", ApiConstants.ver)
                    requestBuilder.addHeader("AndroidId", ApiConstants.androidId)
                    requestBuilder.addHeader("Auth-Key", ApiConstants.authKey)
                    requestBuilder.addHeader("Username", ApiConstants.username)
                    chain.proceed(requestBuilder.build())
                }

            builder.build()
        } else {
            val builder =   OkHttpClient.Builder()
                .protocols( Collections.singletonList(Protocol.HTTP_1_1) )
                /*.sslSocketFactory(sslSocketFactory, trustAllCerts[0] as X509TrustManager)
                .hostnameVerifier { hostname, session -> true }*/


            builder.addInterceptor { chain ->
                val requestBuilder = chain.request().newBuilder()
                requestBuilder.addHeader("Ver", ApiConstants.ver)
                requestBuilder.addHeader("AndroidId", ApiConstants.androidId)
                requestBuilder.addHeader("Auth-Key", ApiConstants.authKey)
                requestBuilder.addHeader("Username", ApiConstants.username)
                chain.proceed(requestBuilder.build())
            }

            builder.build()
        }
    }


    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(ApiConstants.BASE_URL)
            .client(okHttpClient)
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): RestApi {
        return retrofit.create(RestApi::class.java)
    }

    @Provides
    @Singleton
    fun dataStoreManager(@ApplicationContext appContext: Context): PreferenceStore =
        PreferenceStore(appContext)

    @Provides
    @Singleton
    fun provideLoginService(retrofit: Retrofit): LoginApiServices {
        return retrofit.create(LoginApiServices::class.java)
    }

    @Provides
    @Singleton
    fun provideNcdCdService(retrofit: Retrofit): NcdCdApiServices {
        return retrofit.create(NcdCdApiServices::class.java)
    }
}