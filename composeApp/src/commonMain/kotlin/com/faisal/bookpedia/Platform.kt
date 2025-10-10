package com.faisal.bookpedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform