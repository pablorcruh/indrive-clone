package ec.com.pablorcruh.indriveapp.data.datasource.remote.service

import ec.com.pablorcruh.indriveapp.core.Config
import ec.com.pablorcruh.indriveapp.domain.model.ComputeRoutesRequest
import ec.com.pablorcruh.indriveapp.domain.model.ComputeRoutesResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface GoogleMapsService {

    @POST("directions/v2:computeRoutes")
    suspend fun computeRoutes(
        @Header("X-Goog-Api-Key") apiKey: String,
        @Header("X-Goog-FieldMask") fieldMask: String = Config.DEFAULT_FIELD_MASK,
        @Body request: ComputeRoutesRequest
    ): ComputeRoutesResponse

}