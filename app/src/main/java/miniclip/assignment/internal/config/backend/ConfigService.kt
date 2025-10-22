package miniclip.assignment.internal.config.backend

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import miniclip.assignment.BackendCommunication
import okhttp3.Request
import java.io.IOException

internal class ConfigService(val backendCommunication: BackendCommunication) {

    val json = Json {
        coerceInputValues = true
        encodeDefaults = true
        explicitNulls = false
        ignoreUnknownKeys = true
    }

    suspend fun getStandings(): Standings {
        val apiKeys = ApiKey()
        val request = Request.Builder()
            .url("https://livescore-api.com/api-client/competitions/standings.json?competition_id=2&key=${apiKeys.key}&secret=${apiKeys.secret}")
            .build()
        return withContext(Dispatchers.Default) {
            backendCommunication.executeForResult(request).use { response ->
                if (!response.isSuccessful) throw IOException("Unexpected code $response") as Throwable

                val body = response.body()
                json.decodeFromString<Standings>(body!!.string())
            }
        }
    }
}
