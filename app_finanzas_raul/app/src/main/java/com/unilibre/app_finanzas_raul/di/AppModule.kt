package com.unilibre.app_finanzas_raul.di

import android.content.Context
import androidx.room.Room
import com.unilibre.app_finanzas_raul.data.local.dao.TransaccionDao
import com.unilibre.app_finanzas_raul.data.local.database.AppDatabase
import com.unilibre.app_finanzas_raul.data.repository.TransaccionRepositoryImpl
import com.unilibre.app_finanzas_raul.domain.repository.TransaccionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo de Hilt para la inyección de dependencias.
 * Hilt es un framework de inyección de dependencias para Android que reduce el código repetitivo.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideTransaccionDao(db: AppDatabase): TransaccionDao {
        return db.transaccionDao
    }

    @Provides
    @Singleton
    fun provideTransaccionRepository(dao: TransaccionDao): TransaccionRepository {
        return TransaccionRepositoryImpl(dao)
    }
}
