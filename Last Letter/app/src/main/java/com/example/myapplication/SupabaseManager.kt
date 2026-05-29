package com.example.myapplication

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.GoTrue
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime

object SupabaseManager {
    private const val SUPABASE_URL = "https://qvpmilqhkkoakzdbwdfd.supabase.co"
    private const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InF2cG1pbHFoa2tvYWt6ZGJ3ZGZkIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzg5OTg1NzYsImV4cCI6MjA5NDU3NDU3Nn0.ZBjp4mCxNZ3QCNiFEqiasna50XOz8_gAjwIMLnmoXQk"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest)
        install(GoTrue)
        install(Realtime)
    }
}
