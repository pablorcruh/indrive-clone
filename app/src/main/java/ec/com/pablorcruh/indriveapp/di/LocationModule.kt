package ec.com.pablorcruh.indriveapp.di

import android.content.Context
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
}