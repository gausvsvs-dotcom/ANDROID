package com.example.aplikasidatawisata.data;

import com.example.aplikasidatawisata.data.Wisata;

import java.util.List;

public class ApiResponse {

    private boolean success;
    private String message;
    private List<Wisata> data;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Wisata> getData() {
        return data;
    }

    public void setData(List<Wisata> data) {
        this.data = data;
    }
}