package com.example.notes

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//@HiltAndroidApp
//class App : Application()
//
//# Hilt Application Setup
//
//## App class
//Created `App : Application` and annotated it with `@HiltAndroidApp`.
//
//## Mistake 1: Missing manifest registration
//Removed `android:name=".App"`.
//
//Crash:
//[Paste actual Logcat error]
//
//## Mistake 2: Missing annotation
//Removed `@HiltAndroidApp`.
//
//Build/runtime error:
//[Paste actual error]
//
//## Generated Hilt_App class
//Hilt generated `Hilt_App`, which serves as the base class for the application. It initializes the application-level dependency container and handles dependency injection.
//
//## Conclusion
//The manifest registration and `@HiltAndroidApp` annotation are both required for Hilt to work.