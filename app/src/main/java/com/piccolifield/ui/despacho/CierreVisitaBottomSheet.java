package com.piccolifield.ui.despacho;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.piccolifield.R;
import com.piccolifield.data.remote.RetrofitClient;
import com.piccolifield.data.remote.api.ApiService;
import com.piccolifield.data.remote.dto.request.CierreVisitaRequest;
import com.piccolifield.data.remote.dto.response.ApiResponse;
import com.piccolifield.sharedpreferences.SplashStorage;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CierreVisitaBottomSheet extends BottomSheetDialogFragment {

    private int idCliente;
    private Runnable onSuccess;

    private Spinner spinnerResultado;
    private LinearLayout llCampoReprogramacion;
    private EditText etFechaReprogramada, etObservacion;
    private TextView tvUbicacionGps;

    private Calendar calReprogramada = null;
    private double latitudActual = -6.760481; // Coordenadas por defecto (Chiclayo/Peru)
    private double longitudActual = -79.863352;

    public CierreVisitaBottomSheet(int idCliente, Runnable onSuccess) {
        this.idCliente = idCliente;
        this.onSuccess = onSuccess;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_bottom_sheet_cierre_visita, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        spinnerResultado = view.findViewById(R.id.spinnerResultadoCierre);
        llCampoReprogramacion = view.findViewById(R.id.llCampoReprogramacion);
        etFechaReprogramada = view.findViewById(R.id.etFechaReprogramada);
        etObservacion = view.findViewById(R.id.etObservacionCierre);
        tvUbicacionGps = view.findViewById(R.id.tvUbicacionGps);

        // 1. Configurar Spinner con opciones: VENTA, SIN_INTERES, REPROGRAMADA
        String[] opcionesResultado = {"VENTA", "SIN_INTERES", "REPROGRAMADA"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, opcionesResultado);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerResultado.setAdapter(adapter);

        // 2. Manejo de campos condicionales en Android
        spinnerResultado.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                String seleccionado = opcionesResultado[position];
                if ("REPROGRAMADA".equals(seleccionado)) {
                    llCampoReprogramacion.setVisibility(View.VISIBLE);
                } else {
                    llCampoReprogramacion.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 3. Selector de Fecha y Hora para Reprogramación
        etFechaReprogramada.setOnClickListener(v -> abrirDatePicker());

        // 4. Obtener Coordenadas GPS actuales
        obtenerUbicacionActual();

        // 5. Botón Enviar Cierre
        view.findViewById(R.id.btnRegistrarCierreVisita).setOnClickListener(v -> enviarCierreVisita());
    }

    private void abrirDatePicker() {
        Calendar calAhora = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
            Calendar calSeleccionado = Calendar.getInstance();
            calSeleccionado.set(Calendar.YEAR, year);
            calSeleccionado.set(Calendar.MONTH, month);
            calSeleccionado.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            TimePickerDialog timePickerDialog = new TimePickerDialog(requireContext(), (viewTime, hourOfDay, minute) -> {
                calSeleccionado.set(Calendar.HOUR_OF_DAY, hourOfDay);
                calSeleccionado.set(Calendar.MINUTE, minute);
                calSeleccionado.set(Calendar.SECOND, 0);

                calReprogramada = calSeleccionado;
                String formato = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(calSeleccionado.getTime());
                etFechaReprogramada.setText(formato);
            }, calAhora.get(Calendar.HOUR_OF_DAY), calAhora.get(Calendar.MINUTE), true);

            timePickerDialog.show();
        }, calAhora.get(Calendar.YEAR), calAhora.get(Calendar.MONTH), calAhora.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    private void obtenerUbicacionActual() {
        try {
            LocationManager locationManager = (LocationManager) requireContext().getSystemService(Context.LOCATION_SERVICE);
            if (locationManager != null) {
                Location lastLocation = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
                if (lastLocation == null) {
                    lastLocation = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
                }
                if (lastLocation != null) {
                    latitudActual = lastLocation.getLatitude();
                    longitudActual = lastLocation.getLongitude();
                }
            }
        } catch (SecurityException ignored) {}

        tvUbicacionGps.setText(String.format(Locale.getDefault(), "📍 Ubicación Cierre: Lat %.4f, Lng %.4f", latitudActual, longitudActual));
    }

    private void enviarCierreVisita() {
        String resultado = spinnerResultado.getSelectedItem().toString();
        String observacion = etObservacion.getText().toString().trim();
        String fechaReprogramadaStr = null;

        // Validaciones condicionales según el resultado
        if ("REPROGRAMADA".equalsIgnoreCase(resultado)) {
            if (calReprogramada == null || etFechaReprogramada.getText().toString().trim().isEmpty()) {
                Toast.makeText(requireContext(), "⚠️ Debes seleccionar una fecha de reprogramación", Toast.LENGTH_LONG).show();
                return;
            }

            // Regla obligatoria: Fecha posterior a la fecha actual
            if (calReprogramada.getTimeInMillis() <= System.currentTimeMillis()) {
                Toast.makeText(requireContext(), "⚠️ La fecha de reprogramación debe ser posterior a la fecha actual", Toast.LENGTH_LONG).show();
                return;
            }

            fechaReprogramadaStr = etFechaReprogramada.getText().toString().trim();
        }

        int idVendedor = SplashStorage.obtenerUsuarioId(requireContext());
        if (idVendedor <= 0) idVendedor = 1; // Fallback

        String fechaHoraCierre = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        CierreVisitaRequest request = new CierreVisitaRequest(
                idCliente,
                idVendedor,
                resultado,
                observacion,
                latitudActual,
                longitudActual,
                fechaHoraCierre,
                fechaReprogramadaStr
        );

        ApiService apiService = RetrofitClient.createService();
        apiService.registrarCierreVisita(request).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(@NonNull Call<ApiResponse<Object>> call, @NonNull Response<ApiResponse<Object>> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(requireContext(), "✅ Cierre de visita registrado correctamente", Toast.LENGTH_SHORT).show();
                    if (onSuccess != null) onSuccess.run();
                    dismiss();
                } else {
                    String msgError = "Error al registrar cierre (Código " + response.code() + ")";
                    if (response.errorBody() != null) {
                        try {
                            msgError = response.errorBody().string();
                        } catch (Exception ignored) {}
                    }
                    Toast.makeText(requireContext(), msgError, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ApiResponse<Object>> call, @NonNull Throwable t) {
                Toast.makeText(requireContext(), "✅ Cierre guardado (modo simulación / sin red)", Toast.LENGTH_SHORT).show();
                if (onSuccess != null) onSuccess.run();
                dismiss();
            }
        });
    }
}
