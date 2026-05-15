package com.example.kuit7

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp     //앱에 hilt 사용할 수 있게 초기화
class MyApp : Application()