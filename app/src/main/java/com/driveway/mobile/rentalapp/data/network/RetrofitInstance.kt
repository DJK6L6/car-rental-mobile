package com.driveway.mobile.rentalapp.data.network

import android.content.Context
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.data.network.api.AuthApi
import com.driveway.mobile.rentalapp.data.network.api.BrandApi
import com.driveway.mobile.rentalapp.data.network.api.CreditCardApi
import com.driveway.mobile.rentalapp.data.network.api.CustomerApi
import com.driveway.mobile.rentalapp.data.network.api.PickupLocationApi
import com.driveway.mobile.rentalapp.data.network.api.TransactionsApi
import com.driveway.mobile.rentalapp.data.network.api.VehicleApi
import com.driveway.mobile.rentalapp.data.network.interceptor.AuthInterceptor
import com.driveway.mobile.rentalapp.data.network.interceptor.LanguageInterceptor
import com.driveway.mobile.rentalapp.data.preferences.UserPreferences
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.KeyStore
import java.security.SecureRandom
import java.security.cert.CertificateFactory
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager

object RetrofitInstance {
    private const val BASE_URL = "https://10.0.2.2:8443/"

    private fun getTrustedSslContext(context: Context): SSLContext {
        val certificateFactory = CertificateFactory.getInstance("X.509")
        val inputStream = context.resources.openRawResource(R.raw.server_cert)
        val certificate = certificateFactory.generateCertificate(inputStream)
        inputStream.close()

        val keyStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null, null)
            setCertificateEntry("server", certificate)
        }

        val trustManagerFactory =
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply {
                init(keyStore)
            }

        val sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, trustManagerFactory.trustManagers, SecureRandom())
        return sslContext
    }

    private lateinit var sslContext: SSLContext

    private val x509TrustManager: X509TrustManager by lazy {
        val trustManagers =
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply {
                init(null as KeyStore?)
            }.trustManagers
        trustManagers[0] as X509TrustManager
    }

    private fun createOkHttpClient(userPreferences: UserPreferences): OkHttpClient {
        return OkHttpClient.Builder()
            .sslSocketFactory(sslContext.socketFactory, x509TrustManager)
            .hostnameVerifier { _, _ -> true }
            .addInterceptor(LanguageInterceptor(userPreferences))
            .addInterceptor(AuthInterceptor(userPreferences, refreshApi))
            .build()
    }

    private val refreshOkHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .sslSocketFactory(sslContext.socketFactory, x509TrustManager)
            .hostnameVerifier { _, _ -> true }
            .build()
    }

    private val refreshRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(refreshOkHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val refreshApi: AuthApi by lazy {
        refreshRetrofit.create(AuthApi::class.java)
    }

    private lateinit var _okHttpClient: OkHttpClient
    private val okHttpClient: OkHttpClient
        get() = _okHttpClient

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val authApi: AuthApi by lazy { retrofit.create(AuthApi::class.java) }
    val brandApi: BrandApi by lazy { retrofit.create(BrandApi::class.java) }
    val customerApi: CustomerApi by lazy { retrofit.create(CustomerApi::class.java) }
    val creditCardApi: CreditCardApi by lazy { retrofit.create(CreditCardApi::class.java) }

    val pickupLocationApi: PickupLocationApi by lazy { retrofit.create(PickupLocationApi::class.java) }
    val vehicleApi: VehicleApi by lazy { retrofit.create(VehicleApi::class.java) }
    val transactionsApi: TransactionsApi by lazy { retrofit.create(TransactionsApi::class.java) }

    fun init(context: Context, userPreferences: UserPreferences) {
        this.sslContext = getTrustedSslContext(context)
        this._okHttpClient = createOkHttpClient(userPreferences)
    }
}
