package com.piccolifield.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "puntos_distribucion_cache")
public class PuntoDistribucionCacheEntity {

    @PrimaryKey
    public int idPuntosVenta;

    public String codigo;
    public String puntosVenta;
    public String direccion;
    public String estado;
    public double latitud;
    public double longitud;
    public int idDistrito;
    public int idUsuario;
    public String tipo;
    public String categoria;
    public String fotoUrl;

    public PuntoDistribucionCacheEntity() {}

    public PuntoDistribucionCacheEntity(int idPuntosVenta, String codigo, String puntosVenta, String direccion, String estado, double latitud, double longitud, int idDistrito, int idUsuario, String tipo, String categoria, String fotoUrl) {
        this.idPuntosVenta = idPuntosVenta;
        this.codigo = codigo;
        this.puntosVenta = puntosVenta;
        this.direccion = direccion;
        this.estado = estado;
        this.latitud = latitud;
        this.longitud = longitud;
        this.idDistrito = idDistrito;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.categoria = categoria;
        this.fotoUrl = fotoUrl;
    }
}