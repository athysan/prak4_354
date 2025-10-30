package com.athaya.prak4_354.util

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

object AppExecutor {
    val databaseExecutor: ExecutorService = Executors.newSingleThreadExecutor()
}
