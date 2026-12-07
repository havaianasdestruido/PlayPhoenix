package com.google.android.music.ui.playback;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.AsyncQueryHandler;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.lifecycle.LifecycleLoggedActivity;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.ui.common.ProductLogo;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PermissionUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class AudioPreviewActivity extends LifecycleLoggedActivity implements AudioManager.OnAudioFocusChangeListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, SeekBar.OnSeekBarChangeListener {
    private static final long STOP_TO_DESTROY_DELAY_MILLIS = TimeUnit.SECONDS.toMillis(1);
    private ImageView mAlbumArt;
    private TextView mArtistTextView;
    private AudioAttributes mAudioAttributes;
    private AudioFocusRequest mAudioFocusRequest;
    private AudioManager mAudioManager;
    private AudioPreviewBroadcastReceiver mAudioPreviewNoisyBroadcastReceiver;
    private int mDuration;
    MusicEventLogger mEventLogger;
    private Handler mFinishHandler;
    private TextView mLoadingText;
    private ImageButton mLogoButton;
    private MediaMetadataRetriever mMetadataRetriever;
    private MetadataRetrieverAsyncTask mMetadataRetrieverAsyncTask;
    private boolean mPausedByTransientLossOfFocus;
    private ImageButton mPlayPauseButton;
    private AudioPreviewPlayer mPlayer;
    private ProgressBar mProgressBar;
    private Handler mProgressRefresher;
    private SeekBar mSeekBar;
    private View mSeekbarAndLogoContainer;
    private View mTitleAndButtonsContainer;
    private TextView mTitleTextView;
    private Uri mUri;
    private boolean mIsSeeking = false;
    private boolean mRegisteredReceiver = false;
    private Runnable mFinishRunnable = new Runnable() { // from class: com.google.android.music.ui.playback.AudioPreviewActivity.1
        @Override // java.lang.Runnable
        public void run() {
            AudioPreviewActivity.this.finish();
        }
    };

    public static Intent createAudioPreviewViewIntent(Context context, Uri uri) {
        Intent intent = new Intent(context, AudioPreviewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        return intent;
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        this.mEventLogger.logPreviewPlayerOpenedEvent();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        Uri data = intent.getData();
        this.mUri = data;
        if (data == null) {
            finish();
            return;
        }
        setVolumeControlStream(3);
        requestWindowFeature(1);
        setContentView(R.layout.audiopreview);
        this.mProgressRefresher = new Handler();
        this.mAudioManager = (AudioManager) getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            this.mAudioAttributes = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
            this.mAudioFocusRequest = new AudioFocusRequest.Builder(2).setOnAudioFocusChangeListener(this).setAudioAttributes(this.mAudioAttributes).build();
        }
        initializeLayoutVariables();
        String scheme = this.mUri.getScheme();
        if ("http".equals(scheme) || "https".equals(scheme)) {
            this.mLoadingText.setText(getString(R.string.streamloadingtext, new Object[]{this.mUri.getHost()}));
        } else {
            this.mLoadingText.setVisibility(8);
        }
        Drawable logo = ProductLogo.getLogo(getApplicationContext());
        if (logo != null) {
            this.mLogoButton.setImageDrawable(logo);
        } else {
            this.mLogoButton.setVisibility(8);
        }
        AudioPreviewPlayer audioPreviewPlayer = (AudioPreviewPlayer) getLastNonConfigurationInstance();
        if (audioPreviewPlayer == null) {
            AudioPreviewPlayer audioPreviewPlayer2 = new AudioPreviewPlayer();
            this.mPlayer = audioPreviewPlayer2;
            audioPreviewPlayer2.setActivity(this);
            try {
                this.mPlayer.setDataSourceAndPrepare(this.mUri);
            } catch (FileNotFoundException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("Failed to open file: ");
                sb.append(valueOf);
                Log.d("AudioPreviewActivity", sb.toString());
                if (!PermissionUtils.checkReadStoragePermission(this)) {
                    handlePermissionsError();
                } else {
                    Toast.makeText(this, R.string.playback_failed, 0).show();
                }
                finish();
                return;
            } catch (Exception e2) {
                String valueOf2 = String.valueOf(e2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 21);
                sb2.append("Failed to open file: ");
                sb2.append(valueOf2);
                Log.d("AudioPreviewActivity", sb2.toString());
                Toast.makeText(this, R.string.playback_failed, 0).show();
                finish();
                return;
            }
        } else {
            this.mPlayer = audioPreviewPlayer;
            audioPreviewPlayer.setActivity(this);
            if (this.mPlayer.isPrepared()) {
                showPostPrepareUI();
            }
        }
        this.mMetadataRetriever = new MediaMetadataRetriever();
        MetadataRetrieverAsyncTask metadataRetrieverAsyncTask = new MetadataRetrieverAsyncTask(getApplicationContext(), this.mMetadataRetriever);
        this.mMetadataRetrieverAsyncTask = metadataRetrieverAsyncTask;
        metadataRetrieverAsyncTask.execute(this.mUri);
        this.mAudioPreviewNoisyBroadcastReceiver = new AudioPreviewBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        registerReceiver(this.mAudioPreviewNoisyBroadcastReceiver, intentFilter);
        this.mRegisteredReceiver = true;
    }

    private void injectDependencies() {
        if (this.mEventLogger == null) {
            this.mEventLogger = Factory.getMusicEventLogger(this);
        }
    }

    private void initializeLayoutVariables() {
        this.mTitleTextView = (TextView) findViewById(R.id.title_text_view);
        this.mArtistTextView = (TextView) findViewById(R.id.artist_text_view);
        this.mLoadingText = (TextView) findViewById(R.id.loading);
        this.mSeekBar = (SeekBar) findViewById(R.id.progress);
        this.mLogoButton = (ImageButton) findViewById(R.id.preview_logo_button);
        this.mAlbumArt = (ImageView) findViewById(R.id.preview_album_art);
        this.mProgressBar = (ProgressBar) findViewById(R.id.spinner);
        this.mTitleAndButtonsContainer = findViewById(R.id.title_and_buttons_container);
        this.mSeekbarAndLogoContainer = findViewById(R.id.seekbar_and_logo);
        this.mPlayPauseButton = (ImageButton) findViewById(R.id.play_pause_button);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onStop() {
        boolean isScreenOn;
        super.onStop();
        PowerManager powerManager = (PowerManager) getApplicationContext().getSystemService("power");
        if (Build.VERSION.SDK_INT >= 20) {
            isScreenOn = powerManager.isInteractive();
        } else {
            isScreenOn = powerManager.isScreenOn();
        }
        if (isScreenOn) {
            Handler handler = new Handler();
            this.mFinishHandler = handler;
            handler.postDelayed(this.mFinishRunnable, STOP_TO_DESTROY_DELAY_MILLIS);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onDestroy() {
        Handler handler = this.mFinishHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mFinishRunnable);
        }
        stopPlayback();
        if (this.mRegisteredReceiver) {
            unregisterReceiver(this.mAudioPreviewNoisyBroadcastReceiver);
        }
        MetadataRetrieverAsyncTask metadataRetrieverAsyncTask = this.mMetadataRetrieverAsyncTask;
        if (metadataRetrieverAsyncTask != null) {
            metadataRetrieverAsyncTask.cancel(true);
        }
        MediaMetadataRetriever mediaMetadataRetriever = this.mMetadataRetriever;
        if (mediaMetadataRetriever != null) {
            mediaMetadataRetriever.release();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public Object onRetainNonConfigurationInstance() {
        AudioPreviewPlayer audioPreviewPlayer = this.mPlayer;
        this.mPlayer = null;
        return audioPreviewPlayer;
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        finish();
        super.onUserLeaveHint();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            if (keyCode != 79) {
                if (keyCode == 126) {
                    startPlayback();
                    updatePlayPauseButton();
                    return true;
                } else if (keyCode == 127) {
                    pausePlayback();
                    updatePlayPauseButton();
                    return true;
                } else {
                    switch (keyCode) {
                        case 85:
                            break;
                        case 86:
                            break;
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                            return true;
                        default:
                            return super.onKeyDown(keyCode, event);
                    }
                }
            }
            handlePlayPausedToggled();
            return true;
        }
        stopPlayback();
        finish();
        return true;
    }

    private void startPlayback() {
        if (!(requestAudioFocus() == 1)) {
            Log.e("AudioPreviewActivity", "startPlayback did not obtain audio focus");
            return;
        }
        this.mPlayer.start();
        this.mProgressRefresher.postDelayed(new ProgressRefresher(), 200L);
    }

    private void stopPlayback() {
        Handler handler = this.mProgressRefresher;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        AudioPreviewPlayer audioPreviewPlayer = this.mPlayer;
        if (audioPreviewPlayer != null) {
            audioPreviewPlayer.release();
            this.mPlayer = null;
            abandonAudioFocus();
        }
        SeekBar seekBar = this.mSeekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pausePlayback() {
        AudioPreviewPlayer audioPreviewPlayer = this.mPlayer;
        if (audioPreviewPlayer != null && audioPreviewPlayer.isPlaying()) {
            this.mPlayer.pause();
        }
    }

    private int requestAudioFocus() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.mAudioManager.requestAudioFocus(this.mAudioFocusRequest);
        }
        return this.mAudioManager.requestAudioFocus(this, 3, 2);
    }

    private void abandonAudioFocus() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mAudioManager.abandonAudioFocusRequest(this.mAudioFocusRequest);
        } else {
            this.mAudioManager.abandonAudioFocus(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleAndArtist(String title, String artist) {
        if (!TextUtils.isEmpty(title)) {
            this.mTitleTextView.setText(title);
        }
        if (TextUtils.isEmpty(this.mTitleTextView.getText())) {
            this.mTitleTextView.setText(this.mUri.getLastPathSegment());
        }
        if (!TextUtils.isEmpty(artist)) {
            this.mArtistTextView.setText(artist);
        }
        if (TextUtils.isEmpty(this.mArtistTextView.getText())) {
            this.mArtistTextView.setVisibility(8);
        } else {
            this.mArtistTextView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTitleAndArtistIfEmpty() {
        setTitleAndArtist(null, null);
    }

    private void handlePermissionsError() {
        this.mEventLogger.logAndroidDebugEvent(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType.STORAGE_PERMISSIONS_PLAYBACK_ERROR);
        PermissionUtils.requestDefaultMusicPermissions(this);
    }

    public void onPlayPauseClicked(View v) {
        handlePlayPausedToggled();
    }

    private void handlePlayPausedToggled() {
        AudioPreviewPlayer audioPreviewPlayer = this.mPlayer;
        if (audioPreviewPlayer == null) {
            return;
        }
        if (audioPreviewPlayer.isPlaying()) {
            pausePlayback();
        } else {
            startPlayback();
        }
        updatePlayPauseButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayPauseButton() {
        if (this.mPlayPauseButton != null) {
            if (this.mPlayer.isPlaying()) {
                this.mPlayPauseButton.setImageResource(R.drawable.ic_pause_black_large);
                this.mPlayPauseButton.setContentDescription(getString(R.string.accessibility_pause));
                return;
            }
            this.mPlayPauseButton.setImageResource(R.drawable.ic_play_black);
            this.mPlayPauseButton.setContentDescription(getString(R.string.accessibility_play));
            this.mProgressRefresher.removeCallbacksAndMessages(null);
        }
    }

    public void previewLogoClicked(View v) {
        this.mEventLogger.logPreviewPlayerAppLogoClickedEvent();
        AppNavigation.goListenNow(getApplicationContext());
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        if (isFinishing()) {
            return;
        }
        this.mPlayer = (AudioPreviewPlayer) mp;
        setDefaultTitleAndArtistIfEmpty();
        this.mPlayer.start();
        showPostPrepareUI();
    }

    private void showPostPrepareUI() {
        this.mProgressBar.setVisibility(8);
        int duration = this.mPlayer.getDuration();
        this.mDuration = duration;
        if (duration != 0) {
            this.mSeekBar.setMax(duration);
        }
        this.mSeekBar.setOnSeekBarChangeListener(this);
        this.mLoadingText.setVisibility(8);
        this.mTitleAndButtonsContainer.setVisibility(0);
        this.mSeekbarAndLogoContainer.setVisibility(0);
        if (!(requestAudioFocus() == 1)) {
            Log.e("AudioPreviewActivity", "showPostPrepareUI did not obtain audio focus");
            this.mPausedByTransientLossOfFocus = false;
            this.mPlayer.pause();
        }
        this.mProgressRefresher.postDelayed(new ProgressRefresher(), 200L);
        updatePlayPauseButton();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Toast.makeText(this, R.string.playback_failed, 0).show();
        finish();
        return true;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        this.mSeekBar.setProgress(this.mDuration);
        updatePlayPauseButton();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        if (this.mPlayer == null) {
            abandonAudioFocus();
            return;
        }
        if (focusChange == -3 || focusChange == -2) {
            if (this.mPlayer.isPlaying()) {
                this.mPausedByTransientLossOfFocus = true;
                pausePlayback();
            }
        } else if (focusChange == -1) {
            this.mPausedByTransientLossOfFocus = false;
            pausePlayback();
        } else if (focusChange == 1 && this.mPausedByTransientLossOfFocus) {
            this.mPausedByTransientLossOfFocus = false;
            startPlayback();
        }
        updatePlayPauseButton();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar bar) {
        this.mIsSeeking = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
        AudioPreviewPlayer audioPreviewPlayer;
        if (fromUser && (audioPreviewPlayer = this.mPlayer) != null) {
            audioPreviewPlayer.seekTo(progress);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar bar) {
        this.mIsSeeking = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ProgressRefresher implements Runnable {
        private ProgressRefresher() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioPreviewActivity.this.mPlayer != null && !AudioPreviewActivity.this.mIsSeeking && AudioPreviewActivity.this.mDuration != 0) {
                AudioPreviewActivity.this.mSeekBar.setProgress(AudioPreviewActivity.this.mPlayer.getCurrentPosition());
            }
            AudioPreviewActivity.this.mProgressRefresher.removeCallbacksAndMessages(null);
            AudioPreviewActivity.this.mProgressRefresher.postDelayed(new ProgressRefresher(), 200L);
        }
    }

    /* loaded from: classes2.dex */
    private class AudioPreviewBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
        private AudioPreviewBroadcastReceiver() {
        }

        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (intent != null && "android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction()) && AudioPreviewActivity.this.mPlayer != null && AudioPreviewActivity.this.mPlayer.isPlaying()) {
                AudioPreviewActivity.this.pausePlayback();
                AudioPreviewActivity.this.updatePlayPauseButton();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AudioPreviewPlayer extends MediaPlayer implements MediaPlayer.OnPreparedListener {
        private AudioPreviewActivity mActivity;
        private boolean mIsPrepared;

        private AudioPreviewPlayer() {
            this.mIsPrepared = false;
        }

        public void setActivity(AudioPreviewActivity activity) {
            this.mActivity = activity;
            setOnPreparedListener(this);
            setOnErrorListener(this.mActivity);
            setOnCompletionListener(this.mActivity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDataSourceAndPrepare(Uri uri) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
            setDataSource(this.mActivity, uri);
            prepareAsync();
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mp) {
            this.mIsPrepared = true;
            this.mActivity.onPrepared(mp);
        }

        boolean isPrepared() {
            return this.mIsPrepared;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AudioPreviewQueryHandler extends AsyncQueryHandler {
        private final WeakReference<AudioPreviewActivity> mOwner;

        private AudioPreviewQueryHandler(WeakReference<AudioPreviewActivity> owner, ContentResolver resolver) {
            super(resolver);
            this.mOwner = owner;
        }

        /* JADX WARN: Finally extract failed */
        @Override // android.content.AsyncQueryHandler
        protected void onQueryComplete(int token, Object cookie, Cursor cursor) {
            String str;
            AudioPreviewActivity audioPreviewActivity = this.mOwner.get();
            if (!MusicUtils.isContextValid(audioPreviewActivity)) {
                return;
            }
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        int columnIndex = cursor.getColumnIndex("title");
                        int columnIndex2 = cursor.getColumnIndex("artist");
                        int columnIndex3 = cursor.getColumnIndex("album_art");
                        int columnIndex4 = cursor.getColumnIndex("_display_name");
                        String str2 = "";
                        if (columnIndex >= 0) {
                            str = cursor.getString(columnIndex);
                            if (columnIndex2 >= 0) {
                                str2 = cursor.getString(columnIndex2);
                            }
                        } else if (columnIndex4 < 0) {
                            Log.w("AudioPreviewActivity", "Cursor had no names for us");
                            str = "";
                        } else {
                            str = cursor.getString(columnIndex4);
                        }
                        audioPreviewActivity.setTitleAndArtist(str, str2);
                        if (columnIndex3 >= 0) {
                            new FilePathAlbumArtUpdaterAsyncTask(audioPreviewActivity.mAlbumArt).execute(new String[]{cursor.getString(columnIndex3)});
                        }
                        IOUtils.safeClose(cursor);
                        audioPreviewActivity.setDefaultTitleAndArtistIfEmpty();
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(cursor);
                    throw th;
                }
            }
            Log.w("AudioPreviewActivity", "empty cursor");
            IOUtils.safeClose(cursor);
            audioPreviewActivity.setDefaultTitleAndArtistIfEmpty();
        }
    }

    /* loaded from: classes2.dex */
    private class MetadataRetrieverAsyncTask extends AsyncTask<Uri, Void, Boolean> {
        private Context mContext;
        private MediaMetadataRetriever mMediaMetadataRetriever;

        MetadataRetrieverAsyncTask(Context context, MediaMetadataRetriever mediaMetadataRetriever) {
            this.mContext = context;
            this.mMediaMetadataRetriever = mediaMetadataRetriever;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Uri... params) {
            Uri uri = params[0];
            try {
                this.mMediaMetadataRetriever.setDataSource(this.mContext, uri);
                return true;
            } catch (RuntimeException e) {
                String uri2 = uri.toString();
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(uri2).length() + 73 + String.valueOf(valueOf).length());
                sb.append("Failed to set data source using MediaMetadataRetriever: ");
                sb.append(uri2);
                sb.append(" with exception: ");
                sb.append(valueOf);
                Log.d("AudioPreviewActivity", sb.toString());
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean succeeded) {
            if (succeeded.booleanValue()) {
                try {
                    String extractMetadata = this.mMediaMetadataRetriever.extractMetadata(7);
                    String extractMetadata2 = this.mMediaMetadataRetriever.extractMetadata(2);
                    AudioPreviewActivity.this.setTitleAndArtist(extractMetadata, extractMetadata2);
                    new ByteArrayAlbumArtUpdaterAsyncTask(AudioPreviewActivity.this.mAlbumArt).execute(new MediaMetadataRetriever[]{this.mMediaMetadataRetriever});
                    if (TextUtils.isEmpty(extractMetadata) || TextUtils.isEmpty(extractMetadata2)) {
                        AudioPreviewActivity.this.queryMediaStoreForMetadata();
                    }
                } catch (RuntimeException e) {
                    Log.d("AudioPreviewActivity", "Failed to get metadata using MediaMetadataRetriever");
                    AudioPreviewActivity.this.queryMediaStoreForMetadata();
                }
            } else if (!isCancelled()) {
                AudioPreviewActivity.this.queryMediaStoreForMetadata();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryMediaStoreForMetadata() {
        String scheme = this.mUri.getScheme();
        AudioPreviewQueryHandler audioPreviewQueryHandler = new AudioPreviewQueryHandler(new WeakReference(this), getContentResolver());
        String[] strArr = {"title", "artist", "album_art"};
        if (MediaSessionConstants.AUDIO_PREVIEW_CONTENT.equals(scheme)) {
            if ("media".equals(this.mUri.getAuthority())) {
                audioPreviewQueryHandler.startQuery(0, null, this.mUri, strArr, null, null, null);
            } else {
                audioPreviewQueryHandler.startQuery(0, null, this.mUri, null, null, null, null);
            }
        } else if ("file".equals(scheme)) {
            audioPreviewQueryHandler.startQuery(0, null, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "_data=?", new String[]{this.mUri.getPath()}, null);
        } else {
            AudioPreviewPlayer audioPreviewPlayer = this.mPlayer;
            if (audioPreviewPlayer != null && audioPreviewPlayer.isPrepared()) {
                setDefaultTitleAndArtistIfEmpty();
            }
        }
    }

    /* loaded from: classes2.dex */
    private static abstract class AlbumArtUpdaterAsyncTask<T> extends AsyncTask<T, Void, Bitmap> {
        private ImageView mImageView;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public abstract Bitmap doInBackground(T... params);

        AlbumArtUpdaterAsyncTask(ImageView imageView) {
            this.mImageView = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap artBitmap) {
            if (artBitmap != null) {
                this.mImageView.setImageBitmap(artBitmap);
            } else {
                this.mImageView.setImageResource(R.drawable.bg_default_album_art);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ByteArrayAlbumArtUpdaterAsyncTask extends AlbumArtUpdaterAsyncTask<MediaMetadataRetriever> {
        ByteArrayAlbumArtUpdaterAsyncTask(ImageView imageView) {
            super(imageView);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.ui.playback.AudioPreviewActivity.AlbumArtUpdaterAsyncTask, android.os.AsyncTask
        public Bitmap doInBackground(MediaMetadataRetriever... params) {
            try {
                byte[] embeddedPicture = params[0].getEmbeddedPicture();
                if (embeddedPicture == null || embeddedPicture.length <= 0) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length, options);
                options.inSampleSize = ViewUtils.calculateInSampleSize(options.outWidth, options.outHeight, 200, 200);
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length, options);
            } catch (RuntimeException e) {
                Log.d("AudioPreviewActivity", "Failed to get embedded picture using MediaMetadataRetriever");
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class FilePathAlbumArtUpdaterAsyncTask extends AlbumArtUpdaterAsyncTask<String> {
        FilePathAlbumArtUpdaterAsyncTask(ImageView imageView) {
            super(imageView);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.ui.playback.AudioPreviewActivity.AlbumArtUpdaterAsyncTask, android.os.AsyncTask
        public Bitmap doInBackground(String... params) {
            String str = params[0];
            if (str != null && !str.isEmpty()) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                options.inSampleSize = ViewUtils.calculateInSampleSize(options.outWidth, options.outHeight, 200, 200);
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFile(str, options);
            }
            return null;
        }
    }
}
