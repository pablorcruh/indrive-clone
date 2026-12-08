package ec.com.pablorcruh.indriveapp.di

import android.content.Context
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.net.PlacesClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.indriveapp.data.datasource.local.location.LocationDataSource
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
}