package com.piccolifield.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "prospectos_offline")
public class ProspectoOfflineEntity {

    @PrimaryKey(autoGenerate = true)
    public int idLocal;

    public int idServidor;
    public String nombre;
    public String direccion;
    public String zona;
    public String tipo;
    public double latitud;
    public double longitud;
    public String estado; // NUEVO, EN_NEGOCIACION, DESCARTADO, CONVERTIDO
    public String fotoBase64;
    public String operacionSincronizacion; // "INSERT", "UPDATE", "STATE_CHANGE"
    public String estadoSincronizacion; // "PENDIENTE", "SINCRONIZADO"

    public ProspectoOfflineEntity() {}

    public ProspectoOfflineEntity(int idServidor, String nombre, String direccion, String zona, String tipo, double latitud, double longitud, String estado, String fotoBase64, String operacionSincronizacion, String estadoSincronizacion) {
        this.idServidor = idServidor;
        this.nombre = nombre;
        this.direccion = direccion;
        this.zona = zona;
        this.tipo = tipo;
        this.latitud = latitud;
        this.longitud = longitud;
        this.estado = estado;
        this.fotoBase64 = fotoBase64;
        this.operacionSincronizacion = operacionSincronizacion;
        this.estadoSincronizacion = estadoSincronizacion;
    }
}