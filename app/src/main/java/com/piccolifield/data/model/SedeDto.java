package com.piccolifield.data.model;

import com.google.gson.annotations.SerializedName;

public class SedeDto {

    @SerializedName(value = "idSede", alternate = {"id_sede", "id"})
    private int idSede;

    @SerializedName(value = "sede", alternate = {"nombre_sede", "nombreSede", "nombre"})
    private String sede;

    @SerializedName(value = "latitud", alternate = {"lat"})
    private double latitud;

    @SerializedName(value = "longitud", alternate = {"lng", "lon", "long"})
    private double longitud;

    @SerializedName(value = "radioGeocerca", alternate = {"radio_geocerca", "radio"})
    private float radioGeocerca;

    public SedeDto() {
    }

    public SedeDto(int idSede, String sede, double latitud, double longitud, float radioGeocerca) {
        this.idSede = idSede;
        this.sede = sede;
        this.latitud = latitud;
        this.longitud = longitud;
        this.radioGeocerca = radioGeocerca;
    }

    public int getIdSede() {
        return idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public float getRadioGeocerca() {
        return radioGeocerca;
    }

    public void setRadioGeocerca(float radioGeocerca) {
        this.radioGeocerca = radioGeocerca;
    }
}
