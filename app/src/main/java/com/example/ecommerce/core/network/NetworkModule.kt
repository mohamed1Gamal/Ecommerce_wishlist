package com.example.ecommerce.core.network

import com.example.ecommerce.feature.commerce.data.api.CommerceService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.create

class NetworkModule {

    fun provideClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        return client
    }


//    fun provideRetrofit(provideClient: OkHttpClient): Retrofit {
//        val retrofit = Retrofit.Builder()
//            .baseUrl("")
//            .addConverterFactory()
//            .client()
//            .build()
//    }

    fun provideCommerceService(retrofit: Retrofit) : CommerceService {
        val commerceService = retrofit.create<CommerceService>()
        return  commerceService
    }
}