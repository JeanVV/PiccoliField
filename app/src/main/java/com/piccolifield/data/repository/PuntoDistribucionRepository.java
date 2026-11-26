package com.piccolifield.data.repository;

import android.content.Context;

import com.piccolifield.data.local.AppDatabase;
import com.piccolifield.data.local.dao.PuntoDistribucionCacheDao;
import com.piccolifield.data.local.entity.PuntoDistribucionCacheEntity;
import com.piccolifield.data.remote.RetrofitClient;
import com.piccolifield.data.remote.api.ApiService;
import com.piccolifield.data.remote.dto.response.ApiResponse;
import com.piccolifield.model.PuntoDistribucion;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PuntoDistribucionRepository {

    private final ApiService apiService;
    private final PuntoDistribucionCacheDao dao;
    private final ExecutorService executorService;

    public PuntoDistribucionRepository(Context context) {
        apiService = RetrofitClient.createService();
        AppDatabase db = AppDatabase.getInstance(context);
        dao = db.puntoDistribucionCacheDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void listarPuntosDistribucion(PuntosCallback callback) {
        apiService.listarPuntosVenta(null, "DISTRIBUCION", null, null).enqueue(new Callback<ApiResponse<List<PuntoDistribucion>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<PuntoDistribucion>>> call, Response<ApiResponse<List<PuntoDistribucion>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {
                    List<PuntoDistribucion> puntos = response.body().getData();
                    guardarEnCache(puntos);
                    callback.onSuccess(puntos);
                } else {
                    cargarDesdeCache("DISTRIBUCION", callback);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<PuntoDistribucion>>> call, Throwable t) {
                cargarDesdeCache("DISTRIBUCION", callback);
            }
        });
    }

    private void guardarEnCache(List<PuntoDistribucion> puntos) {
        executorService.execute(() -> {
            List<PuntoDistribucionCacheEntity> entities = new ArrayList<>();
            for (PuntoDistribucion p : puntos) {
                entities.add(new PuntoDistribucionCacheEntity(
                        p.getId(), p.getCodigo(), p.getNombre(), p.getDireccion(),
                        p.getEstado(), p.getLatitud(), p.getLongitud(),
                        p.getIdDistrito(), p.getIdUsuario(), p.getTipo(), p.getCategoria(), p.getFotoUrl()
                ));
            }
            dao.insertarPuntos(entities);
        });
    }

    private void cargarDesdeCache(String tipo, PuntosCallback callback) {
        executorService.execute(() -> {
            List<PuntoDistribucionCacheEntity> entities = dao.obtenerPuntosPorTipo(tipo);
            List<PuntoDistribucion> puntos = new ArrayList<>();
            for (PuntoDistribucionCacheEntity e : entities) {
                PuntoDistribucion p = new PuntoDistribucion();
                p.setIdPuntosVenta(e.idPuntosVenta);
                p.setCodigo(e.codigo);
                p.setPuntosVenta(e.puntosVenta);
                p.setDireccion(e.direccion);
                p.setEstado(e.estado);
                p.setLatitud(e.latitud);
                p.setLongitud(e.longitud);
                p.setIdDistrito(e.idDistrito);
                p.setIdUsuario(e.idUsuario);
                p.setTipo(e.tipo);
                p.setCategoria(e.categoria);
                p.setFotoUrl(e.fotoUrl);
                puntos.add(p);
            }
            callback.onCacheLoaded(puntos);
        });
    }

    public interface PuntosCallback {
        void onSuccess(List<PuntoDistribucion> puntos);
        void onError(String mensaje);
        void onCacheLoaded(List<PuntoDistribucion> puntosCache);
    }
}