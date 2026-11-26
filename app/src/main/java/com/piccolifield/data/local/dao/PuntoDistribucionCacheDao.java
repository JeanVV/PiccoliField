package com.piccolifield.data.local.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.piccolifield.data.local.entity.PuntoDistribucionCacheEntity;

import java.util.List;

@Dao
public interface PuntoDistribucionCacheDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertarPuntos(List<PuntoDistribucionCacheEntity> puntos);

    @Query("SELECT * FROM puntos_distribucion_cache WHERE tipo = :tipo")
    List<PuntoDistribucionCacheEntity> obtenerPuntosPorTipo(String tipo);
    
    @Query("SELECT * FROM puntos_distribucion_cache")
    List<PuntoDistribucionCacheEntity> obtenerTodos();

    @Query("DELETE FROM puntos_distribucion_cache")
    void limpiarCache();
}