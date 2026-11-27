package ec.com.pablorcruh.indriveapp.data.datasource.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import ec.com.pablorcruh.indriveapp.core.Config.AUTH_KEY
import ec.com.pablorcruh.indriveapp.domain.model.AuthResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LocalDatastore(
    private val dataStore: DataStore<Preferences>
) {

    suspend fun save(authResponse: AuthResponse){
        val datastoreKey = stringPreferencesKey(AUTH_KEY)
        dataStore.edit { pref ->
            pref[datastoreKey] = authResponse.toJson()
        }
    }

    suspend fun delete(){
        val datastoreKey = stringPreferencesKey(AUTH_KEY)
        dataStore.edit { pref ->
            pref.remove(datastoreKey)
        }
    }

    fun getData(): Flow<AuthResponse>{
        val datastoreKey = stringPreferencesKey(AUTH_KEY)
        return dataStore.data.map{ pref ->
            if(pref[datastoreKey] != null){
                AuthResponse.fromJson(pref[datastoreKey]!!)
            }else{
                AuthResponse()
            }
        }
    }
}