package com.piccolifield.data.repository;

import android.content.Context;

import com.piccolifield.data.local.AppDatabase;
import com.piccolifield.data.local.dao.ProspectoOfflineDao;
import com.piccolifield.data.local.entity.ProspectoOfflineEntity;
import com.piccolifield.data.remote.RetrofitClient;
import com.piccolifield.data.remote.api.ApiService;
import com.piccolifield.data.remote.dto.response.ApiResponse;
import com.piccolifield.model.Prospecto;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProspectoRepository {

    private final ApiService apiService;
    private final ProspectoOfflineDao prospectoDao;
    private final ExecutorService executorService;

    public ProspectoRepository(Context context) {
        apiService = RetrofitClient.createService();
        AppDatabase db = AppDatabase.getInstance(context);
        prospectoDao = db.prospectoOfflineDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void registrarProspecto(Prospecto prospecto, ProspectoCallback callback) {
        apiService.registrarProspecto(prospecto).enqueue(new Callback<ApiResponse<Prospecto>>() {
            @Override
            public void onResponse(Call<ApiResponse<Prospecto>> call, Response<ApiResponse<Prospecto>> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess();
                } else {
                    callback.onError("Error al registrar: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Prospecto>> call, Throwable t) {
                guardarProspectoOffline(prospecto, "INSERT", callback);
            }
        });
    }

    private void guardarProspectoOffline(Prospecto prospecto, String operacion, ProspectoCallback callback) {
        executorService.execute(() -> {
            ProspectoOfflineEntity entity = new ProspectoOfflineEntity(
                    prospecto.getId(),
                    prospecto.getNombre(),
                    prospecto.getDireccion(),
                    prospecto.getZona(),
                    prospecto.getTipo(),
                    prospecto.getLatitud(),
                    prospecto.getLongitud(),
                    prospecto.getEstado(),
                    prospecto.getFotoUrl(),
                    operacion,
                    "PENDIENTE"
            );
            prospectoDao.insertarProspecto(entity);
            callback.onOfflineSaved();
        });
    }

    public interface ProspectoCallback {
        void onSuccess();
        void onError(String mensaje);
        void onOfflineSaved();
    }
}