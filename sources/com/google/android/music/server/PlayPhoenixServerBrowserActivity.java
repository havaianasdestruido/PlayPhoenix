package com.google.android.music.server;

import android.app.Activity;
import android.media.AudioManager;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/** Browses the configured PlayPhoenixSrv library and streams selected tracks. */
public final class PlayPhoenixServerBrowserActivity extends Activity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final List<PlayPhoenixTrack> tracks = new ArrayList<>();
    private TextView status;
    private EditText search;
    private ArrayAdapter<String> adapter;
    private MediaPlayer player;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        root.setPadding(padding, padding, padding, padding);
        search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Search server tracks");
        root.addView(search);
        Button refresh = new Button(this);
        refresh.setText("Search / refresh");
        root.addView(refresh);
        status = new TextView(this);
        status.setText("Loading tracks…");
        root.addView(status);
        ListView list = new ListView(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<String>());
        list.setAdapter(adapter);
        root.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        Button stop = new Button(this);
        stop.setText("Stop playback");
        root.addView(stop);
        setContentView(root);
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) { loadTracks(); }
        });
        stop.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) { stopPlayback(); }
        });
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                play(tracks.get(position));
            }
        });
        loadTracks();
    }

    private void loadTracks() {
        final String base = PlayPhoenixServerConfig.getBaseUrl(this);
        final String endpoint;
        try { endpoint = PlayPhoenixServerConfig.tracksUrl(base, search.getText().toString()); }
        catch (IllegalArgumentException invalid) { status.setText(invalid.getMessage()); return; }
        status.setText("Loading tracks…");
        executor.execute(new Runnable() {
            @Override public void run() {
                final FetchResult loaded = fetchResult(endpoint, base);
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (isFinishing()) return;
                        tracks.clear();
                        adapter.clear();
                        if (loaded.tracks == null) { status.setText("Could not load tracks: " + loaded.error); return; }
                        tracks.addAll(loaded.tracks);
                        for (PlayPhoenixTrack track : loaded.tracks) adapter.add(track.title);
                        status.setText(loaded.tracks.size() + " tracks");
                    }
                });
            }
        });
    }

    private static FetchResult fetchResult(String endpoint, String base) {
        try { return new FetchResult(fetch(endpoint, base), null); }
        catch (Exception failure) { return new FetchResult(null, failure.getMessage()); }
    }

    private static final class FetchResult {
        final List<PlayPhoenixTrack> tracks;
        final String error;
        FetchResult(List<PlayPhoenixTrack> tracks, String error) { this.tracks = tracks; this.error = error; }
    }

    private static List<PlayPhoenixTrack> fetch(String endpoint, String base) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(endpoint).openConnection();
        connection.setConnectTimeout(8000);
        connection.setReadTimeout(15000);
        try {
            if (connection.getResponseCode() != 200) throw new IllegalStateException("Server returned HTTP " + connection.getResponseCode());
            InputStream input = connection.getInputStream();
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            input.close();
            JSONArray json = new JSONObject(output.toString("UTF-8")).optJSONArray("tracks");
            if (json == null) throw new IllegalArgumentException("Server response has no tracks array.");
            List<PlayPhoenixTrack> tracks = new ArrayList<>();
            for (int i = 0; i < json.length(); i++) tracks.add(PlayPhoenixTrack.fromJson(json.getJSONObject(i), base));
            return tracks;
        } finally { connection.disconnect(); }
    }

    private void play(final PlayPhoenixTrack track) {
        stopPlayback();
        try {
            player = new MediaPlayer();
            if (Build.VERSION.SDK_INT >= 21) {
                player.setAudioAttributes(new AudioAttributes.Builder().setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).setUsage(AudioAttributes.USAGE_MEDIA).build());
            } else {
                player.setAudioStreamType(AudioManager.STREAM_MUSIC);
            }
            player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override public void onPrepared(MediaPlayer mediaPlayer) { mediaPlayer.start(); status.setText("Playing " + track.title); }
            });
            player.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override public boolean onError(MediaPlayer mediaPlayer, int what, int extra) { status.setText("Could not play " + track.title + " (" + what + "/" + extra + ")"); stopPlayback(); return true; }
            });
            player.setDataSource(track.streamUrl);
            player.prepareAsync();
            status.setText("Connecting to " + track.title + "…");
        } catch (Exception failure) { status.setText("Could not play track: " + failure.getMessage()); stopPlayback(); }
    }

    private void stopPlayback() {
        if (player != null) { try { if (player.isPlaying()) player.stop(); } catch (IllegalStateException ignored) { } player.release(); player = null; }
    }

    @Override protected void onDestroy() { stopPlayback(); executor.shutdownNow(); super.onDestroy(); }
}
