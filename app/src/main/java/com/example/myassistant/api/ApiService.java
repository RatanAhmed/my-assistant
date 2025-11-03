package com.example.myassistant.api;

import com.example.myassistant.model.LoginRequest;
import com.example.myassistant.model.LoginResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("login")
    Call<LoginResponse> login(@Body LoginRequest request);
}