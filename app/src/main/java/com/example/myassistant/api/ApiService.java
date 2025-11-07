package com.example.myassistant.api;

import com.example.myassistant.model.LoginRequest;
import com.example.myassistant.model.LoginResponse;
import com.example.myassistant.model.Task;
import com.example.myassistant.model.TaskResponse;
import com.example.myassistant.utils.Constants;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {
    @POST("login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET(Constants.TASKS_ENDPOINT)
    Call<TaskResponse> getTasks();
}