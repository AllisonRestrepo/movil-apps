package com.unilibre.app_finanzas_raul.data.local.dao

import androidx.room.*
import com.unilibre.app_finanzas_raul.data.local.entity.TransaccionEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) para la tabla de transacciones.
 * El DAO define los métodos para interactuar con la base de datos de Room.
 */
@Dao
interface TransaccionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(transaccion: TransaccionEntity)

    @Delete
    suspend fun eliminar(transaccion: TransaccionEntity)

    @Query("SELECT * FROM transacciones ORDER BY fecha DESC")
    fun obtenerTodas(): Flow<List<TransaccionEntity>>

    @Query("SELECT * FROM transacciones WHERE tipo = 'Ingreso' ORDER BY fecha DESC")
    fun obtenerIngresos(): Flow<List<TransaccionEntity>>

    @Query("SELECT * FROM transacciones WHERE tipo = 'Gasto' ORDER BY fecha DESC")
    fun obtenerGastos(): Flow<List<TransaccionEntity>>

    @Query("SELECT SUM(monto) FROM transacciones WHERE tipo = 'Ingreso'")
    fun obtenerTotalIngresos(): Flow<Double?>

    @Query("SELECT SUM(monto) FROM transacciones WHERE tipo = 'Gasto'")
    fun obtenerTotalGastos(): Flow<Double?>
}
