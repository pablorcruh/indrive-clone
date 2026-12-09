package ec.com.pablorcruh.indriveapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.core.Config
import ec.com.pablorcruh.indriveapp.data.datasource.local.datastore.LocalDatastore
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.AuthService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.GoogleMapsService
import ec.com.pablorcruh.indriveapp.data.datasource.remote.service.UserService
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DefaultRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GoogleMapsRetrofit

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun providesOkHttpClient(dataStore: LocalDatastore) : OkHttpClient{
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        return OkHttpClient
            .Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .callTimeout(0, TimeUnit.SECONDS)
            .addInterceptor {
                val token = runBlocking {
                    dataStore.getData().first().token
                }
                val newRequest = it.request().newBuilder().addHeader("Authorization", token ?: "").build()
                it.proceed(newRequest)
            }
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    @DefaultRetrofit
    fun providesRetrofit(okHttpClient: OkHttpClient): Retrofit =
        Retrofit
            .Builder()
            .baseUrl(Config.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()


    @Provides
    @Singleton
    @GoogleMapsRetrofit
    fun providesGoogleMapsRetrofit(): Retrofit{
        return Retrofit
            .Builder()
            .baseUrl(Config.BASE_GOOGLE_MAPS_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providesAuthService(@DefaultRetrofit retrofit: Retrofit): AuthService{
        return retrofit.create(AuthService::class.java)
    }

    @Provides
    @Singleton
    fun providesGoogleMapsService(@GoogleMapsRetrofit retrofit: Retrofit): GoogleMapsService{
        return retrofit.create(GoogleMapsService::class.java)
    }

    @Provides
    @Singleton
    fun providesUserService(@DefaultRetrofit retrofit: Retrofit): UserService{
        return retrofit.create(UserService::class.java)
    }
}