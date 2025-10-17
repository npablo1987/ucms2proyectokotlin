package org.example.s2proyecto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform