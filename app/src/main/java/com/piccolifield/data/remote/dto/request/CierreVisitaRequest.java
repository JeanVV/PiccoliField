package com.piccolifield.data.remote.dto.request;

import com.google.gson.annotations.SerializedName;

public class CierreVisitaRequest {

    @SerializedName("idCliente")
    private int idCliente;

    @SerializedName("idVendedor")
    private int idVendedor;

    @SerializedName("resultado")
    private String resultado; // "VENTA", "SIN_INTERES", "REPROGRAMADA"

    @SerializedName("observacion")
    private String observacion;

    @SerializedName("latitud")
    private double latitud;

    @SerializedName("longitud")
    private double longitud;

    @SerializedName("fechaHoraCierre")
    private String fechaHoraCierre;

    @SerializedName("fechaReprogramada")
    private String fechaReprogramada; // "YYYY-MM-DD HH:mm:ss"

    public CierreVisitaRequest() {
    }

    public CierreVisitaRequest(int idCliente, int idVendedor, String resultado, String observacion, double latitud, double longitud, String fechaHoraCierre, String fechaReprogramada) {
        this.idCliente = idCliente;
        this.idVendedor = idVendedor;
        this.resultado = resultado;
        this.observacion = observacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaHoraCierre = fechaHoraCierre;
        this.fechaReprogramada = fechaReprogramada;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdVendedor() { return idVendedor; }
    public void setIdVendedor(int idVendedor) { this.idVendedor = idVendedor; }

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    public String getFechaHoraCierre() { return fechaHoraCierre; }
    public void setFechaHoraCierre(String fechaHoraCierre) { this.fechaHoraCierre = fechaHoraCierre; }

    public String getFechaReprogramada() { return fechaReprogramada; }
    public void setFechaReprogramada(String fechaReprogramada) { this.fechaReprogramada = fechaReprogramada; }
}
