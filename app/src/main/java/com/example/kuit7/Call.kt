package com.example.kuit7

data class Call(
    val image:Int,//코틀린에서 drawable이 Int타입으로 저장되기 때문에
    val name:String,
    val phone:String
)