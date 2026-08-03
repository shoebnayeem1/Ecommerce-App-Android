package com.sho.ecommerce.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sho.ecommerce.data.local.dao.CartDao
import com.sho.ecommerce.data.local.entity.CartEntity

/**
 * Main database class for the application.
 */
@Database(entities = [CartEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract val cartDao: CartDao

    companion object {
        const val DATABASE_NAME = "ecommerce_db"
    }
}
