package com.tailormaster.pro

import android.app.Application
import com.tailormaster.pro.data.AppDatabase
import com.tailormaster.pro.data.Repository

class TailorApp : Application() {
    lateinit var repository: Repository
        private set

    override fun onCreate() {
        super.onCreate()
        val db = AppDatabase.getInstance(this)
        repository = Repository(db)
    }
}
