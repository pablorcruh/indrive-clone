package ec.com.pablorcruh.indriveapp.di

import android.content.Context
import android.location.Geocoder
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.net.PlacesClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.data.datasource.local.location.LocationDataSource
import java.util.Locale
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocationModule {

    @Provides
    @Singleton
    fun providesLocationDatasource(@ApplicationContext context: Context): LocationDataSource{
        return LocationDataSource(context)
    }

    @Provides
    @Singleton
    fun providesPlaceClient(@ApplicationContext context: Context): PlacesClient = Places.createClient(context)

    @Provides
    @Singleton
    fun providesGeoCoder(@ApplicationContext context: Context): Geocoder = Geocoder(context, Locale.getDefault())
}