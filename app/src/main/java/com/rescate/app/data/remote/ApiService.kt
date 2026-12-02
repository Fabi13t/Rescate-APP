package com.rescate.app.data.remote
// P4 Rutas de la API que llama la app (Retrofit). Base: /api/v1/
import com.rescate.app.data.model.Complaint
import com.rescate.app.data.model.Donation
import com.rescate.app.data.model.Impact
import com.rescate.app.data.model.Pack
import com.rescate.app.data.model.Payment
import com.rescate.app.data.model.Rating
import com.rescate.app.data.model.Reservation
import com.rescate.app.data.model.User
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

// Datos que se envían o reciben de la API
data class LoginRequest(val email: String, val password: String)
data class RegisterRequest(  // Datos que se envían o reciben de la API
    val names: String, val lastNames: String, val email: String, val phone: String,
    val district: String, val password: String, val role: String,
    val document: String? = null, val storeName: String? = null, val yapeNumber: String? = null
)
data class AuthResponse(val token: String, val user: User)  // Datos que se envían o reciben de la API
data class ReserveRequest(val packId: Long, val quantity: Int)  // Datos que se envían o reciben de la API
data class YapeReportRequest(val reference: String)  // Datos que se envían o reciben de la API
data class DonationRequest(  // Datos que se envían o reciben de la API
    val title: String, val foodType: String, val kg: Double,
    val expiresInDays: Int, val district: String, val notes: String
)
data class MessageResponse(val message: String)  // Datos que se envían o reciben de la API
data class ComplaintRequest(  // Datos que se envían o reciben de la API
    val reservationId: Long?, val storeId: Long?, val type: String, val goodType: String,
    val amount: Double?, val detail: String, val request: String
)
data class RatingRequest(val reservationId: Long, val stars: Int, val comment: String?)  // Datos que se envían o reciben de la API



// Interfaz Retrofit: cada función es una ruta
interface ApiService {

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): AuthResponse  // POST /api/v1/auth/login

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): AuthResponse  // POST /api/v1/auth/register

    @POST("auth/recover")
    suspend fun recoverPassword(@Body body: Map<String, String>): MessageResponse  // POST /api/v1/auth/recover

    @GET("packs")
    suspend fun packs(  // GET /api/v1/packs
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("km") km: Float,
        @Query("category") category: String?,
        @Query("q") query: String?
    ): List<Pack>

    @GET("packs/{id}")
    suspend fun pack(@Path("id") id: Long): Pack  // GET /api/v1/packs/{id}

     
    @POST("reservations")
    suspend fun reserve(@Body body: ReserveRequest): Reservation  // POST /api/v1/reservations

     
    @POST("reservations/{id}/yape")
    suspend fun reportYape(@Path("id") id: Long, @Body body: YapeReportRequest): Reservation  // POST /api/v1/reservations/{id}/yape

    @PATCH("reservations/{id}/cancel")
    suspend fun cancel(@Path("id") id: Long): Reservation  // PATCH /api/v1/reservations/{id}/cancel

    @GET("reservations/me")
    suspend fun myReservations(): List<Reservation>  // GET /api/v1/reservations/me

    @GET("reservations/{id}")
    suspend fun reservation(@Path("id") id: Long): Reservation  // GET /api/v1/reservations/{id}

    @GET("impact/me")
    suspend fun impact(@Query("period") period: String): Impact  // GET /api/v1/impact/me

    @POST("donations")
    suspend fun donate(@Body body: DonationRequest): Donation  // POST /api/v1/donations

    @GET("donations/me")
    suspend fun myDonations(): List<Donation>  // GET /api/v1/donations/me

    @PATCH("donations/{id}/withdraw")
    suspend fun withdrawDonation(@Path("id") id: Long): MessageResponse  // PATCH /api/v1/donations/{id}/withdraw

     
    @Multipart
    @POST("merchant/packs")
    suspend fun publishPack(  // POST /api/v1/merchant/packs
        @Part("data") data: RequestBody,
        @Part photo: MultipartBody.Part?
    ): Pack

    @GET("merchant/packs")
    suspend fun merchantPacks(): List<Pack>  // GET /api/v1/merchant/packs

    @GET("merchant/orders")
    suspend fun merchantOrders(): List<Reservation>  // GET /api/v1/merchant/orders

    @PUT("merchant/yape")
    suspend fun updateYape(@Body body: Map<String, String>): MessageResponse  // PUT /api/v1/merchant/yape

    @GET("merchant/payments")
    suspend fun merchantPayments(): List<Payment>  // GET /api/v1/merchant/payments

    @PATCH("merchant/payments/{id}/approve")
    suspend fun approvePayment(@Path("id") id: Long): Payment  // PATCH /api/v1/merchant/payments/{id}/approve

    @PATCH("merchant/payments/{id}/reject")
    suspend fun rejectPayment(@Path("id") id: Long): Payment  // PATCH /api/v1/merchant/payments/{id}/reject

    @PATCH("merchant/reservations/{code}/pickup")
    suspend fun markPickedUp(@Path("code") code: String): Reservation  // PATCH /api/v1/merchant/reservations/{code}/pickup

     
    @POST("complaints")
    suspend fun createComplaint(@Body body: ComplaintRequest): Complaint  // POST /api/v1/complaints

    @GET("complaints/me")
    suspend fun myComplaints(): List<Complaint>  // GET /api/v1/complaints/me

    @GET("merchant/complaints")
    suspend fun merchantComplaints(): List<Complaint>  // GET /api/v1/merchant/complaints

    @PATCH("merchant/complaints/{id}/respond")
    suspend fun respondComplaint(@Path("id") id: Long, @Body body: Map<String, String>): Complaint  // PATCH /api/v1/merchant/complaints/{id}/respond

     
    @POST("ratings")
    suspend fun rate(@Body body: RatingRequest): Rating  // POST /api/v1/ratings

    @GET("stores/{id}/ratings")
    suspend fun storeRatings(@Path("id") storeId: Long): List<Rating>  // GET /api/v1/stores/{id}/ratings

    @GET("merchant/ratings")
    suspend fun merchantRatings(): List<Rating>  // GET /api/v1/merchant/ratings

    @PATCH("merchant/ratings/{id}/reply")
    suspend fun replyRating(@Path("id") id: Long, @Body body: Map<String, String>): Rating  // PATCH /api/v1/merchant/ratings/{id}/reply
}
