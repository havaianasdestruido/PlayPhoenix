package com.google.android.music.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.Pair;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtType;
import com.google.android.music.art.StaticArt;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.QueueUtils;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.mylibrary.ArtistPageActivity;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.search.SearchUIController;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.TypefaceUtil;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Function;

/* loaded from: classes2.dex */
public class QueuePlayingFromHeaderView extends RelativeLayout implements View.OnClickListener, SimpleArtView.OnArtChangeListener {
    private static final String[] ALBUM_COLUMNS;
    private static final String[] ARTIST_SHUFFLE_COLUMNS;
    private static final boolean LOGV;
    private static final String[] PLAYLIST_COLUMNS;
    private AccessibilityManager mAccessibilityManager;
    private boolean mBackgroundNeedsUpdate;
    private SimpleArtView mBackgroundView;
    private ContainerDescriptor mContainerDescriptor;
    private TextView mContainerInfoView;
    private ShapeDrawable mGradient;
    private boolean mIsAttached;
    private boolean mIsRadio;
    private QueuePlayingFromHeaderListener mListener;
    private View mOverlayView;
    private String mPlayingFromBoldText;
    private String mPlayingFromDescription;
    private SharedPreferences.OnSharedPreferenceChangeListener mPrefChangeListener;
    private ImageView mRefreshButton;
    private Drawable mShade;

    /* loaded from: classes2.dex */
    public interface QueuePlayingFromHeaderListener {
        void onRefreshClicked();
    }

