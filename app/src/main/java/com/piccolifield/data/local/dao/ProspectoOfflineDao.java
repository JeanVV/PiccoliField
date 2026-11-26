package com.piccolifield.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.piccolifield.data.local.entity.ProspectoOfflineEntity;

import java.util.List;

@Dao
public interface ProspectoOfflineDao {

    @Insert
    void insertarProspecto(ProspectoOfflineEntity entity);

    @Update
    void actualizarProspecto(ProspectoOfflineEntity entity);

    @Delete
    void eliminarProspecto(ProspectoOfflineEntity entity);

    @Query("SELECT * FROM prospectos_offline WHERE estadoSincronizacion = 'PENDIENTE'")
    List<ProspectoOfflineEntity> obtenerProspectosPendientes();

    @Query("SELECT * FROM prospectos_offline WHERE idServidor = :idServidor LIMIT 1")
    ProspectoOfflineEntity obtenerProspectoPorIdServidor(int idServidor);

    @Query("DELETE FROM prospectos_offline WHERE estadoSincronizacion = 'SINCRONIZADO'")
    void limpiarSincronizados();
}