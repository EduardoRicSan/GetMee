package com.example.getmeechallenge.presentation

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
Custom Application class annotated with Hilt for dependency injection.
This sets up the Hilt container to provide dependencies throughout the app.
 */
@HiltAndroidApp
class App : Application()