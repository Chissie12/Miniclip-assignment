package miniclip.assignment

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

internal class BackendCommunication {

    fun executeForResult(request: Request): Response {
        val client = OkHttpClient()
        return client.newCall(request).execute()
    }
}
