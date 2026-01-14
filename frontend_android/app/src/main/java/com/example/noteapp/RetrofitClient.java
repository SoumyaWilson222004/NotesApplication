package com.example.noteapp;

import android.os.Build;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static Retrofit retrofit;

    // Use your laptop IP here
    private static final String PHONE_URL = "http://192.168.227.170:8080/";;
    // Standard emulator URL
    private static final String BASE_URL = "http://10.0.2.2:8080/";

    public static NoteApi getNoteApi() {
        if (retrofit == null) {
            // Check if we are running on an emulator
            String baseUrl = isEmulator() ? BASE_URL : PHONE_URL;

            retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(NoteApi.class);
    }

    // Helper method to detect the emulator
    private static boolean isEmulator() {
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.HARDWARE.contains("goldfish")
                || Build.HARDWARE.contains("ranchu")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion");
    }
}