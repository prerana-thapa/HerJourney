package com.example.herjourney.api;

import com.example.herjourney.model.RegisterRequest;
import com.example.herjourney.model.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("register")
    Call<RegisterResponse> createUser(
            @Body RegisterRequest request
    );
}
