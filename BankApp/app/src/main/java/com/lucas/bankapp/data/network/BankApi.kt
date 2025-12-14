package com.lucas.bankapp.data.network

import com.lucas.bankapp.data.model.Account
import com.lucas.bankapp.data.model.LoginRequest
import com.lucas.bankapp.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface BankApi {

    @GET("account/{id}")
    suspend fun getAccount(
        @Path("id") id: Int
    ): Response<Account>


    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}
