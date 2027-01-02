package com.forja.lector;

import android.app.Activity;
import android.graphics.Color;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Bundle;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/** Lector de tarjetas: lee el UID, pregunta a la PC y pinta verde o rojo. No decide nada. */
public class MainActivity extends Activity implements NfcAdapter.ReaderCallback {
    private static final String TOKEN = "forja-lector";
    private static final int GRIS  = Color.rgb(23, 25, 30);
    private static final int VERDE = Color.rgb(20, 140, 72);
    private static final int ROJO  = Color.rgb(200, 30, 45);

    private NfcAdapter   nfc;
    private LinearLayout fondo;
    private TextView     lblTitulo, lblDetalle;
    private EditText     txtServidor;
    private final Runnable volverAEspera = () -> pintar(GRIS, "Acerca tu tarjeta", "Ponla detrás del celular");

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        crearPantalla();
        nfc = NfcAdapter.getDefaultAdapter(this);
        if (nfc == null)
            pintar(ROJO, "Sin NFC", "Este celular no puede leer tarjetas");
        else if (!nfc.isEnabled())
            pintar(ROJO, "NFC apagado", "Actívalo en Ajustes y vuelve a abrir la app");
        else
            volverAEspera.run();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (nfc == null) return;
        int tipos = NfcAdapter.FLAG_READER_NFC_A | NfcAdapter.FLAG_READER_NFC_B
                  | NfcAdapter.FLAG_READER_NFC_F | NfcAdapter.FLAG_READER_NFC_V
                  | NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK;      // solo queremos el UID
        nfc.enableReaderMode(this, this, tipos, null);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (nfc != null) nfc.disableReaderMode(this);
    }

    /** Android lo llama en un hilo aparte cada vez que detecta una tarjeta. */
    @Override
    public void onTagDiscovered(Tag tarjeta) {
        String uid = aHexadecimal(tarjeta.getId());
        try {
            JSONObject r = enviar(uid);
            boolean permitido = r.optBoolean("permitido");
            String  nombre    = r.optString("nombre");
            String  detalle   = r.optString("motivo");
            if (permitido && r.optLong("dias") > 0)
                detalle += "\nTe quedan " + r.optLong("dias") + " días";
            pintar(permitido ? VERDE : ROJO, nombre.isEmpty() ? "No pasa" : nombre, detalle);
        } catch (IOException | JSONException e) {
            pintar(ROJO, "Sin conexión", "Revisa la dirección de la PC\nUID leído: " + uid);
        }
    }

    /** POST http://PC:8080/api/lectura con el UID como texto. */
    private JSONObject enviar(String uid) throws IOException, JSONException {
        URL url = new URL("http://" + txtServidor.getText().toString().trim() + "/api/lectura");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        try {
            con.setRequestMethod("POST");
            con.setConnectTimeout(3000);
            con.setReadTimeout(3000);
            con.setDoOutput(true);
            con.setRequestProperty("X-Token", TOKEN);
            try (OutputStream salida = con.getOutputStream()) {
                salida.write(uid.getBytes("UTF-8"));
            }
            InputStream entrada = con.getResponseCode() == 200 ? con.getInputStream() : con.getErrorStream();
            try (Scanner lector = new Scanner(entrada, "UTF-8").useDelimiter("\\A")) {
                return new JSONObject(lector.hasNext() ? lector.next() : "{}");
            }
        } finally {
            con.disconnect();
        }
    }

    /** {0x04, 0xA1} se convierte en "04A1". */
    private String aHexadecimal(byte[] bytes) {
        StringBuilder texto = new StringBuilder();
        for (byte b : bytes)
            texto.append(String.format("%02X", b));
        return texto.toString();
    }

    /** Solo el hilo principal puede tocar la pantalla, por eso runOnUiThread. */
    private void pintar(int color, String titulo, String detalle) {
        runOnUiThread(() -> {
            fondo.setBackgroundColor(color);
            lblTitulo.setText(titulo);
            lblDetalle.setText(detalle);
            fondo.removeCallbacks(volverAEspera);
            if (color != GRIS && nfc != null && nfc.isEnabled())
                fondo.postDelayed(volverAEspera, 4000);
        });
    }

    private void crearPantalla() {
        fondo = new LinearLayout(this);
        fondo.setOrientation(LinearLayout.VERTICAL);
        fondo.setGravity(Gravity.CENTER);
        fondo.setPadding(60, 60, 60, 60);
        lblTitulo   = crearTexto(38);
        lblDetalle  = crearTexto(20);
        txtServidor = new EditText(this);
        txtServidor.setText("127.0.0.1:8080");          // por cable. Por Wi-Fi: IP de la PC
        txtServidor.setTextColor(Color.WHITE);
        txtServidor.setGravity(Gravity.CENTER);
        txtServidor.setSingleLine(true);
        fondo.addView(lblTitulo);
        fondo.addView(lblDetalle);
        fondo.addView(txtServidor);
        setContentView(fondo);
    }

    private TextView crearTexto(int tamano) {
        TextView t = new TextView(this);
        t.setTextSize(tamano);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, 0, 0, 40);
        return t;
    }
}