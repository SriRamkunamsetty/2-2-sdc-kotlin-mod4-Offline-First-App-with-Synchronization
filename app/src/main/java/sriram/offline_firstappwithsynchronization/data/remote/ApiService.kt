package sriram.offline_firstappwithsynchronization.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class NoteDto(
    val id: Int,
    val title: String,
    val content: String
)

interface ApiService {

    @POST("notes")
    suspend fun sendNote(@Body note: NoteDto): Response<Unit>
}