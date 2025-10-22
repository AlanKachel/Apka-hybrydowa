package com.example.hybrydowe

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform