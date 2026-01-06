package com.mysticbyte.disthrcor

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform