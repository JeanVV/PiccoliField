package com.piccolifield.data.model;

import com.google.gson.annotations.SerializedName;

public class SedeDto {

    @SerializedName(value = "idSede", alternate = {"id"})
    private int idSede;

    @SerializedName(value = "sede", alternate = {"nombre", "nombre_sede"})
    private String sede;

    @SerializedName("latitud")
    private double latitud;

    @SerializedName("longitud")
    private double longitud;

    @SerializedName("radio_geocerca")
    private float radioGeocerca;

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