    static {
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI) || DebugUtils.isLoggable(DebugUtils.MusicTag.ALBUM_ART);
        PLAYLIST_COLUMNS = new String[]{"playlist_type"};
        ALBUM_COLUMNS = new String[]{"album_artist"};
        ARTIST_SHUFFLE_COLUMNS = new String[]{"artist"};
    }

    public QueuePlayingFromHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mBackgroundNeedsUpdate = false;
        this.mIsAttached = false;
        this.mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
                if ("DisplayOptions".equals(key)) {
                    MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            QueuePlayingFromHeaderView.this.updateRefreshButtonVisibility();
                        }
                    }, QueuePlayingFromHeaderView.this.getContext());
                }
            }
        };
        init();
    }

    public QueuePlayingFromHeaderView(Context context) {
        super(context);
        this.mBackgroundNeedsUpdate = false;
        this.mIsAttached = false;
        this.mPrefChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
                if ("DisplayOptions".equals(key)) {
                    MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            QueuePlayingFromHeaderView.this.updateRefreshButtonVisibility();
                        }
                    }, QueuePlayingFromHeaderView.this.getContext());
                }
            }
        };
        init();
    }

    private void init() {
        LayoutInflater from = LayoutInflater.from(getContext());
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        from.inflate(R.layout.queue_playing_from, (ViewGroup) this, true);
        this.mContainerInfoView = (TextView) findViewById(R.id.container_info);
        TypefaceUtil.setTypeface((TextView) findViewById(R.id.playing_from), 1);
        this.mRefreshButton = (ImageView) findViewById(R.id.refresh_button);
        initRefreshButton();
        SimpleArtView simpleArtView = (SimpleArtView) findViewById(R.id.image);
        this.mBackgroundView = simpleArtView;
        simpleArtView.addArtListener(this);
        this.mOverlayView = findViewById(R.id.overlay);
        final int color = getResources().getColor(R.color.queue_header_shade);
        this.mShade = new ColorDrawable(color);
        this.mGradient = new ShapeDrawable(new RectShape());
        this.mGradient.setShaderFactory(new ShapeDrawable.ShaderFactory() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.2
            @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
            public Shader resize(int width, int height) {
                int width2 = QueuePlayingFromHeaderView.this.mBackgroundView.getWidth();
                float f = width;
                float f2 = (width - width2) / f;
                float f3 = (width - (width2 / 2)) / f;
                if (QueuePlayingFromHeaderView.LOGV) {
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("mGradient.shaderFactory: secondPoint=");
                    sb.append(f2);
                    sb.append(", thirdPoint=");
                    sb.append(f3);
                    Log.v("QueueHeaderView", sb.toString());
                }
                int i = color;
                return new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{-16777216, -16777216, i, i}, new float[]{0.0f, f2, f3, 1.0f}, Shader.TileMode.CLAMP);
            }
        });
        Pair<Integer, Integer> screenSortedDimensions = ViewUtils.getScreenSortedDimensions(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay());
        int intValue = screenSortedDimensions.second.intValue() - screenSortedDimensions.first.intValue();
        this.mGradient.setBounds(intValue, 0, (screenSortedDimensions.first.intValue() / 2) + intValue, getHeight());
        setBackgroundColor(-16777216);
        setOnClickListener(this);
    }

    private void initRefreshButton() {
        Resources resources = getResources();
        StateListDrawable stateListDrawable = new StateListDrawable();
        Bitmap decodeResource = BitmapFactory.decodeResource(resources, R.drawable.btn_refresh_station_white);
        Bitmap createBitmap = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAlpha(204);
        canvas.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, decodeResource);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        stateListDrawable.addState(new int[]{16842919}, bitmapDrawable);
        stateListDrawable.addState(StateSet.WILD_CARD, bitmapDrawable2);
        this.mRefreshButton.setImageDrawable(stateListDrawable);
        this.mRefreshButton.setOnClickListener(this);
        updateRefreshButtonVisibility();
    }

    public void update(ContainerDescriptor container, boolean isRadio) {
        if (LOGV) {
            String valueOf = String.valueOf(container);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
            sb.append("update isPlayingRadio=");
            sb.append(isRadio);
            sb.append(", container=");
            sb.append(valueOf);
            Log.v("QueueHeaderView", sb.toString());
        }
        if (!this.mIsAttached) {
            this.mContainerDescriptor = container;
        } else if (container == null) {
        } else {
            if (!this.mBackgroundNeedsUpdate && container.equals(this.mContainerDescriptor)) {
                return;
            }
            this.mContainerDescriptor = container;
            updateArt(container);
            updateInfo(container);
            setIsRadio(container.getType().equals(ContainerDescriptor.Type.LUCKY_RADIO) || (container.getType().equals(ContainerDescriptor.Type.RADIO) && isRadio) || (container.getType().equals(ContainerDescriptor.Type.PLAYLIST) && isRadio), false);
            setupClickHandling();
            this.mBackgroundNeedsUpdate = false;
        }
    }

    private void updateArt(ContainerDescriptor container) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.mBackgroundView.setAspectRatio(getHeight() / getWidth());
        this.mBackgroundView.bind(container.asDocument(), ArtType.QUEUE_HEADER);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.QueuePlayingFromHeaderView$8  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type;

        static {
            int[] iArr = new int[ContainerDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = iArr;
            try {
                iArr[ContainerDescriptor.Type.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.THUMBS_UP_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.STORE_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ALBUM.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ARTIST.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST_SHUFFLE.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SEARCH_RESULTS.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_IN_A_GENRE.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_SERIES.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_PODLIST.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_IN_ALL_ACCESS.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.WS_INSTANT_MIX.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_GENRE.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_ARTIST.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SOUND_SEARCH_RESULT.ordinal()] = 20;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SINGLE_SONG.ordinal()] = 21;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_SINGLE_SONG.ordinal()] = 22;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY.ordinal()] = 23;
            } catch (NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RADIO.ordinal()] = 24;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.LUCKY_RADIO.ordinal()] = 25;
            } catch (NoSuchFieldError e25) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void setupClickHandling() {
        switch (AnonymousClass8.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[this.mContainerDescriptor.getType().ordinal()]) {
            case 1:
                if (this.mIsRadio) {
                    if (LOGV) {
                        Log.v("QueueHeaderView", "Disabling click handling");
                    }
                    setClickable(false);
                    return;
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            default:
                if (LOGV) {
                    Log.v("QueueHeaderView", "Disabling click handling");
                }
                setClickable(false);
                return;
        }
        if (LOGV) {
            Log.v("QueueHeaderView", "Enabling click handling");
        }
        setClickable(true);
    }

    private String getSearchTitleText(String query) {
        return getResources().getString(R.string.container_title_search_results, query);
    }

    private void doAlbumArtInfoUpdate(final ContainerDescriptor container) {
        final Context applicationContext = getContext().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.3
            String mArtistName;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                ColumnIndexableCursor columnIndexableCursor;
                Throwable th;
                long localId = container.getLocalId();
                if (localId < 0) {
                    String valueOf = String.valueOf(QueuePlayingFromHeaderView.this.mContainerDescriptor);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
                    sb.append("Invalid album id: ");
                    sb.append(localId);
                    sb.append(" container=");
                    sb.append(valueOf);
                    Log.e("QueueHeaderView", sb.toString());
                    this.mArtistName = "";
                    return;
                }
                Uri albumsUri = AlbumContract.getAlbumsUri(localId);
                String str = null;
                try {
                    columnIndexableCursor = MusicUtils.query(applicationContext, albumsUri, QueuePlayingFromHeaderView.ALBUM_COLUMNS, null, null, null);
                    if (columnIndexableCursor != null) {
                        try {
                            if (columnIndexableCursor.moveToNext()) {
                                if (!columnIndexableCursor.isNull(0)) {
                                    str = columnIndexableCursor.getString(0);
                                }
                                this.mArtistName = str;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            IOUtils.safeClose(columnIndexableCursor);
                            throw th;
                        }
                    }
                    IOUtils.safeClose(columnIndexableCursor);
                } catch (Throwable th3) {
                    columnIndexableCursor = null;
                    th = th3;
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (container.equals(QueuePlayingFromHeaderView.this.mContainerDescriptor)) {
                    QueuePlayingFromHeaderView.this.updateInfo(container.getName(), this.mArtistName);
                    QueuePlayingFromHeaderView.this.updateBackground();
                }
            }
        });
    }

    private void doIFLInfoUpdate() {
        updateInfo(getResources().getString(R.string.container_title_ifl), null);
    }

    private void doLocalRadioInfoUpdate(final ContainerDescriptor container) {
        if (TextUtils.isEmpty(container.getName())) {
            MusicUtils.getRadioStationNameFromIdAsync(container.getLocalId(), new Function<String, Void>() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.4
                @Override // com.google.common.base.Function
                public Void apply(String result) {
                    if (container.equals(QueuePlayingFromHeaderView.this.mContainerDescriptor)) {
                        QueuePlayingFromHeaderView.this.updateInfo(result, null);
                        QueuePlayingFromHeaderView.this.updateBackground();
                    }
                    return null;
                }
            }, getContext().getApplicationContext());
            return;
        }
        updateInfo(container.getName(), null);
        updateBackground();
    }

    private void doLocalPlaylistInfoUpdate(final ContainerDescriptor container) {
        final Context applicationContext = getContext().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.5
            private volatile int mPlaylistType;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                ColumnIndexableCursor columnIndexableCursor = null;
                try {
                    columnIndexableCursor = MusicUtils.query(applicationContext, MusicContent.Playlists.getPlaylistUri(container.getLocalId()), QueuePlayingFromHeaderView.PLAYLIST_COLUMNS, null, null, null);
                    if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                        this.mPlaylistType = columnIndexableCursor.isNull(0) ? -1 : columnIndexableCursor.getInt(0);
                    }
                } finally {
                    IOUtils.safeClose(columnIndexableCursor);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                String name;
                if (container.equals(QueuePlayingFromHeaderView.this.mContainerDescriptor)) {
                    if (this.mPlaylistType == 50) {
                        name = container.getName();
                    } else {
                        name = container.getName();
                    }
                    QueuePlayingFromHeaderView.this.updateInfo(name, null);
                    QueuePlayingFromHeaderView.this.updateBackground();
                }
            }
        });
    }

    private void doArtistShuffleInfoUpdate(final ContainerDescriptor container) {
        final Context applicationContext = getContext().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.6
            String mName;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                String externalId = container.getExternalId();
                if (!TextUtils.isEmpty(externalId)) {
                    Uri nautilusArtistsUri = ArtistContract.getNautilusArtistsUri(externalId);
                    ColumnIndexableCursor columnIndexableCursor = null;
                    try {
                        columnIndexableCursor = MusicUtils.query(applicationContext, nautilusArtistsUri, QueuePlayingFromHeaderView.ARTIST_SHUFFLE_COLUMNS, null, null, null, false, true);
                        if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                            this.mName = columnIndexableCursor.getString(0);
                        }
                        return;
                    } finally {
                        IOUtils.safeClose(columnIndexableCursor);
                    }
                }
                this.mName = container.getName();
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (container.equals(QueuePlayingFromHeaderView.this.mContainerDescriptor)) {
                    QueuePlayingFromHeaderView.this.updateInfo(this.mName, null);
                    QueuePlayingFromHeaderView.this.updateBackground();
                }
            }
        });
    }

    private void doWSInstantMixInfoUpdate(final ContainerDescriptor container) {
        setIsRadio(false, true);
        updateInfo(container.getName(), null);
    }

    private void setIsRadio(boolean isRadio, boolean isWSInstantMix) {
        if (!isRadio && !isWSInstantMix) {
            this.mContainerInfoView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            Bitmap art = StaticArt.getArt(getContext(), (UIStateManager.getInstance(getContext()).getPrefs().displayRadioAsInstantMix() || isWSInstantMix) ? 104 : 103);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(art);
            int lineHeight = this.mContainerInfoView.getLineHeight();
            int width = (int) ((art.getWidth() / art.getHeight()) * lineHeight);
            bitmapDrawable.setBounds(0, 0, width, lineHeight);
            this.mContainerInfoView.setCompoundDrawables(bitmapDrawable, null, null, null);
            if (LOGV) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("setIsRadio: Radio mode, height=");
                sb.append(lineHeight);
                sb.append(", width=");
                sb.append(width);
                Log.v("QueueHeaderView", sb.toString());
            }
        }
        this.mRefreshButton.setEnabled(isRadio);
        this.mIsRadio = isRadio;
        updateRefreshButtonVisibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInfo(String boldText, String normalText) {
        if (boldText == null) {
            this.mContainerInfoView.setText(R.string.unknown_album_name);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) boldText);
        if (normalText != null) {
            spannableStringBuilder.append(' ');
            spannableStringBuilder.append((CharSequence) getResources().getString(R.string.appwidget_text_separator));
            spannableStringBuilder.append(' ');
            spannableStringBuilder.append((CharSequence) normalText);
        }
        Typeface robotoLightTypeface = TypefaceUtil.getRobotoLightTypeface();
        Typeface robotoBoldTypeface = TypefaceUtil.getRobotoBoldTypeface();
        if (robotoBoldTypeface != null && robotoLightTypeface != null) {
            spannableStringBuilder.setSpan(new StyleSpan(robotoBoldTypeface.getStyle()), 0, boldText.length(), 18);
            spannableStringBuilder.setSpan(new StyleSpan(robotoLightTypeface.getStyle()), boldText.length(), spannableStringBuilder.length(), 18);
        }
        this.mContainerInfoView.setText(spannableStringBuilder);
        this.mPlayingFromBoldText = boldText;
        this.mPlayingFromDescription = normalText;
    }

    public void updateBackground() {
        Drawable drawable;
        boolean isLandscape = MusicUtils.isLandscape(getContext());
        MusicPreferences prefs = UIStateManager.getInstance(getContext()).getPrefs();
        if (isLandscape && !prefs.isXLargeScreen()) {
            drawable = this.mGradient;
        } else {
            drawable = this.mShade;
        }
        if (LOGV) {
            String valueOf = String.valueOf(drawable);
            int width = getWidth();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 65);
            sb.append("updateBackground: isLandscape=");
            sb.append(isLandscape);
            sb.append(", drawable=");
            sb.append(valueOf);
            sb.append(", width=");
            sb.append(width);
            Log.v("QueueHeaderView", sb.toString());
        }
        this.mOverlayView.setBackgroundDrawable(drawable);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRefreshButtonVisibility() {
        boolean z = this.mIsRadio;
        if (!isInEditMode()) {
            z = (!this.mIsRadio || ConfigUtils.isWoodstockUser() || UIStateManager.getInstance().getPrefs().isDownloadedOnlyMode()) ? false : true;
        }
        this.mRefreshButton.setVisibility(z ? 0 : 8);
    }

    public void setQueuePlayingFromHeaderListener(QueuePlayingFromHeaderListener listener) {
        this.mListener = listener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.mListener == null) {
            return;
        }
        if (v == this && this.mContainerDescriptor != null) {
            handleHeaderClick();
        } else if (v.getId() == R.id.refresh_button) {
            this.mListener.onRefreshClicked();
        }
    }

    private void handleHeaderClick() {
        ContainerDescriptor containerDescriptor = this.mContainerDescriptor;
        if (containerDescriptor == null) {
            Log.w("QueueHeaderView", "Queue header tapped while container descriptor is null, bailing");
            return;
        }
        final ContainerDescriptor.Type type = containerDescriptor.getType();
        final long localId = this.mContainerDescriptor.getLocalId();
        final String externalId = this.mContainerDescriptor.getExternalId();
        final String name = this.mContainerDescriptor.getName();
        final Context context = getContext();
        switch (AnonymousClass8.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[type.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.7
                    SongList mList;

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void backgroundTask() {
                        this.mList = QueueUtils.getSongList(QueuePlayingFromHeaderView.this.getContext(), type, localId, externalId, name);
                    }

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void taskCompleted() {
                        if (this.mList == null) {
                            String valueOf = String.valueOf(QueuePlayingFromHeaderView.this.mContainerDescriptor);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 65);
                            sb.append("Unable to navigate to container ");
                            sb.append(valueOf);
                            sb.append(", songList built from it is null.");
                            Log.i("QueueHeaderView", sb.toString());
                        } else if (QueuePlayingFromHeaderView.this.mIsAttached) {
                            if (type == ContainerDescriptor.Type.NAUTILUS_ALBUM) {
                                TrackContainerActivity.showNautilusAlbum(context, externalId, null, null);
                                return;
                            }
                            context.startActivity(AppNavigation.getShowSonglistIntent(QueuePlayingFromHeaderView.this.getContext(), this.mList));
                        }
                    }
                });
                return;
            case 9:
                ArtistPageActivity.showArtist(getContext(), localId);
                return;
            case 10:
            case 11:
                ArtistPageActivity.showNautilusArtist(getContext(), externalId);
                return;
            case 12:
                SearchUIController.showSearchFromExplicitQuery(context, name);
                return;
            case 13:
            default:
                return;
            case 14:
                PodcastEpisodeContainerActivity.showSeries(context, externalId);
                return;
            case 15:
                PodcastEpisodeContainerActivity.showPodlist(context, externalId);
                return;
        }
    }

    public void lockQueueHeader() {
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.refresh_rotation);
        loadAnimation.setRepeatCount(-1);
        this.mRefreshButton.startAnimation(loadAnimation);
        this.mRefreshButton.setEnabled(false);
        AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, this.mRefreshButton, getResources().getString(R.string.refreshing_station), this.mRefreshButton.getClass().getName(), getContext().getPackageName());
    }

    public void unlockQueueHeader() {
        Animation animation = this.mRefreshButton.getAnimation();
        if (animation != null) {
            animation.setRepeatCount(0);
        }
        this.mRefreshButton.setEnabled(true);
    }

    private void updateInfo(ContainerDescriptor container) {
        String str = null;
        Resources resources = getResources();
        int i = AnonymousClass8.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[container.getType().ordinal()];
        if (i == 1) {
            doLocalPlaylistInfoUpdate(container);
        } else if (i != 7 && i != 8) {
            String str2 = null;
            if (i != 9) {
                switch (i) {
                    case 11:
                        doArtistShuffleInfoUpdate(container);
                        return;
                    case 12:
                        str = getSearchTitleText(container.getName());
                        break;
                    case 13:
                        break;
                    default:
                        switch (i) {
                            case 16:
                                str = resources.getString(R.string.container_title_top_songs);
                                break;
                            case 17:
                                doWSInstantMixInfoUpdate(container);
                                return;
                            case 18:
                            case 19:
                                String string = resources.getString(R.string.container_title_top_songs);
                                str2 = container.getName();
                                str = string;
                                break;
                            case 20:
                                str = resources.getString(R.string.container_title_sound_search);
                                break;
                            case 21:
                            case 22:
                                str = resources.getString(R.string.container_title_queue);
                                break;
                            case 23:
                                str = resources.getString(R.string.all_songs_list_title);
                                str2 = resources.getString(R.string.container_title_my_library);
                                break;
                            case 24:
                                doLocalRadioInfoUpdate(container);
                                return;
                            case 25:
                                doIFLInfoUpdate();
                                return;
                            default:
                                str = container.getName();
                                break;
                        }
                }
                updateInfo(str, str2);
            }
            String string2 = resources.getString(R.string.container_title_all_songs);
            str2 = container.getName();
            str = string2;
            updateInfo(str, str2);
        } else {
            doAlbumArtInfoUpdate(container);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (LOGV) {
            boolean z = this.mBackgroundNeedsUpdate;
            StringBuilder sb = new StringBuilder(47);
            sb.append("onAttachedToWindow mBackgroundNeedsUpdate=");
            sb.append(z);
            Log.v("QueueHeaderView", sb.toString());
        }
        this.mIsAttached = true;
        if (!isInEditMode()) {
            UIStateManager.getInstance().getPrefs().registerOnSharedPreferenceChangeListener(this.mPrefChangeListener);
        }
        update(this.mContainerDescriptor, this.mIsRadio);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LOGV) {
            Log.v("QueueHeaderView", "onDetachedFromWindow");
        }
        this.mIsAttached = false;
        this.mBackgroundView.setImageDrawable(null);
        this.mBackgroundNeedsUpdate = true;
        UIStateManager.getInstance().getPrefs().unregisterOnSharedPreferenceChangeListener(this.mPrefChangeListener);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        if (LOGV) {
            Log.d("QueueHeaderView", "onSaveInstanceState");
        }
        QueueHeaderViewState queueHeaderViewState = new QueueHeaderViewState(super.onSaveInstanceState());
        queueHeaderViewState.mPlayingFromDescription = this.mPlayingFromDescription;
        queueHeaderViewState.mContainerDescriptor = this.mContainerDescriptor;
        queueHeaderViewState.mPlayingFromBoldText = this.mPlayingFromBoldText;
        queueHeaderViewState.mIsRadio = this.mIsRadio;
        return queueHeaderViewState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable state) {
        if (LOGV) {
            Log.d("QueueHeaderView", "onRestoreInstanceState");
        }
        if (state instanceof QueueHeaderViewState) {
            QueueHeaderViewState queueHeaderViewState = (QueueHeaderViewState) state;
            super.onRestoreInstanceState(queueHeaderViewState.getSuperState());
            this.mContainerDescriptor = queueHeaderViewState.mContainerDescriptor;
            setIsRadio(queueHeaderViewState.mIsRadio, queueHeaderViewState.mIsWsInstantMix);
            updateInfo(queueHeaderViewState.mPlayingFromBoldText, queueHeaderViewState.mPlayingFromDescription);
            return;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        ContainerDescriptor containerDescriptor = this.mContainerDescriptor;
        if (containerDescriptor != null) {
            if (LOGV) {
                String valueOf = String.valueOf(containerDescriptor);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("onSizeChanged: remaking artwork for ");
                sb.append(valueOf);
                Log.i("QueueHeaderView", sb.toString());
            }
            this.mBackgroundNeedsUpdate = true;
            updateArt(this.mContainerDescriptor);
        }
    }

    @Override // com.google.android.music.ui.art.SimpleArtView.OnArtChangeListener
    public void onArtRequestSuccessful(ArtRequest request) {
        ContainerDescriptor containerDescriptor = this.mContainerDescriptor;
        if (containerDescriptor != null) {
            updateInfo(containerDescriptor);
        }
        updateBackground();
    }

    @Override // com.google.android.music.ui.art.SimpleArtView.OnArtChangeListener
    public void onArtRequestFailed(ArtRequest request) {
        String valueOf = String.valueOf(this.mBackgroundView);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
        sb.append("This shouldn't happen.");
        sb.append(valueOf);
        Log.wtf("QueueHeaderView", sb.toString(), new Throwable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class QueueHeaderViewState extends View.BaseSavedState {
        public static final Parcelable.Creator<QueueHeaderViewState> CREATOR = new Parcelable.Creator<QueueHeaderViewState>() { // from class: com.google.android.music.ui.QueuePlayingFromHeaderView.QueueHeaderViewState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public QueueHeaderViewState createFromParcel(Parcel source) {
                return new QueueHeaderViewState(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public QueueHeaderViewState[] newArray(int size) {
                return new QueueHeaderViewState[size];
            }
        };
        private ContainerDescriptor mContainerDescriptor;
        private boolean mIsRadio;
        private boolean mIsWsInstantMix;
        private MixDescriptor mMixDescriptor;
        private String mPlayingFromBoldText;
        private String mPlayingFromDescription;

        public QueueHeaderViewState(Parcel source) {
            super(source);
            this.mMixDescriptor = (MixDescriptor) source.readParcelable(MixDescriptor.class.getClassLoader());
            this.mContainerDescriptor = (ContainerDescriptor) source.readParcelable(ContainerDescriptor.class.getClassLoader());
            this.mPlayingFromDescription = source.readString();
            this.mPlayingFromBoldText = source.readString();
            this.mIsRadio = source.readInt() != 0;
            this.mIsWsInstantMix = source.readInt() != 0;
        }

        public QueueHeaderViewState(Parcelable superState) {
            super(superState);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeParcelable(this.mMixDescriptor, 0);
            dest.writeParcelable(this.mContainerDescriptor, 0);
            dest.writeString(this.mPlayingFromDescription);
            dest.writeString(this.mPlayingFromBoldText);
            dest.writeInt(this.mIsRadio ? 1 : 0);
            dest.writeInt(this.mIsWsInstantMix ? 1 : 0);
        }
    }
}
