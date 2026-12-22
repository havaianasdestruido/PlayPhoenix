package com.google.android.music.server;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Small settings screen for selecting and checking a self-hosted server. */
public final class PlayPhoenixServerSettingsActivity extends Activity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private EditText urlInput;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        root.setPadding(padding, padding, padding, padding);
        TextView help = new TextView(this);
        help.setText("Enter the base URL of a PlayPhoenixSrv instance. Remote servers require HTTPS.");
        root.addView(help);
        urlInput = new EditText(this);
        urlInput.setSingleLine(true);
        urlInput.setHint("https://music.example.org");
        urlInput.setText(PlayPhoenixServerConfig.getBaseUrl(this));
        root.addView(urlInput);
        Button save = new Button(this);
        save.setText("Save server");
        root.addView(save);
        Button check = new Button(this);
        check.setText("Test connection");
        root.addView(check);
        Button browse = new Button(this);
        browse.setText("Browse tracks");
        root.addView(browse);
        status = new TextView(this);
        root.addView(status);
        setContentView(root);
        save.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                try {
                    PlayPhoenixServerConfig.setBaseUrl(PlayPhoenixServerSettingsActivity.this,
                            urlInput.getText().toString());
                    status.setText("Server URL saved.");
                } catch (IllegalArgumentException e) {
                    status.setText(e.getMessage());
                }
            }
        });
        check.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) { testConnection(); }
        });
        browse.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                try {
                    PlayPhoenixServerConfig.setBaseUrl(PlayPhoenixServerSettingsActivity.this,
                            urlInput.getText().toString());
                    startActivity(new android.content.Intent(PlayPhoenixServerSettingsActivity.this,
                            PlayPhoenixServerBrowserActivity.class));
                } catch (IllegalArgumentException invalid) {
                    status.setText(invalid.getMessage());
                }
            }
        });
    }

    private void testConnection() {
        final String endpoint;
        try {
            endpoint = PlayPhoenixServerConfig.pingUrl(urlInput.getText().toString());
        } catch (IllegalArgumentException e) {
            status.setText(e.getMessage());
            return;
        }
        status.setText("Checking server…");
        executor.execute(new Runnable() {
            @Override public void run() {
                final String result = checkEndpoint(endpoint);
                runOnUiThread(new Runnable() {
                    @Override public void run() { if (!isFinishing()) status.setText(result); }
                });
            }
        });
    }

    private static String checkEndpoint(String endpoint) {
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(endpoint).openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.setRequestMethod("GET");
            int responseCode = connection.getResponseCode();
            if (responseCode != 200) return "Server returned HTTP " + responseCode + ".";
            java.io.InputStream input = connection.getInputStream();
            java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            input.close();
            JSONObject response = new JSONObject(output.toString("UTF-8"));
            return "ok".equals(response.optString("status"))
                    && "PlayPhoenixSrv".equals(response.optString("service"))
                    ? "PlayPhoenixSrv is reachable."
                    : "The server did not identify itself as PlayPhoenixSrv.";
        } catch (Exception e) {
            return "Could not reach server: " + e.getMessage();
        } finally {
            if (connection != null) connection.disconnect();
        }
    }

    @Override protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}
