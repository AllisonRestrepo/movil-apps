package com.unilibre.app_finanzas_raul.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.unilibre.app_finanzas_raul.data.local.dao.TransaccionDao
import com.unilibre.app_finanzas_raul.data.local.entity.TransaccionEntity

/**
 * Base de datos principal de la aplicación usando Room.
 * Define las entidades y la versión de la base de datos.
 */
@Database(entities = [TransaccionEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract val transaccionDao: TransaccionDao

    companion object {
        const val DATABASE_NAME = "finanzas_db"
    }
}
