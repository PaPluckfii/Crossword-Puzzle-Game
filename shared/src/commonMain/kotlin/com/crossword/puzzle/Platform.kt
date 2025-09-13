package com.crossword.puzzle

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform